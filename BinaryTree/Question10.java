import javax.swing.tree.DefaultMutableTreeNode;
import javax.swing.tree.TreeNode;

public class Question10 {
    public static void main(String[] args) {
        DefaultMutableTreeNode root = new DefaultMutableTreeNode(1);
        DefaultMutableTreeNode node2 = new DefaultMutableTreeNode(2);
        DefaultMutableTreeNode node3 = new DefaultMutableTreeNode(3);
        root.add(node2);
        root.add(node3);
        node2.add(new DefaultMutableTreeNode(4));
        node2.add(new DefaultMutableTreeNode(5));
        node3.add(new DefaultMutableTreeNode(6));
        System.out.println(new Question10().countNodes(root));
    }
    public int countNodes(TreeNode root) {
       if(root == null){
        return 0;
       } 
       int left = leftDepth(root);
       int right = rightDepth(root);
       if(right == left){
        return (1 << left) -1;
       }
    return 1 + countNodes(childAt(root, 0)) + countNodes(childAt(root, 1));
    }
    private int leftDepth(TreeNode node){
        int depth = 0;
        while(node != null){
            node = childAt(node, 0);
            depth++;
        }
        return depth;
    }
    private int rightDepth(TreeNode node){
        int depth = 0;
        while(node != null){
            node = childAt(node, 1);
            depth++;
        }
        return depth;
    }

    private TreeNode childAt(TreeNode node, int index) {
        return node.getChildCount() > index ? node.getChildAt(index) : null;
    }
}
