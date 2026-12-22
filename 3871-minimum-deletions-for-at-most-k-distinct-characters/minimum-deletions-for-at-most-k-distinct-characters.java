class Solution {
    public int minDeletion(String s, int k) {
        int arr[]=new int[s.length()];
        HashMap <Character,Integer> frequency=new HashMap<>();
        char temp;
        for(int i=0;i<s.length();i++){
             temp=s.charAt(i);
             int count=0;

             if(frequency.containsKey(temp)){
                continue;
             }
              for(int j=0;j<s.length();j++){
                  if(temp==s.charAt(j)){
                    count++;



                  }
              }
              frequency.put(temp,count);

        }
        int index=0;
        for(int lag:frequency.values()){
            arr[index]=lag;
            index++;
        }
        Arrays.sort(arr,0,index);

        int result=0;
        for(int i=0;i<frequency.size()-k;i++){
            result=result+arr[i];
        }
        return result;

        
    }
}