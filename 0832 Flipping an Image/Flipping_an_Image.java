class Solution {
    public int[][] flipAndInvertImage(int[][] image) {
        int n = image.length - 1;

        // flipping horizontally first
        for(int i = 0; i < image.length; i++){
            for(int j = 0; j < image[i].length / 2; j++){
                int temp = image[i][j];
                image[i][j] = image[i][n - j];
                image[i][n - j] = temp;
            }
        }

        // inverting the numbers of the matrix
        for(int i = 0; i < image.length; i++){
            for(int j = 0; j < image[i].length; j++){
                if(image[i][j] == 1)
                    image[i][j] = 0;

                else if(image[i][j] == 0)
                    image[i][j] = 1;
            }
        }
        return image; 
    }
}
