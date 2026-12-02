class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        int pointerM = 0;
        int pointerN = 0;
        int[] newArray = new int[n + m];
        int index = 0;
        // case 1: They are the same lenght
        while(pointerM < m && pointerN < n){

            // Case 1: element at pointerM is less that element at pointerN
            if(nums1[pointerM] < nums2[pointerN]){
                newArray[index] = nums1[pointerM];
                index++;
                pointerM++;
            }

            // Case 2: element at pointerN is less that element at pointerM
            else if(nums1[pointerM] > nums2[pointerN]){
                newArray[index] = nums2[pointerN];
                index++;
                pointerN++;
            }

            // Case 3: element at pointerM is equal to element at pointerN
            else{
                newArray[index] = nums1[pointerM];
                index++;

                newArray[index] = nums2[pointerN];
                index++;

                pointerM++;
                pointerN++;
            }
        }

        // case 2: Check to see that there are still elements in M to be cleared
        if(pointerM < m){
            while(pointerM < m){
                newArray[index] = nums1[pointerM];
                index++;
                pointerM++;
            }
        }

        // case 3: Check to see that there are still elements in N to be cleared
        else if(pointerN < n){
            while(pointerN < n){
                newArray[index] = nums2[pointerN];
                index++;
                pointerN++;
            }
        }

        // reassign the elements of nums1 to be equal to the elements of the new merged array
        for(int i = 0; i < m + n; i++){
            nums1[i] = newArray[i];
        }
    }
}
