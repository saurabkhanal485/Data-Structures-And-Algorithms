package com.demo.tree;


public class MyBinarySearchTree {

    Node root;

    // Inner Node class
    class Node {
        int data;
        Node left;
        Node right;

        public Node(int data) {
            this.data = data;
            left = null;
            right = null;
        }
    }

    // Constructor
    public MyBinarySearchTree() {
        root = null;
    }

    // Insert a node
  public void insertNode(int key) {
	  root=insertData(root,key);
  }

    private Node insertData(Node root, int key) {
      Node newNode =new Node(key);
      if(root==null) {
    	  root=newNode;
    	  return root;
      }else {
    	  if(key<root.data) {
    		  root.left=insertData(root.left,key);
    	  }else {
    		  root.right=insertData(root.right,key);
    	  }
    	  return root;
    		  
    	  }
      }
       
    // Inorder traversal
    public void inorder() {
        inorderTraversal(root);
        System.out.println();
    }

    private void inorderTraversal(Node root) {
        if (root != null) {
            inorderTraversal(root.left);
            System.out.print(root.data + " ");
            inorderTraversal(root.right);
        }
    }

    // Search a value
    boolean search(int value) {
        return searchRec(root, value);
    }

    private boolean searchRec(Node root, int value) {
        if (root == null)
            return false;
        if (root.data == value)
            return true;
        if (value < root.data)
            return searchRec(root.left, value);
        else
            return searchRec(root.right, value);
    }
    public static void main(String[] args) {
        MyBinarySearchTree bst = new MyBinarySearchTree();
        bst.insertNode(50);
        bst.insertNode(30);
        bst.insertNode(70);
        bst.insertNode(20);
        bst.insertNode(40);
        bst.insertNode(60);
        bst.insertNode(80);

        System.out.println("Inorder traversal:");
        bst.inorder();

        int num = 40;
        if (bst.search(num))
            System.out.println(num + " exists in the tree.");
        else
            System.out.println(num + " does not exist in the tree.");
    }
}
		
	
		
	

				
	
	



















