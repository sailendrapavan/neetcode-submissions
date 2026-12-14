class Solution {
    public int numRescueBoats(int[] people, int limit) {
        int m = Arrays.stream(people).max().getAsInt();
        int[] count = new int[m+1];
        for(int p : people){
            count[p]++;
        }

        int index=0;
        int pp =0;
        while(index<count.length-1){
            if(count[index]==0){
                index++;
            }
            while(count[index]!=0)
            {
                people[pp] = index;
                pp++;
                count[index]--;
            }
        }
        for(int i =0;i<people.length;i++){
            System.out.println(people[i]);
        }

        int i=0;
        int counter =0;
        int j = people.length-1;
        while(i<=j){
           if(i==j)
           {
            counter++;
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
           counter++;
        }
        return counter;
    }
}