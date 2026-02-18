//Kira Webb
//9:00 19/03/2025
//

import java.util.InputMismatchException;
import java.util.Scanner;
import java.io.*;
import java.io.IOException;

/**
 * This class uses AVL Trees to store information from a file. A second
 * is loaded in and contains keys to search in the AVL Tree.
 * @author Kira Webb
 *
 */
public class GenericsKbAVLApp{


    public int lineCount;
    public AVLTree<String> avlTree;
    public int noKeys;


    /**
     * This is a method loads the file into an AVL tree.
     * @param fileName the name of the file that contains 3 elements: terms, sentences and confidence scores.
     * @return AVLTree an avl tree populated with information from the parameter: file
     */
    public AVLTree<String> loadFileToAVL(String fileName) {

        String st;
        AVLTree<String> avl = new AVLTree<String> ();

        try {
            File fileLoad = new File(fileName); // Replace with your file path
            Scanner scanner = new Scanner(fileLoad);
            while (scanner.hasNextLine()){
                //separate line into the 3 parts using tab:
                st = scanner.nextLine();
                this.lineCount++;
                String[] array = st.split("\t");
                double d = Double.parseDouble(array[2]);
                avl.insert(array[0],array[1],d); //INSERT
            }
        } catch (IOException e) {
            avl.insert("empty","empty tree",1);
        }
        avlTree = avl;
        return avl;
    }

    /**
     * This is a method loads keys from a file into an array
     * @param fileName the name of the file that contains a list of keys.
     * @return ArrayKeys: an array containing all keys to later be searched for.
     */
    public String[] loadKeys(String fileName) {
        String st;
        int count =0 ;

        String[] arrayAll = {"empty error 400"};  // No need to specify size explicitly


        try {
            File fileLoad = new File(fileName); // Replace with your file path
            Scanner scanner = new Scanner(fileLoad);
            while (scanner.hasNextLine()) {
                scanner.nextLine();
                noKeys++;
            }
            String st3;
            System.out.println("Number of Keys : "+noKeys);
            arrayAll = new String[noKeys];
            Scanner scannerLoad = new Scanner(fileLoad);
            while (scannerLoad.hasNextLine()){

                st = scannerLoad.nextLine();
                //separate line into the 3 parts using tab:
                arrayAll[count] = st.strip();
                count++;
            }
            //add to files
        } catch (IOException e) {
            arrayAll[0] = "empty error 400";
        }
        return arrayAll;

    }

    /**
     * Searches all keys and either finds them or does not find them.
     * @param avlTree the AVL
     * @param keys an array of all keys
     * @return A string of whether of not the keys were found.
     */
    public String searchKeys(AVLTree<String> avlTree, String[] keys){

        int count = 0;


        String keysStatus = "";

        for (String key : keys){

            if (key == "empty error 400"){
                return "No keys :(";
            } else {
                BinaryTreeNode<String> BTN = avlTree.find(key);
                if (BTN != null) {
                    keysStatus = keysStatus + BTN.data + ": " + BTN.sentence + " " + BTN.confidenceScore + "\n";
                } else {
                    keysStatus = keysStatus + "Term not found: " + key + "\n";

                }
            }
        }
        return keysStatus;
    }

}