class Solution {
    List<List<Integer>> ans=new ArrayList<>();
    public List<List<Integer>> permuteUnique(int[] nums) {
         List<Integer> path=new ArrayList<>();
       
        backtrack(nums,0,path);
       
        return ans;
    }
    public void swap(int[] nums,int l,int r){
            int temp=nums[l];
            nums[l]=nums[r];
            nums[r]=temp;
    }
    public void backtrack(int[] nums,int index,List<Integer> path){
        
        if(index==nums.length){
           
           
            ans.add(new ArrayList<>(path));
            
            return;
        }
        HashSet<Integer> set=new HashSet<>();
        for(int i=index;i<nums.length;i++){
           if(set.contains(nums[i])){
                continue;
            }
            set.add(nums[i]);
            swap(nums,index,i);
             path.add(nums[index]);
            backtrack(nums,index+1,path);
            path.remove(path.size()-1);
             swap(nums,index,i);
        }
    }
}