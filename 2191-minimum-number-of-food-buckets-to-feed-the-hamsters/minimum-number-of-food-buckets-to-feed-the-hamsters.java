class Solution {
    public int minimumBuckets(String hamsters) {
        char[] arr=hamsters.toCharArray();
        int sum=0;
        for(int i=0;i<arr.length;i++) {
            if(arr[i]=='H') {
                if(i>0 && arr[i-1]=='G') {
                    continue;}
                if(i+1<arr.length && arr[i+1]=='.') {
                    arr[i+1]='G';
                    sum++;
                }
                else if(i>0 && arr[i-1]=='.') {
                    arr[i-1]='G';
                    sum++;
                }
                else {
                    return -1;
             }
            }
}
return sum;
    }
}