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
        int[] l1=new int[n1];
        int[] r1=new int[n2];
        for(int x=0;x<n1;x++){
            l1[x]=nums[x+l];
        }
        for(int x=0;x<n2;x++){
            r1[x]=nums[mid+x+1];
        }
        int i=0;
        int j=0;
        int k=l;
        while(i<n1 && j<n2){
            if(l1[i]<=r1[j]){
                nums[k]=l1[i];
                i++;
            }
            else{
                nums[k]=r1[j];
                j++;
            }
            k++;
        }
        while(i<n1){
            nums[k++]=l1[i++];
        }
        while(j<n2){
            nums[k++]=r1[j++];
        }
    }

    public void sortColors(int[] nums) {
        mergeSort(nums,0,nums.length-1);
        
    }
}