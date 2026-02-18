// Hussein's AVL Tree
// 2 April 2017
// Hussein Suleman
// reference: kukuruku.co/post/avl-trees/

/**AVL tree
 * @author Hussein Suleman
 */

public class AVLTree<dataType extends Comparable<? super dataType>> extends BinaryTree<dataType>
{
   //these are instantiated when they are created.
   /**
    * count insert
    */
   public int opCountInsert = 0;  // count for insert
   /**
    * count search
    */
   public int opCountSearch = 0;  // count for search

   /**
    * print counts
    */
   public void printCounts() {
      System.out.println("Number of comparisons during insert operations: " + opCountInsert);
      System.out.println("Number of comparisons during search operations: " + opCountSearch);
   }

   /**
    * height
    * @param node node currenty
    * @return height of node
    */
   public int height ( BinaryTreeNode<dataType> node )
   {
      if (node != null)
         return node.height;
      return -1;
   }

   /**
    * height balance
    * @param node node currenty
    * @return integer balance
    */
   
   public int balanceFactor ( BinaryTreeNode<dataType> node )
   {
      return height (node.right) - height (node.left);
   }
   /**
    * height balance
    * @param node node currenty
    */
   public void fixHeight ( BinaryTreeNode<dataType> node )
   {
      node.height = Math.max (height (node.left), height (node.right)) + 1;
   }

   /**
    * rotate right
    * @param p BTN
    * @return a binary node
    */
   public BinaryTreeNode<dataType> rotateRight ( BinaryTreeNode<dataType> p )
   {
      BinaryTreeNode<dataType> q = p.left;
      p.left = q.right;
      q.right = p;
      fixHeight (p);
      fixHeight (q);
      return q;
   }

   /**
    * rotate left
    * @param q BTN
    * @return a binary node
    */
   public BinaryTreeNode<dataType> rotateLeft ( BinaryTreeNode<dataType> q )
   {
      BinaryTreeNode<dataType> p = q.right;
      q.right = p.left;
      p.left = q;
      fixHeight (q);
      fixHeight (p);
      return p;
   }

   /**
    * balance
    * @param p BTN
    * @return a binary node
    */
   
   public BinaryTreeNode<dataType> balance ( BinaryTreeNode<dataType> p )
   {
      fixHeight (p);
      if (balanceFactor (p) == 2)
      {
         if (balanceFactor (p.right) < 0) {

            p.right = rotateRight(p.right);
         }
         return rotateLeft (p);
      }
      if (balanceFactor (p) == -2)
      {
         if (balanceFactor (p.left) > 0) {

            p.left = rotateLeft(p.left);
         }
         return rotateRight (p);
      }
      return p;
   }

   //Start new code
   /**
    * insert
    * @param d key
    * @param s Statement
    * @param cs Confidence score
    */

   public void insert ( dataType d, String s, double cs )
   {
      root = insert(d, s, cs, root);
   }


   public BinaryTreeNode<dataType> insert ( dataType d, String s, double cs, BinaryTreeNode<dataType> node )
   {

      if (node == null) {
         return new BinaryTreeNode<dataType>(d, s, cs, null, null);

      }
      opCountInsert++;
      if (d.compareTo (node.data) <= 0) {
         node.left = insert(d, s, cs, node.left);
      }
      else
         node.right = insert (d,s,cs,node.right);
      return balance (node);
   }

   //End new node
   
   public void delete ( dataType d )
   {
      root = delete (d, root);
   }   
   public BinaryTreeNode<dataType> delete ( dataType d, BinaryTreeNode<dataType> node )
   {

      if (node == null) return null;
      if (d.compareTo (node.data) < 0)
         node.left = delete (d, node.left);
      else if (d.compareTo (node.data) > 0)
         node.right = delete (d, node.right);
      else
      {
         BinaryTreeNode<dataType> q = node.left;
         BinaryTreeNode<dataType> r = node.right;
         if (r == null)
            return q;
         BinaryTreeNode<dataType> min = findMin (r);
         min.right = removeMin (r);
         min.left = q;
         return balance (min);
      }
      return balance (node);
   }
   
   public BinaryTreeNode<dataType> findMin ( BinaryTreeNode<dataType> node )
   {
      if (node.left != null)
         return findMin (node.left);
      else
         return node;
   }

   public BinaryTreeNode<dataType> removeMin ( BinaryTreeNode<dataType> node )
   {
      if (node.left == null)
         return node.right;
      node.left = removeMin (node.left);
      return balance (node);
   }

   public BinaryTreeNode<dataType> find ( dataType d )
   {
      if (root == null)
         return null;
      else
         return find (d, root);
   }
   public BinaryTreeNode<dataType> find ( dataType d, BinaryTreeNode<dataType> node )
   {
      opCountSearch++;
      if (d.compareTo (node.data) == 0) 
         return node;

      //edited code

      if (d.compareTo (node.data) < 0) {
         return (node.left == null) ? null : find(d, node.left);

      }
      else
         return (node.right == null) ? null : find (d, node.right);

      //original code:
      /*
      else if (d.compareTo (node.data) < 0)
         return (node.left == null) ? null : find (d, node.left);
      else
         return (node.right == null) ? null : find (d, node.right);

       */
   }
   
   public void treeOrder ()
   {
      treeOrder (root, 0);
   }
   public void treeOrder ( BinaryTreeNode<dataType> node, int level )
   {
      if (node != null)
      {
         for ( int i=0; i<level; i++ )
            System.out.print (" ");
         System.out.println (node.data);
         treeOrder (node.left, level+1);
         treeOrder (node.right, level+1);
      }
   }
}

