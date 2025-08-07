import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Queue;

public class UADecisionTree {

	static String old;

	static UANode fer = new UANode();

	static String cho = "";

	static int maxLevel;
	
	static String tra = "";
	
	static String traOg = "";

	public static void main(String[] args) throws Exception {

		String[][] table = getTrainingMatrix("C:\\Users\\Fernando Estrada\\Desktop\\TreeData\\golfdata.csv",
				"PlayGolf");

		System.out.println("Train Matrix");
		for (int i = 0; i < table.length; i++) {

			for (int z = 0; z < table[0].length; z++) {

				System.out.print(table[i][z] + " : ");

			}

			System.out.println();
		}
		tra = "";

		for (int i = 0; i < table[0].length; i++) {

			System.out.println("Input Syntax: " + table[0][i]);
			if (i == table[0].length - 1) {

				tra += table[0][i];

			} else {
				tra += table[0][i] + ",";

			}

		}


		System.out.println(table[1][0] + table[1][1] +table[1][2] +table[1][3] +table[1][4]);
		
		System.out.println("TESTING NEW");

		ArrayList<String> aL = new ArrayList<String>();

		for (int i = 0; i < table[0].length - 1; i++) {

			aL.add(table[0][i]);

		}

		setDepth(0);

		System.out.println();
		buildTreeFer(table, aL, 0, null);
		System.out.println();
		UANode tempp = fer;

		System.out.println();

		printTree(tempp);
		
		System.out.println(traOg);
		System.out.println(tra);
		
		
		System.out.println("PREDICT: " + classify("Sunny,Hot,High,TRUE,Bruh"));
		
		

	}

	public static void printTree(UANode r) {

		if (r == null) {

			return;

		}

		System.out.println("ROOT: " + r.getName());
		
		String[] traL = tra.split(",");
		
		for(int i = 0; i < traL.length; i++) {
			
			if(traL[i].equals(r.getName())) {
				
				r.setIndex(i);
				
			}
			
		}
		
		Queue<UANode> q = new LinkedList<>();
		q.add(r);

		while (!q.isEmpty()) {

			int n = q.size();

			while (n > 0) {

				UANode p = q.peek();
				q.remove();

				if (p.getChild() != null) {

					for (int i = 0; i < p.getChild().size(); i++) {

						q.add(p.getChild().get(i));

						String[] traLL = tra.split(",");
						
						for(int j = 0; j < traLL.length; j++) {
							
							if(traL[j].equals(p.getChild().get(i).getName())) {
								
								p.getChild().get(i).setIndex(j);
								
							}
							
						}
						
						System.out.print("Child Name: " + p.getChild().get(i).getName());

						if (p.getChild().get(i).getPick() != null) {

							System.out.println(" Choice: " + p.getChild().get(i).getPick());

						} else {
							System.out.println();
						}

					}

				}

				n--;

			}

			System.out.println();
		}

	}

