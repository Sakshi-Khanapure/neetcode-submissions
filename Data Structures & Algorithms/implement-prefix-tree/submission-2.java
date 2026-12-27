class TreeNode {
    TreeNode[] children;
    boolean isWord;

    TreeNode() {
        this.children = new TreeNode[26];
        this.isWord = false;
    }
}

class PrefixTree {
   TreeNode root;
    public PrefixTree() {
         this.root=new TreeNode();
    }

    public void insert(String word) {
        TreeNode curr=root;
        for(int i=0;i<word.length();i++)
        {
            int index=word.charAt(i)-'a';
            if(curr.children[index]==null)
            {curr.children[index]=new TreeNode();
            }
            curr=curr.children[index];
        }
        curr.isWord=true;
    }

    public boolean search(String word) {
    TreeNode curr=root;
        for(int i=0;i<word.length();i++)
        {
            int index=word.charAt(i)-'a';
            if(curr.children[index]==null)
            { return false;
            }
            curr=curr.children[index];
        }
       return curr.isWord;
    }

    public boolean startsWith(String prefix) {
 TreeNode curr=root;
        for(int i=0;i<prefix.length();i++)
        {
            int index=prefix.charAt(i)-'a';
            if(curr.children[index]==null)
            { return false;
            }
            curr=curr.children[index];
        }
       return true;
    }
}
