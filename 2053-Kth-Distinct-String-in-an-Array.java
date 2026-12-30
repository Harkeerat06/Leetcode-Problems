class Solution {
    public String kthDistinct(String[] arr, int k) {
        int n= arr.length;

        int count=0;
        HashMap<String, Integer> map= new HashMap<>();

        for(int i=0; i<n; i++)
        {
            map.put(arr[i], map.getOrDefault(arr[i], 0)+1);
        }

        for(int i=0; i<n; i++)
        {
            if(map.get(arr[i])==1)
                count++;
            
            if(count==k)
                return arr[i];
        }
        return "";
    }
}