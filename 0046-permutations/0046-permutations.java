class Solution {
    List<List<Integer>> ans=new ArrayList<>();
    public List<List<Integer>> permute(int[] nums) {
       ArrayList<Integer> path=new ArrayList<>();
        backtrack(nums,0,path);
        return ans;
    }
    public void swap(int[] nums,int left,int right){
        int temp=nums[left];
        nums[left]=nums[right];
        nums[right]=temp;
    }
    public void backtrack(int[] nums,int index,ArrayList<Integer> path){
        if(index==nums.length){
             
            ans.add(new ArrayList<>(path));
            return;
        }
        for(int i=index;i<nums.length;i++){
            swap(nums,index,i);
            path.add(nums[index]);
            backtrack(nums,index+1,path);
            path.remove(path.size()-1);
             swap(nums,index,i);
        }
    }

}