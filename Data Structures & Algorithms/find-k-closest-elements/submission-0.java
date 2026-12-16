class Solution {
    public List<Integer> findClosestElements(int[] arr, int k, int x) {
        int index = findTheIndex(arr,x);
        int l = index -1;
        int r = index ;
        while(r-l-1<k){
            if(l<0){
                r++;
            }else if (r>=arr.length){
                l--;
            }else if (Math.abs(arr[l]-x)<=Math.abs(arr[r]-x)){
                l--;
            }else{
                r++;
            }
        }
        List<Integer> result = new ArrayList<>();
        for (int i = l + 1; i < r; i++) {
            result.add(arr[i]);
        }
        return result;
    }


    int findTheIndex(int[] arr, int x){
      int low = 0;
      int high = arr.length-1;
      while(low<=high){
        int mid = low + (high-low)/2;
        if (arr[mid]>=x){
            high = mid -1;
        }else{
            low = mid+1;
        }
      }
      return low;
    }
}