	public static void buildTreeFer(String[][] table, ArrayList<String> att, int level, UANode pass) {

		System.out.println("FER");

		if (maxLevel <= level) {

			System.out.println("MAX LEVEL");

			UANode temp = fer;

			if (temp.getName() != null) {

				System.out.println("Root Not Null");

				double en = entroyOfTableRe(table);

				if (en == 0) {

					System.out.println("Time to PICK: " + table[1][table[0].length - 1]);

					pass.setPick(table[1][table[0].length - 1]);

					return;

				}

				HashMap<String, Double> ig = new HashMap<String, Double>();

				for (int i = 0; i < att.size(); i++) {

					double ce = probEntro(table, att.get(i));

					double igV = en - ce;

					ig.put(att.get(i), igV);

				}

				String high = "";
				double min = Double.MIN_VALUE;

				for (String d : ig.keySet()) {

					if (Math.abs(ig.get(d)) > min) {

						high = d;
						min = Math.abs(ig.get(d));

					}

				}

				System.out.println("Highest IG: " + high);

				UANode co = new UANode();
				co.setName(high);

				ArrayList<UANode> attVals = new ArrayList<UANode>();

				int indexOfHigh = 0;

				for (int i = 0; i < table[0].length; i++) {

					if (table[0][i].equals(high)) {

						indexOfHigh = i;

					}

				}

				HashMap<String, Integer> vals = new HashMap<String, Integer>();

				for (int i = 1; i < table.length; i++) {

					if (vals.get(table[i][indexOfHigh]) != null) {

					} else {

						vals.put(table[i][indexOfHigh], 1);

					}

				}

				for (String d : vals.keySet()) {

					System.out.println("BO: " + d);

					UANode no = new UANode();

					no.setName(d);

					attVals.add(no);

				}

				ArrayList<UANode> con = new ArrayList<UANode>();

				co.setChild(attVals);
				con.add(co);

				pass.setChild(con);

				for (int i = 0; i < attVals.size(); i++) {

					HashMap<String, Integer> pick = new HashMap<String, Integer>();

					String[][] filT = filterTable(table, high, attVals.get(i).getName());

					for (int j = 0; j < filT.length; j++) {

						if (pick.get(filT[j][filT[0].length - 1]) != null) {

							int jj = pick.get(filT[j][filT[0].length - 1]);
							jj++;
							pick.put(filT[j][filT[0].length - 1], jj);

						} else {

							pick.put(filT[j][filT[0].length - 1], 1);

						}

					}

					String force = "";
					int minF = 0;
					for (String d : pick.keySet()) {

						if (pick.get(d) > minF) {

							force = d;
							minF = pick.get(d);

						}

					}

					System.out.println(force + " : " + attVals.get(i).getName());

					attVals.get(i).setPick(force);

				}

				return;

			} else {

				System.out.println("ROOT NULL");

				double en = entroyOfTableRe(table);

				if (en == 0) {

					System.out.println("Time to PICK: " + table[1][table[0].length - 1]);

					pass.setPick(table[1][table[0].length - 1]);

					return;

				}

				HashMap<String, Double> ig = new HashMap<String, Double>();

				for (int i = 0; i < att.size(); i++) {

					double ce = probEntro(table, att.get(i));

					double igV = en - ce;

					ig.put(att.get(i), igV);

				}

				String high = "";
				double min = Double.MIN_VALUE;

				for (String d : ig.keySet()) {

					if (Math.abs(ig.get(d)) > min) {

						high = d;
						min = Math.abs(ig.get(d));

					}

				}

				System.out.println("Highest IG: " + high);

				fer.setName(high);

				ArrayList<UANode> attVals = new ArrayList<UANode>();

				int indexOfHigh = 0;

				for (int i = 0; i < table[0].length; i++) {

					if (table[0][i].equals(high)) {

						indexOfHigh = i;

					}

				}

				HashMap<String, Integer> vals = new HashMap<String, Integer>();

				for (int i = 1; i < table.length; i++) {

					if (vals.get(table[i][indexOfHigh]) != null) {

					} else {

						vals.put(table[i][indexOfHigh], 1);

					}

				}

				for (String d : vals.keySet()) {

					UANode no = new UANode();

					no.setName(d);

					attVals.add(no);

				}

				fer.setChild(attVals);

				for (int i = 0; i < attVals.size(); i++) {

					HashMap<String, Integer> pick = new HashMap<String, Integer>();

					String[][] filT = filterTable(table, high, attVals.get(i).getName());

					for (int j = 0; j < filT.length; j++) {

						if (pick.get(filT[j][filT[0].length - 1]) != null) {

							int jj = pick.get(filT[j][filT[0].length - 1]);
							jj++;
							pick.put(filT[j][filT[0].length - 1], jj);

						} else {

							pick.put(filT[j][filT[0].length - 1], 1);

						}

					}

					String force = "";
					int minF = 0;
					for (String d : pick.keySet()) {

						if (pick.get(d) > minF) {

							force = d;
							minF = pick.get(d);

						}

					}

					attVals.get(i).setPick(force);

				}

				fer.setChild(attVals);
				return;

			}

		} else {
			System.out.println("NOT MAX LEVEL");

			UANode temp = fer;

			if (temp.getName() != null) {

				System.out.println("NOT NULL ROOT");

				double en = entroyOfTableRe(table);

				HashMap<String, Double> ig = new HashMap<String, Double>();

				for (int i = 0; i < att.size(); i++) {

					double ce = probEntro(table, att.get(i));

					double igV = en - ce;

					ig.put(att.get(i), igV);

				}

				String high = "";
				double min = Double.MIN_VALUE;

				for (String d : ig.keySet()) {

					if (Math.abs(ig.get(d)) > min) {

						high = d;
						min = Math.abs(ig.get(d));

					}

				}

				System.out.println("Highest IG: " + high);

				UANode co = new UANode();
				co.setName(high);

				ArrayList<UANode> con = new ArrayList<UANode>();

				con.add(co);

				pass.setChild(con);

				ArrayList<UANode> attVals = new ArrayList<UANode>();

				int indexOfHigh = 0;

				for (int i = 0; i < table[0].length; i++) {

					if (table[i][0].equals(high)) {

						indexOfHigh = i;

					}

				}

				HashMap<String, Integer> vals = new HashMap<String, Integer>();

				for (int i = 1; i < table.length; i++) {

					if (vals.get(table[i][indexOfHigh]) != null) {

					} else {

						vals.put(table[i][indexOfHigh], 1);

					}

				}

				for (String d : vals.keySet()) {

					UANode no = new UANode();

					no.setName(d);

					attVals.add(no);

				}

				co.setChild(attVals);

				for (int i = 0; i < attVals.size(); i++) {

					String[][] fTable = filterTable(table, high, attVals.get(i).getName());

					att.remove(high);
					level++;
					old = attVals.get(i).getName();

					System.out.println("Att Removed: " + high + "  Val: " + attVals.get(i).getName());

					buildTreeFer(fTable, att, level, attVals.get(i));

				}

			} else {

				System.out.println("Null ROOT");

				double en = entroyOfTableRe(table);

				HashMap<String, Double> ig = new HashMap<String, Double>();

				for (int i = 0; i < att.size(); i++) {

					double ce = probEntro(table, att.get(i));

					double igV = en - ce;

					ig.put(att.get(i), igV);

				}

				String high = "";
				double min = Double.MIN_VALUE;

				for (String d : ig.keySet()) {

					if (Math.abs(ig.get(d)) > min) {

						high = d;
						min = Math.abs(ig.get(d));

					}

				}

				System.out.println("Highest IG: " + high);

				fer.setName(high);

				ArrayList<UANode> attVals = new ArrayList<UANode>();

				int indexOfHigh = 0;

				for (int i = 0; i < table[0].length; i++) {

					if (table[0][i].equals(high)) {

						indexOfHigh = i;

					}

				}

				HashMap<String, Integer> vals = new HashMap<String, Integer>();

				for (int i = 1; i < table.length; i++) {

					if (vals.get(table[i][indexOfHigh]) != null) {

					} else {

						vals.put(table[i][indexOfHigh], 1);

					}

				}

				for (String d : vals.keySet()) {

					UANode no = new UANode();

					no.setName(d);

					attVals.add(no);

				}

				fer.setChild(attVals);

				for (int i = 0; i < attVals.size(); i++) {

					String[][] fTable = filterTable(table, high, attVals.get(i).getName());

					att.remove(high);
					level++;
					old = attVals.get(i).getName();
					System.out.println("Att Removed: " + high + "  Val: " + attVals.get(i).getName());

					buildTreeFer(fTable, att, level, attVals.get(i));

				}

			}

		}

	}

