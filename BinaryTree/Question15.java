public class Question15 {
    public static void main(String[] args){
         TreeNode root = new TreeNode(2);
         root.left = new TreeNode(1);
         root.right = new TreeNode(3);
         System.out.println(new Question15().isValidBST(root));
    }

    public boolean isValidBST(TreeNode root) {
       return isValidBST(root, Long.MIN_VALUE,Long.MAX_VALUE);
    }

    private boolean isValidBST(TreeNode node,long min, long max){
        if(node == null){
            return true;
        }
        if(node.val <= min || node.val >= max){
            return false;
        }
        return isValidBST(node.left, min, node.val) && isValidBST(node.right, node.val, max);
    }

    public static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;

        TreeNode(int val) {
            this.val = val;
        }
    }
}
