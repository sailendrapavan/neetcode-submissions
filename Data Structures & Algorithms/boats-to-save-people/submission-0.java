class Solution {
    public int numRescueBoats(int[] people, int limit) {
        Arrays.sort(people);
        int i=0;
        int count =0;
        int j = people.length-1;
        while(i<=j){
           if(i==j)
           {
            count++;
            break;
           }
           int sum = people[i]+people[j];
           if(sum<=limit){
            i++;
            j--;
           }else {
              if(people[j]<=limit){
                j--;
              }else {
                i++;
              }
           }
           count++;
        }
        return count;
    }
}