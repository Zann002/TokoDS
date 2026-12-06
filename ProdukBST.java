public class ProdukBST {

    private class TreeNode {
        Produk data;
        TreeNode left;
        TreeNode right;
        TreeNode(Produk data) { this.data = data; }
    }

    private TreeNode root;

    
    public void insert(Produk p) {
        if (p == null) return;
        root = insert(root, p);
    }

    private TreeNode insert(TreeNode node, Produk p) {
        if (node == null) return new TreeNode(p);

        if (p.getKode() < node.data.getKode()) {
            node.left = insert(node.left, p);
        } else if (p.getKode() > node.data.getKode()) {
            node.right = insert(node.right, p);
        } else {
            node.data = p;  
        }
        return node;
    }

    
    public Produk search(int kode) {
        TreeNode cur = root;
        while (cur != null) {
            if (kode == cur.data.getKode()) return cur.data;
            cur = (kode < cur.data.getKode()) ? cur.left : cur.right;
        }
        return null;
    }

   
   
    public void delete(int kode) {
        root = delete(root, kode);
    }

    private TreeNode delete(TreeNode node, int kode) {
        if (node == null) return null;   

        if (kode < node.data.getKode()) {
            node.left = delete(node.left, kode);
        } else if (kode > node.data.getKode()) {
            node.right = delete(node.right, kode);
        } else {
           
            if (node.left == null) return node.right;
            if (node.right == null) return node.left;

            
            TreeNode successor = minNode(node.right);
            node.data = successor.data;
            node.right = delete(node.right, successor.data.getKode());
        }
        return node;
    }

   
    
    
    public void inorder() {
        if (root == null) {
            System.out.println("(tree kosong)");
            return;
        }
        inorder(root);
    }

    private void inorder(TreeNode node) {
        if (node == null) return;
        inorder(node.left);
        System.out.println(node.data);
        inorder(node.right);
    }

    
    public void preorder() {
        if (root == null) {
            System.out.println("(tree kosong)");
            return;
        }
        preorder(root);
    }

    private void preorder(TreeNode node) {
        if (node == null) return;
        System.out.println(node.data);
        preorder(node.left);
        preorder(node.right);
    }

    
    public void postorder() {
        if (root == null) {
            System.out.println("(tree kosong)");
            return;
        }
        postorder(root);
    }

    private void postorder(TreeNode node) {
        if (node == null) return;
        postorder(node.left);
        postorder(node.right);
        System.out.println(node.data);
    }

   
    public int tinggi() {
        return tinggi(root);
    }

    private int tinggi(TreeNode node) {
        if (node == null) return 0;
        return 1 + Math.max(tinggi(node.left), tinggi(node.right));
    }

   
    public Produk min() {
        return (root == null) ? null : minNode(root).data;
    }

    private TreeNode minNode(TreeNode node) {
        while (node.left != null) node = node.left;
        return node;
    }

    
    public Produk max() {
        if (root == null) return null;
        TreeNode cur = root;
        while (cur.right != null) cur = cur.right;
        return cur.data;
    }
}