	public static String[][] filterTable(String[][] t, String col, String fil) {

		int nRow = 0;

		int colFilIndex = 0;

		for (int i = 0; i < t[0].length; i++) {

			if (t[0][i].equals(col)) {

				colFilIndex = i;

			}

		}

		ArrayList<ArrayList<String>> newRows = new ArrayList<ArrayList<String>>();

		for (int i = 0; i < t.length; i++) {

			boolean swap = false;

			if (i == 0) {

				swap = true;
			}

			ArrayList<String> row = new ArrayList<String>();

			if (t[i][colFilIndex].equals(fil) || swap == true) {

				for (int j = 0; j < t[0].length; j++) {

					row.add(t[i][j]);

				}

				swap = true;

			}

			if (swap == true) {

				nRow++;
				newRows.add(row);

			}

		}

		String[][] a = new String[nRow][t[0].length];

		for (int i = 0; i < newRows.size(); i++) {

			ArrayList<String> temp = newRows.get(i);

			// System.out.println(temp.toString());

			for (int j = 0; j < temp.size(); j++) {

				// System.out.print(temp.get(j) + " ");

				a[i][j] = temp.get(j);

			}

			// System.out.println();

		}

		for (int i = 0; i < a.length; i++) {

			for (int j = 0; j < a[0].length; j++) {

				// System.out.print(a[i][j] + " : ");

			}

			// System.out.println();

		}

		return a;
	}

