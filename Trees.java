package Tree;

import java.util.LinkedList;
import java.util.Queue;

public class Trees {
    public static class Node{
        int data;
        Node right;
        Node left;

        public Node(int data){
            this.data=data;
            this.right=null;
            this.left=null;
        }
        
    }
    
    static class BinaryTree{
        static int idx=-1;
        
        // buildTree function
        public static Node buildTree(int node[]){
            idx++;
            if(node[idx]==-1){
                return null;
            }
            Node newNode=new Node(node[idx]);
            newNode.left=buildTree(node);
            newNode.right=buildTree(node);

            return newNode;

        }
        
    }
    
    // preOrder Traversal 
    public static void preOrder(Node root){
            if(root==null){
                System.out.print("-1 ");
                return;
            }
            System.out.print(root.data+" ");
            preOrder(root.left);
            preOrder(root.right);

    }

    // inOrder Traversal
    public static void inOrder(Node root){
        if(root ==null){
            System.out.print("-1 ");
            return;
        }
        inOrder(root.left);
        System.out.print(root.data+" ");
        inOrder(root.right);
    }

    // postOrder Traversal
    public static void postOrder(Node root){
        if(root==null){
            System.out.print("-1 ");
            return;
        }
        postOrder(root.left);
        postOrder(root.right);
        System.out.print(root.data+" ");
    }

    // levelOrder Traversal
    public static void levelOrder(Node root){
        if(root==null){
            System.out.println("The tree is empty");
            return;
        }
        Queue<Node> q=new LinkedList<>();
        q.add(root);
        q.add(null);

        while(!q.isEmpty()){
            Node currNode=q.remove();
            if(currNode==null){
                System.out.println();
                if(q.isEmpty()){
                    break;
                }else{
                    q.add(null);
                }

            }else{
                System.out.print(currNode.data+" ");
                if(currNode.left!=null){
                    q.add(currNode.left);
                }
                if(currNode.right!=null){
                    q.add(currNode.right);
                }
            }
        }
    }

    // Count of Nodes
    public static int countOfNodes(Node root){
        if(root==null){
            return 0;
        }
        int leftNodes=countOfNodes(root.left);
        int rightNode=countOfNodes(root.right);
        
        return leftNodes+rightNode+1;
    }
    
    // Sum of Nodes
    public static int sumOfNodes(Node root){
        if(root==null){
            return 0;
        }
        int leftsum=sumOfNodes(root.left);
        int rightsum=sumOfNodes(root.right);
        
        return leftsum + rightsum + root.data;
    }

    // Height of tree
    public static int heightOfTree(Node root){
        if(root==null){
            return 0;
        }

        int leftHeight=heightOfTree(root.left);
        int leftRight=heightOfTree(root.right);
        int treeHeight=Math.max(leftHeight, leftRight)+1;
        
        return treeHeight;

    }

    // Diameter of tree
    public static int Diameter(Node root){
        if(root==null){
            return 0;
        }

        int Diam1=Diameter(root.left);
        int Diam2=Diameter(root.right);
        int Diam3=heightOfTree(root.left)+heightOfTree(root.right);
        
        return Math.max(Diam3, Math.max(Diam2, Diam1))+1;
    }

    // Diameter of tree but with Time Complexcity O(N)
    static class TreeInfo{
        int ht;
        int diam;
        
        TreeInfo(int ht, int diam){
            this.ht=ht;
            this.diam=diam;
        }

    }
    public static TreeInfo Diameter2(Node root){
        if(root==null){
            return new TreeInfo(0, 0);
        }

        TreeInfo left=Diameter2(root.left);
        TreeInfo right=Diameter2(root.right);

        int myHeight=Math.max(left.ht, right.ht) + 1 ;

        int diam1=left.diam;
        int diam2=right.diam;
        int diam3= left.ht + right.ht + 1;

        int myDiam=Math.max(Math.max(diam1, diam2), diam3);
        TreeInfo myTreeInfro=new TreeInfo(myHeight, myDiam);
        return myTreeInfro;

    }

    public static void main(String[] args) {
        int node[]={1,2,4,-1,-1,5,-1,-1,3,-1,6,-1,-1};
        BinaryTree tree=new BinaryTree();
        Node root= tree.buildTree(node);

        System.out.println(root.data);
        preOrder(root);
        System.out.println();
        inOrder(root);
        System.out.println();
        postOrder(root);
        System.out.println();
        levelOrder(root);
        System.out.println("Total Nodes in the Tree are : "+countOfNodes(root));
        // System.out.println();
        System.out.println("Total sum of the data of Nodes in the given tree is :"+ sumOfNodes(root));
        System.out.println("Height of the tree is : "+heightOfTree(root));
        
        // To find Diameter with time complexcity = O(N^2) 
        // System.out.println("Diameter of the Tree is : "+Diameter(root));
        
        // To find Diameter with time complexcity = O(N)
        System.out.println("Diameter of the Tree is : "+Diameter2(root).diam);
        
    }
}
