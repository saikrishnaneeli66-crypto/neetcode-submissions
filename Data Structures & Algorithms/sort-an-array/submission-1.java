class Solution {
    private static void mergeSort(int[] nums,int l,int r){
        if(l<r){
            int mid=l+(r-l)/2;
            mergeSort(nums,l,mid);
            mergeSort(nums,mid+1,r);
            merge(nums,l,mid,r);
        }

    }
    private static void merge(int[] nums,int l,int mid,int r){
        int n1=mid-l+1;
        int n2=r-mid;
        int[] larr=new int[n1];
        int[] rarr=new int[n2];
        for(int x=0;x<n1;x++){
            larr[x]=nums[x+l];
        }
        for(int x=0;x<n2;x++){
            rarr[x]=nums[mid+x+1];
        }
        int i=0;
        int j=0;
        int k=l;

        while(i<n1 && j<n2){
            if(larr[i]<=rarr[j]){
                nums[k]=larr[i];
                i++;
            }
            else{
                nums[k]=rarr[j];
                j++;
            }
            k++;
        }
        while(i<n1){
            nums[k++]=larr[i++];
        }
        while(j<n2){
            nums[k++]=rarr[j++];
        }
    }
    public int[] sortArray(int[] nums) {
        int r=nums.length-1;
        int l=0;
        mergeSort(nums,l,r);

        return nums;
        
    }
}