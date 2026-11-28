package com.mycompany.csc229_bst_example;

/**
 *
 * @author MoaathAlrajab
 */
public class BinarySearchTree {
    private BstNode root;

    public boolean isEmpty() {
        return (this.root == null);
    }

    public void insert(Integer data) {

        System.out.print("[input: " + data + "]");
        if (root == null) {
            this.root = new BstNode(data);
            System.out.println(" -> inserted: " + data);
            return;
        }
        insertNode(this.root, data);
        System.out.print(" -> inserted: " + data);
        System.out.println();
    }

    private BstNode insertNode(BstNode root, Integer data) {

        BstNode tmpNode = null;
        System.out.print(" ->" + root.getData());
        if (root.getData() >= data) {
            System.out.print(" [L]");
            if (root.getLeft() == null) {
                root.setLeft(new BstNode(data));
                return root.getLeft();
            } else {
                tmpNode = root.getLeft();
            }
        } else {
            System.out.print(" [R]");
            if (root.getRight() == null) {
                root.setRight(new BstNode(data));
                return root.getRight();
            } else {
                tmpNode = root.getRight();
            }
        }
        return insertNode(tmpNode, data);
    }

    public void inOrderTraversal() {
        doInOrder(this.root);
        System.out.println();
    }

    private void doInOrder(BstNode root) {
        if (root == null) return;
        doInOrder(root.getLeft());
        System.out.print(" -> " + root.getData());
        doInOrder(root.getRight());
    }

    public void preOrderTraversal() {
        doPreOrder(this.root);
        System.out.println();
    }

    private void doPreOrder(BstNode root) {
        if (root == null) return;
        System.out.print(" -> " + root.getData());
        doPreOrder(root.getLeft());
        doPreOrder(root.getRight());
    }

    public Integer findHeight() {
        return heightInfo(this.root);
    }

    public int heightInfo(BstNode node) {
        if (node == null) {
            return -1;
        }
        int leftHeight = heightInfo(node.getLeft());
        int rightHeight = heightInfo(node.getRight());
        return 1 + Math.max(leftHeight, rightHeight);
    }

    public int findDepth(BstNode node) {
        if (node == null || this.root == null) {
            return -1;
        }
        return depthInfo(this.root, node, 0);
    }

    public int findDepth(Integer value) {
        BstNode current = this.root;
        while (current != null) {
            if (current.getData().equals(value)) {
                return findDepth(current);
            }
            current = (value <= current.getData()) ? current.getLeft() : current.getRight();
        }
        return -1;
    }

    private int depthInfo(BstNode current, BstNode target, int depth) {
        if (current == null) {
            return -1;
        }
        if (current == target || current.getData().equals(target.getData())) {
            return depth;
        }
        if (target.getData() <= current.getData()) {
            return depthInfo(current.getLeft(), target, depth + 1);
        } else {
            return depthInfo(current.getRight(), target, depth + 1);
        }
    }

    public void print() {
        System.out.println("\n==== BST Print ===== \n");
        print("", this.root, false);
        System.out.println();
    }

    private void print(String prefix, BstNode node, boolean isLeft) {
        if (node != null) {
            System.out.println(prefix + (isLeft ? "|-- " : "\\-- ") + node.getData());
            print(prefix + (isLeft ? "|   " : "    "), node.getRight(), true);
            print(prefix + (isLeft ? "|   " : "    "), node.getLeft(), false);
        }
    }
}
