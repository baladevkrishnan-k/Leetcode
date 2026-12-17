class Solution {
    public void cs(int i,int t,int[] can,List<Integer> temp,List<List<Integer>> res){
        if(t==0){
            res.add(new ArrayList<>(temp));
            return;
        } if(i>=can.length){
            return;
        }
        if(can[i]<=t){
            temp.add(can[i]);
            cs(i,t-can[i],can,temp,res);
            temp.remove(temp.size()-1);
        }
        cs(i+1,t,can,temp,res);
    }
    public List<List<Integer>> combinationSum(int[] can, int t) {
        List<List<Integer>> res=new ArrayList<>();
        List<Integer> temp=new ArrayList<>();
        cs(0,t,can,temp,res);
        return res;
    }
}