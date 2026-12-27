class WordDictionary {
    WordDictionary[] children;
    boolean isWord;
    public WordDictionary() {
        this.children=new WordDictionary[26];
        this.isWord=false;
    }

    public void addWord(String word) {
        WordDictionary curr=this;
        for(int i=0;i<word.length();i++)
        {
            int index=word.charAt(i)-'a';
            if(curr.children[index]==null)
            {
                curr.children[index]= new WordDictionary();
            }
            curr=curr.children[index];
        }
        curr.isWord=true;

    }

    public boolean search(String word) {
        return dfs(word,this,0);
    }
    public boolean dfs(String word,WordDictionary dict,int index)
    {
        if(index==word.length())
        {
            return dict.isWord;        }

        char ch=word.charAt(index);
        if(ch=='.')
        {
             // Wildcard: try every existing child
            for (WordDictionary child : dict.children) {
                if (child != null && dfs(word,child, index + 1)) {
                    return true;
                }
            }
            return false;
        }else
        {
            WordDictionary child=dict.children[ch-'a'];
            return(child!=null && dfs(word,child,index+1));
        }
    }
}
