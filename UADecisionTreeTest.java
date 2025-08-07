import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.Random;

public class UADecisionTreeTest {

	public static void main(String[] args) throws Exception {

		String[][] table = UADecisionTree
				.getTrainingMatrix("C:\\Users\\Fernando Estrada\\Desktop\\TreeData\\titanicdataRead.csv", "SURVIVED");

		System.out.println("Train Matrix");
		for (int i = 0; i < table.length; i++) {

			for (int z = 0; z < table[0].length; z++) {

				System.out.print(table[i][z] + " : ");

			}

			System.out.println();
		}

		UADecisionTree.tra = "";

		for (int i = 0; i < table[0].length; i++) {

			System.out.println("Input Syntax: " + table[0][i]);
			if (i == table[0].length - 1) {

				UADecisionTree.tra += table[0][i];

			} else {
				UADecisionTree.tra += table[0][i] + ",";

			}

		}

		ArrayList<String> aL = new ArrayList<String>();

		for (int i = 0; i < table[0].length - 1; i++) {

			aL.add(table[0][i]);

		}

		UADecisionTree.setDepth(1);

		UADecisionTree.buildTreeFer(table, aL, 0, null);

		UANode tempp = UADecisionTree.fer;

		UADecisionTree.printTree(tempp);

		getRandomAccuracy();

	}

	public static void getRandomAccuracy() throws Exception {

		BufferedReader br = new BufferedReader(
				new FileReader("C:\\Users\\Fernando Estrada\\Desktop\\TreeData\\titanicdataRead.csv"));

		ArrayList<String> testing = new ArrayList<String>();
		ArrayList<String> training = new ArrayList<String>();

		String line;

		int counter = -1;

		while ((line = br.readLine()) != null) {

			String[] token = line.split(",");

			Random random = new Random();

			int boi = random.nextInt(10 - 0 + 1) + 0;

			// System.out.println(random.nextInt(10 - 1 + 1) + 1);

			if (boi > 8) {

				String ch = "";

				for (int i = 0; i < token.length; i++) {

					if (i == token.length - 1) {

						ch += token[i];

					} else {

						ch += token[i] + ",";

					}

				}
				
				testing.add(ch);

			} else {

				String ch = "";

				for (int i = 0; i < token.length; i++) {

					if (i == token.length - 1) {

						ch += token[i];

					} else {

						ch += token[i] + ",";

					}

				}
				training.add(ch);

			}

			counter++;

		}

		

		br.close();

		System.out.println("BOI: " + testing.size());
		System.out.println("YOO: " + training.size());

	}

}
