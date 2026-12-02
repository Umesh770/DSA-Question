class Solution {
    List<List<String>> ans=new ArrayList<>();
    public List<List<String>> partition(String s) {
        List<String> path=new ArrayList<>();

        backtrack(s,0,path);
        return ans;
    }
    public boolean ispalindrome(String s){
        int l=0;
        int r=s.length()-1;
        while(l<r){
            if(s.charAt(l)!=s.charAt(r)){
                return false;
            }
            l++;
            r--;
        }
        return true;
    }
    public void backtrack(String s, int index,List<String> path){
        if(index==s.length()){
            ans.add(new ArrayList<>(path));
            return;
        }

        for(int i=index;i<s.length();i++){
            String sub=s.substring(index,i+1);
            if(ispalindrome(sub)){
                path.add(sub);
                backtrack(s,i+1,path);
                path.remove(path.size()-1);
            }
        }

    }
}