	public static double entroyOfTableRe(String[][] x) {

		HashMap<String, Integer> fer = new HashMap<String, Integer>();

		int index = x[0].length - 1;

		int total = 0;

		for (int i = 1; i < x.length; i++) {

			total++;

			if (fer.get(x[i][index]) != null) {

				int temp = fer.get(x[i][index]);

				temp++;

				fer.put(x[i][index], temp);

			} else {

				fer.put(x[i][index], 1);

			}

		}

		// System.out.println("Rows: " + total);

		double e = 0;
		for (String d : fer.keySet()) {

			// System.out.println(d + " : " + fer.get(d));

			e += (double) ((double) fer.get(d) / total) * (log2((double) fer.get(d) / total));

		}

		return e;

	}

	public static double probEntro(String[][] x, String att) {

		double num = 0;

		HashMap<String, Integer> fer = new HashMap<String, Integer>();

		int index = x[0].length - 1;

		int indexAtt = 0;

		int total = 0;

		for (int i = 0; i < x[0].length; i++) {

			if (x[0][i].equals(att)) {

				indexAtt = i;

			}

		}

		HashMap<String, Integer> yVal = new HashMap<String, Integer>();

		for (int i = 1; i < x.length; i++) {

			if (yVal.get(x[i][index]) != null) {

			} else {

				yVal.put(x[i][index], 1);

			}

		}

		for (int i = 1; i < x.length; i++) {

			total++;

			if (fer.get(x[i][indexAtt] + " " + x[i][index]) != null) {

				int temp = fer.get(x[i][indexAtt] + " " + x[i][index]);

				temp++;

				fer.put(x[i][indexAtt] + " " + x[i][index], temp);

			} else {

				fer.put(x[i][indexAtt] + " " + x[i][index], 1);

			}

		}
		HashMap<String, String> val = new HashMap<String, String>();

		for (String d : fer.keySet()) {

			String[] tok = d.split(" ");

			if (val.get(tok[0]) != null) {

				String ttemp = val.get(tok[0]);

				ttemp = ttemp + " " + fer.get(d);

				val.put(tok[0], ttemp);

			} else {

				val.put(tok[0], "" + fer.get(d));

			}

		}
		double en = 0;

		for (String tt : val.keySet()) {

			String[] token = val.get(tt).split(" ");

			if (token.length != yVal.size()) {

				en += 0;

			} else {

				double te = 0;

				int com = 0;

				for (int i = 0; i < token.length; i++) {

					int t1 = Integer.parseInt(token[i]);

					te += (double) ((double) t1 / total) * (log2((double) t1 / total));

					com += Integer.parseInt(token[i]);

				}

				en += (double) te * ((double) com / total);
			}

		}
		return en;
	}

