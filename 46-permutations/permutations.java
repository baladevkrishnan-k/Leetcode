class Solution {
    public void cs(int l,int n,int[] nums,List<Integer> temp,int vis[],List<List<Integer>> res){
        if(l==n){
            res.add(new ArrayList(temp));
            return;
        }for(int i=0;i<n;i++){
            if(vis[i]==1){
                continue;
            }vis[i]=1;
            temp.add(nums[i]);
            cs(l+1,n,nums,temp,vis,res);
            temp.remove(temp.size()-1);
            vis[i]=0;
        }
    }
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> res=new ArrayList<>();
        List<Integer> temp=new ArrayList<>();
        int vis[]=new int[nums.length];
        cs(0,nums.length,nums,temp,vis,res);
        return res;
    }
}