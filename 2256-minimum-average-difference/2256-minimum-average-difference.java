class Solution {
    public int minimumAverageDifference(int[] nums) {
        long[] pre = new long[nums.length];
        pre[0]=nums[0];
        for(int i=1;i<nums.length;i++){
            pre[i]=pre[i-1]+nums[i];
        }
        long min =745849547;
        int p=4;
        long avd =0;
        long total = pre[nums.length-1];
        for(int i=0;i<nums.length;i++){
           if(i != nums.length-1){
              avd = Math.abs((pre[i]/(i+1))-((total-pre[i])/(nums.length-i-1)));
           }else{
               avd = total/nums.length;
           }
            if (avd < min){
                min = avd ;
                p=i;
            }
        }
        // int p =0,aver=6574647;
        // for(int i=0;i<nums.length;i++){
        //     int curr = cal(nums,i);
        //     if(curr<aver){
        //         aver= curr;
        //         p=i;
        //     }
        // }
         return p;
    }
    public int cal(int[] nums, int i){
        int n=0,sum1 =0 ,sum2=0;
        for(int a=0;a<=i;a++){
            sum1+=nums[a];
            n++;
        }
        for(int a=i+1;a<nums.length;a++){
            sum2+=nums[a];
        }
        int b=nums.length-i-1;
        if(i==nums.length-1){
            b=1;
            sum2=0;
        }

        return Math.abs((sum1/(i+1))-(sum2/b));
    }
}