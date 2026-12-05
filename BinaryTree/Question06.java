public class Question06 {
    public static void main(String[] args) {
        Integer[] root = {3,9,20,null,null,15,7};
        System.out.println(isBalanced(root));
    }
    public static boolean isBalanced(Integer[] root) {
       return checkHeight(root, 0) != -1;
    }
    private static int checkHeight(Integer[] nodes, int index){
        if(index >= nodes.length || nodes[index] == null) return 0;
        int left = checkHeight(nodes, 2 * index + 1);
        if(left == -1) return -1;
        int right = checkHeight(nodes, 2 * index + 2);
        if(right == -1) return -1;
        if(Math.abs(left - right) > 1){
            return -1;
        }
        return 1 + Math.max(left,right);
    }
}
