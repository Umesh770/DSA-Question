class Solution {
 List<String> ans=new ArrayList<>();
    public List<String> restoreIpAddresses(String s) {
        List<String> path=new ArrayList<>();
        backtrack(s,0,path);
        return ans;
    }
    public void backtrack(String s,int index,List<String> path){
        if(path.size()==4){
            if(index==s.length()){
                ans.add(String.join(".",path));
            }
            return;
        }
        for(int i=index;i<Math.min(index+3,s.length());i++){

            String part=s.substring(index,i+1);
            if(part.charAt(0)=='0' && part.length()>1) break;

            int num=Integer.parseInt(part);

            if(num>255){
                break;
            }

            path.add(part);
            backtrack(s,i+1,path);
            path.remove(path.size()-1);

        }
    }
}