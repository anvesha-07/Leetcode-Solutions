class Solution {
    public String kthDistinct(String[] arr, int k) {
        int count = 0;
        Map<String,Integer>mpp=new HashMap<>();
        for(int i = 0;i<arr.length;i++){
            mpp.put(arr[i],mpp.getOrDefault(arr[i],0)+1);
        }
        for(int i =0;i<arr.length;i++){
            if(mpp.get(arr[i])==1){
                count++;
                if(count==k){
                    return arr[i];
                
                }
            }
            
        }
        return "";
        
    }
}