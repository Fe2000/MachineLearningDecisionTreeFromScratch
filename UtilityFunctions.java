import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.HashMap;

public class UtilityFunctions {

	public static void main(String[] agrs) throws Exception {

		// For testing

		String[][] table = getTrainingMatrix("C:\\Users\\Fernando Estrada\\Desktop\\TreeData\\golfdata.csv","PlayGolf");

		System.out.println("Entropy: " + entropy(table));

		System.out.println("Conditional Entropy: " + condEntropy(table, "Outlook"));
		System.out.println("Conditional Entropy: " + condEntropy(table, "Sunny"));
		System.out.println("Conditional Entropy: " + condEntropy(table, "Temp"));
		System.out.println("Conditional Entropy: " + condEntropy(table, "Windy"));

		System.out.println("IG: " + infoGain(table, "Outlook"));
		System.out.println("IG: " + infoGain(table, "Sunny"));
		System.out.println("IG: " + infoGain(table, "Temp"));
		System.out.println("IG: " + infoGain(table, "Windy"));

		String[][] fil = filterTable(table, "Rainy");

		System.out.println();

		for (int i = 0; i < fil.length; i++) {

			for (int j = 0; j < fil[0].length; j++) {

				System.out.print(fil[i][j] + " : ");

			}

			System.out.println();

		}

	}

	public static double infoGain(String[][] table, String val) {

		double e = entropy(table);
		double ep = condEntropy(table, val);

		double ig = e - ep;

		return ig * -1;
	}

	public static String[][] getTrainingMatrix(String fileName, String target) throws Exception {

		int indexOfTarget = 0;

		ArrayList<String> attList = new ArrayList<String>();

		BufferedReader br = new BufferedReader(new FileReader(fileName));

		String line;

		int rowL = 0;
		int colL = 0;

		while ((line = br.readLine()) != null) {

			String[] token = line.split("\\s+");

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
		String[][] tempArray = new String[rowL][colL];

		BufferedReader br1 = new BufferedReader(new FileReader(fileName));

		String line1;

		int row = 0;

		while ((line1 = br1.readLine()) != null) {

			String[] token = line1.split("\\s+");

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

				// System.out.println(tempArray[k][i]);

				tempL.add(tempArray[k][i]);

				if (tempo.get(tempArray[k][i]) != null) {

				} else {

					tempo.put(tempArray[k][i], 1);

				}

			}

			if (tempo.size() < 20) {

				validAtt.put(tempArray[0][i], tempL);

			}

			// System.out.println();
		}

		HashMap<String, ArrayList<String>> validAttNew = new HashMap<String, ArrayList<String>>();

		for (String d : validAtt.keySet()) {

			// System.out.println(d + " : " + validAtt.get(d).toString());

			if (d.equals(target)) {

			} else {

				validAttNew.put(d, validAtt.get(d));

			}

		}

		String[][] a = new String[rowL][validAtt.size()];

		int iii = 0;
		for (String d : validAttNew.keySet()) {

			ArrayList<String> tempL = validAttNew.get(d);

			// System.out.println(d);

			for (int k = 0; k < a.length; k++) {

				a[k][iii] = tempL.get(k);

			}

			iii++;
		}

		ArrayList<String> tempL = validAtt.get(target);

		for (int i = 0; i < a.length; i++) {

			a[i][validAtt.size() - 1] = tempL.get(i);

		}

		for (int i = 0; i < a.length; i++) {

			for (int f = 0; f < a[0].length; f++) {

				// System.out.print(a[i][f] + " : ");

			}

			// System.out.println();
		}

		return a;

	}

	public static double entropy(String[][] x) {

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

	public static double condEntropy(String[][] x, String att) {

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

		// System.out.println("Rows: " + total);

		HashMap<String, String> val = new HashMap<String, String>();

		for (String d : fer.keySet()) {

			// System.out.println(d + " : " + fer.get(d));

			String[] tok = d.split(" ");

			if (val.get(tok[0]) != null) {

				String ttemp = val.get(tok[0]);

				ttemp = ttemp + " " + fer.get(d);

				val.put(tok[0], ttemp);

			} else {

				val.put(tok[0], "" + fer.get(d));

			}

		}

		// System.out.println();
		// System.out.println("Distint Y values: " + yVal.size());
		// System.out.println("Bottom: " + total);

		double en = 0;

		for (String tt : val.keySet()) {

			// System.out.println(tt + ":" + val.get(tt));

			String[] token = val.get(tt).split(" ");

			if (token.length != yVal.size()) {

				en += 0;

			} else {

				double te = 0;

				int com = 0;

				for (int i = 0; i < token.length; i++) {

					int t1 = Integer.parseInt(token[i]);

					// System.out.println(t1);

					te += (double) ((double) t1 / total) * (log2((double) t1 / total));

					com += Integer.parseInt(token[i]);

				}

				en += (double) te * ((double) com / total);
			}

		}

		// System.out.println(en);

		return en;

	}

	public static String[][] filterTable(String[][] t, String fil) {

		int nRow = 0;
		int ncCol = 0;

		ArrayList<ArrayList<String>> newRows = new ArrayList<ArrayList<String>>();

		for (int i = 0; i < t.length; i++) {

			ArrayList<String> row = new ArrayList<String>();

			boolean swap = false;

			for (int j = 0; j < t[0].length; j++) {

				row.add(t[i][j]);

				if (t[i][j].equals(fil) || i == 0) {

					swap = true;

				}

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

	public static double log2(double N) {

		double result = ((double) Math.log(N) / Math.log(2));

		return result;
	}

}
