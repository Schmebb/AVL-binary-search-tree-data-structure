// Hussein's Binary Tree
// 26 March 2017
// Hussein Suleman

public class BinaryTreeNode<dataType>
{
   dataType data;
   BinaryTreeNode<dataType> left;
   BinaryTreeNode<dataType> right;
   int height;
   String sentence;
   double confidenceScore;
   
   public BinaryTreeNode ( dataType d, String s, double cs, BinaryTreeNode<dataType> l, BinaryTreeNode<dataType> r )
   {
      data = d;
      left = l;
      right = r;
      height = 0;
      sentence = s;
      confidenceScore = cs;
   }

   /**
    * This updates the node in the tree.
    * @param s this is the statement that is related to the term.
    * @param cs this is the double between 0 and 1, where 1 represents complete confidence.
    *
    */
   public void setInformation(String s, double cs){
      this.sentence = s;
      this.confidenceScore = cs;


   }

   public String view(){
      return "This node: "+data+" s: "+sentence+" cs: "+confidenceScore;
   }


   BinaryTreeNode<dataType> getLeft () { return left; }
   BinaryTreeNode<dataType> getRight () { return right; }
}