	public static String[][] getTrainingMatrix(String fileName, String target) throws Exception {

		int indexOfTarget = 0;

		ArrayList<String> attList = new ArrayList<String>();

		BufferedReader br = new BufferedReader(new FileReader(fileName));

		String line;

		int rowL = 0;
		int colL = 0;

		while ((line = br.readLine()) != null) {

			String[] token = line.split(",");

			if (rowL == 0) {

				for (int i = 0; i < token.length; i++) {

					attList.add(token[i]);

					if (token[i].equals(target)) {

						indexOfTarget = i;

					}

				}

			}

			rowL++;

			colL = token.length;
		}
		
		br.close();

		for(int i = 0; i < attList.size(); i++) {
			
			if(i == attList.size()-1) {
				
				traOg += attList.get(i);
				
			}else {
				
				traOg += attList.get(i) + ",";

				
			}
			
		}
		
		
		String[][] tempArray = new String[rowL][colL];

		BufferedReader br1 = new BufferedReader(new FileReader(fileName));

		String line1;

		int row = 0;

		while ((line1 = br1.readLine()) != null) {

			String[] token = line1.split(",");

			for (int i = 0; i < token.length; i++) {

				tempArray[row][i] = token[i];

			}

			row++;
		}

		br1.close();

		for (int i = 0; i < tempArray[0].length; i++) {

			if (tempArray[i][0].equals(target)) {

				indexOfTarget = i;

			}

		}

		HashMap<String, ArrayList<String>> validAtt = new HashMap<String, ArrayList<String>>();

		for (int i = 0; i < tempArray[0].length; i++) {

			HashMap<String, Integer> tempo = new HashMap<String, Integer>();

			ArrayList<String> tempL = new ArrayList<String>();

			for (int k = 0; k < tempArray.length; k++) {

				tempL.add(tempArray[k][i]);

				if (tempo.get(tempArray[k][i]) != null) {

				} else {

					tempo.put(tempArray[k][i], 1);

				}

			}

			if (tempo.size() < 20) {

				validAtt.put(tempArray[0][i], tempL);

			}

		}

		HashMap<String, ArrayList<String>> validAttNew = new HashMap<String, ArrayList<String>>();

		for (String d : validAtt.keySet()) {

			if (d.equals(target)) {

			} else {

				validAttNew.put(d, validAtt.get(d));

			}

		}

		String[][] a = new String[rowL][validAtt.size()];

		int iii = 0;
		for (String d : validAttNew.keySet()) {

			ArrayList<String> tempL = validAttNew.get(d);

			for (int k = 0; k < a.length; k++) {

				a[k][iii] = tempL.get(k);

			}

			iii++;
		}

		ArrayList<String> tempL = validAtt.get(target);

		for (int i = 0; i < a.length; i++) {

			a[i][validAtt.size() - 1] = tempL.get(i);

		}

		return a;

	}
	
	//HotRainyHighFALSENo
	public static String classify(String input) {
		
		String in = fixClassify(traOg,tra,input);
		
		String[] inL = in.split(",");
		
		boolean swap = true;
		
		UANode temp = fer;
		
		while(temp != null || swap == false) {
			
			int ind = temp.getIndex();
			
			String ch = inL[ind];
			
			ArrayList<UANode> ll = temp.getChild();
			
			
			for(int i = 0; i < ll.size(); i++) {
				
				if(ll.get(i).getName().equals(ch)) {
					
					if(ll.get(i).getPick() != null) {
						
						swap = false;
						return ll.get(i).getPick();
						
					}else {
						
						ArrayList<UANode> tl = ll.get(i).getChild();
						
						if(tl.size() == 1) {
							
							temp = tl.get(tl.size()-1);
							
						}
						
						
					}
					
				}
				
				
			}
			
		}
		
		return "ERROR";
	}

	public static void setDepth(int i) {

		maxLevel = i;

	}

	public static String fixClassify(String sn, String nsn, String input) {

		String[] snA = sn.split(",");
		String[] nsnA = nsn.split(",");

		String[] inputA = input.split(",");

		HashMap<String, Integer> f = new HashMap<String, Integer>();

		ArrayList<String> fe = new ArrayList<String>();

		for (int i = 0; i < nsnA.length; i++) {

			String check = nsnA[i];

			for (int j = 0; j < snA.length; j++) {

				if (check.equals(snA[j])) {

					fe.add(inputA[j]);

				}

			}

		}

		String re = "";

		for (int i = 0; i < fe.size(); i++) {

			if (fe.size() - 1 == i) {

				re += fe.get(i);

			} else {

				re += fe.get(i) + ",";

			}

		}

		return re;
	}

	public static double log2(double N) {

		double result = ((double) Math.log(N) / Math.log(2));

		return result;
	}

}
