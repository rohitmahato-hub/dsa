import javax.swing.tree.TreeNode;
public class Question07{
    public static void main(String[] args) {
       Integer[] root = {1,2,3,4,5};
       System.out.println(diameterOfBinaryTree(root));
    }
    public static int diameterOfBinaryTree(Integer[] root) {
        int[] diameter = new int[1];
        height(root, 0, diameter);
        return diameter[0];
    }
    private static int height(Integer[] nodes, int index, int[] diameter){
        if(index >= nodes.length || nodes[index] == null){
            return 0;
        }
        int lh = height(nodes, 2 * index + 1, diameter);
        int rh = height(nodes, 2 * index + 2, diameter);
        diameter[0] = Math.max(diameter[0], lh+rh);
        return 1+Math.max(lh,rh);
    }
}