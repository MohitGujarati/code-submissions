class Solution {
    public List<List<Integer>> subsets(int[] nums) {
      List<List<Integer>> result=new ArrayList<>();

      backtrack(0,nums,new ArrayList<>(),result);

      return result;
        
    }

    private void backtrack(int index,int[] nums,List<Integer> current,List<List<Integer>> result){

      if(index==nums.length){
        result.add(new ArrayList<>(current));
        return;
      }

//Include 
      current.add(nums[index]);//Put my number on the plate
      backtrack(index+1,nums,current,result);//Hand the plate to next 
//Exclude
      current.remove(current.size()-1);//taking my number off the plate 

      backtrack(index+1,nums,current,result);//Hand the plate to the next frnd (with out my number)

    }
}