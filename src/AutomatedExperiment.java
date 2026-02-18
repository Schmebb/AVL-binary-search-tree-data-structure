import java.io.File;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

/**this class allows an avl tree to be made with a specified amount of nodes eg(5, 50, 500...)
 * @author Kira Webb
 */
public class AutomatedExperiment {
    /**
     * number of lines
     */
    int lineCount = 0;
    /**
     * the avl tree
     */
    public AVLTree<String> avlTree;
    /**
     * number of keys
     */
    int noKeys;

    /**
     * laod avl tree from file
     * @param fileName name of file
     * @param n amount of nodes
     * @return avl tree
     */
    public AVLTree<String> loadFileToAVL(String fileName, int n) {


        String st;
        AVLTree<String> avl = new AVLTree<String>();

        try {
            File fileLoad = new File(fileName); // Replace with your file path
            Scanner scanner = new Scanner(fileLoad);
            while (scanner.hasNextLine() && lineCount < n) {
                //separate line into the 3 parts using tab:
                st = scanner.nextLine();
                this.lineCount++;
                String[] array = st.split("\t");
                double d = Double.parseDouble(array[2]);
                avl.insert(array[0], array[1], d); //INSERT
            }
        } catch (IOException e) {
            avl.insert("empty", "empty tree", 1);
        }
        avlTree = avl;
        //System.out.println("DONE");
        return avl;
    }



}
