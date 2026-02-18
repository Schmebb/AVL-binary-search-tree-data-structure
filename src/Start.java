import java.util.Scanner;
import java.io.FileWriter;
import java.io.IOException;

public class Start {

    public static void main(String[] args) {
        GenericsKbAVLApp genericsKbAVLApp = new GenericsKbAVLApp();

        System.out.println("The AVL tree");
        System.out.println("Type the name of the file you wish to load: ");
        System.out.println("-- GenericsKB.txt --");
        //Scanner sc = new Scanner(System.in);

        //String fileName = sc.nextLine();
        //System.out.println("file: \"" + fileName + "\"");

        //automated:
        String fileName = "GenericsKB.txt";

        genericsKbAVLApp.loadFileToAVL(fileName);
        System.out.println("Number of statements: "+genericsKbAVLApp.lineCount);

        //avl in this class
        AVLTree<String> avl = genericsKbAVLApp.avlTree; //works
        //load keys:
        System.out.println("Enter file name that contains the keys: ");
        System.out.println("-- GenericsKB-queries.txt --");
        //Scanner sc40 = new Scanner(System.in);
        //String fileNameKeys = sc40.nextLine();

        //automated:
        String fileNameKeys = "GenericsKB-queries.txt";
        String[] arrayKeys = genericsKbAVLApp.loadKeys(fileNameKeys);

        //System.out.println(genericsKbAVLApp.searchKeys(avl, arrayKeys));
        //save this to a file

        //System.out.println("Here");

        //avl.printCounts();

        clearData();

        System.out.println("\nn = 5:");
        AutomatedExperiment AE1 = new AutomatedExperiment();
        AE1.loadFileToAVL(fileName,5);
        genericsKbAVLApp.searchKeys(AE1.avlTree, arrayKeys);
        AE1.avlTree.printCounts();
        int insert1 = AE1.avlTree.opCountInsert;
        int search1 = AE1.avlTree.opCountSearch;
        double op1 = 5 * (Math.log(5) / Math.log(2));
        double opSearch1 = (Math.log(5) / Math.log(2));
        addData(insert1, search1, op1, 5, opSearch1, fileName);

        System.out.println("n = 50:");
        AutomatedExperiment AE2 = new AutomatedExperiment();
        AE2.loadFileToAVL(fileName,50);
        genericsKbAVLApp.searchKeys(AE2.avlTree, arrayKeys);
        AE2.avlTree.printCounts();
        int insert2 = AE2.avlTree.opCountInsert;
        int search2 = AE2.avlTree.opCountSearch;
        double op2 = 50 * (Math.log(50) / Math.log(2));
        double opSearch2 = (Math.log(50) / Math.log(2));

        addData(insert2, search2, op2, 50, opSearch2,fileName);

        System.out.println("n = 500:");
        AutomatedExperiment AE3 = new AutomatedExperiment();
        AE3.loadFileToAVL(fileName,500);
        genericsKbAVLApp.searchKeys(AE3.avlTree, arrayKeys);
        AE3.avlTree.printCounts();
        int insert3 = AE3.avlTree.opCountInsert;
        int search3 = AE3.avlTree.opCountSearch;
        double op3 = 500 * (Math.log(500) / Math.log(2));
        double opSearch3 = (Math.log(500) / Math.log(2));

        addData(insert3, search3, op3, 500, opSearch3,fileName);

        System.out.println("n = 5000:");
        AutomatedExperiment AE4 = new AutomatedExperiment();
        AE4.loadFileToAVL(fileName,5000);
        genericsKbAVLApp.searchKeys(AE4.avlTree, arrayKeys);
        AE4.avlTree.printCounts();
        int insert4 = AE4.avlTree.opCountInsert;
        int search4 = AE4.avlTree.opCountSearch;
        double op4 = 5000 * (Math.log(5000) / Math.log(2));
        double opSearch4 = (Math.log(5000) / Math.log(2));
        addData(insert4, search4, op4,5000, opSearch4,fileName);

        System.out.println("n = 50000:");
        AutomatedExperiment AE5 = new AutomatedExperiment();
        AE5.loadFileToAVL(fileName,50000);
        genericsKbAVLApp.searchKeys(AE5.avlTree, arrayKeys);
        AE5.avlTree.printCounts();
        int insert5 = AE5.avlTree.opCountInsert;
        int search5 = AE5.avlTree.opCountSearch;
        double op5 = 50000 * (Math.log(50000) / Math.log(2));
        double opSearch5 = (Math.log(50000) / Math.log(2));
        addData(insert5, search5, op5, 50000,opSearch5,fileName);

    }


    public static void addData(int i1, int i2, double i3,int number, double predSearch, String nameOfFile) {
        try (FileWriter writer = new FileWriter("points.txt",true)) {//true means append is active
            writer.write(i1 + "\t" + i2 + "\t" + i3+"\t"+number+ "\t"+predSearch+"\n");
        } catch (IOException e) {
            e.printStackTrace();

        }
    }

    public static void clearData() {
        try (FileWriter writer = new FileWriter("points.txt")) {//true means append is active
            writer.write("");
        } catch (IOException e) {
            e.printStackTrace();

        }
    }



}
