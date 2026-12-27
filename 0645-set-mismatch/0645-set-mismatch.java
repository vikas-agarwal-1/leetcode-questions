class Solution {
    public int[] findErrorNums(int[] arr) {
        int [] result = new int[2];
        int n = arr.length;
        Arrays.sort(arr);
        long sum = 0;
        long sum1 = n * (n+1)/2;
        int j = 0;
        for(int i = 0; i<arr.length-1; i++) {
            if(arr[i] == arr[i+1]) {
                result[j++] = arr[i];
            }
            sum += arr[i];
        }
        sum += arr[arr.length-1];
        int missing = (int)((sum1)-(sum-result[0]));
        result[j] = missing;
        return result;
    }
}