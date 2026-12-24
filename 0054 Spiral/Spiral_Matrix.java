class Solution {
    public List<Integer> spiralOrder(int[][] matrix) {
        List<Integer> list = new LinkedList<>();

        int rightEnd = matrix[0].length;
        int rightStart = 0;
        int upStart = 0;
        int downEnd = matrix.length;

        // right, down, left, up
        while(rightStart < rightEnd && upStart < downEnd){
            
            if(rightStart < rightEnd){
                for(int i = rightStart; i < rightEnd; i++){
                    list.add(matrix[upStart][i]);
                }
                upStart++;
            }

            // up to down
            if(upStart < downEnd){
                for(int i = upStart; i < downEnd; i++){
                    list.add(matrix[i][rightEnd - 1]);
                }
                rightEnd--;
            }

            if(upStart < downEnd){
                for(int i = rightEnd - 1; i >= rightStart; i--){
                    list.add(matrix[downEnd - 1][i]);
                }
                downEnd--;
            }

            if(rightStart < rightEnd){
                for(int i = downEnd - 1; i >= upStart; i--){
                    list.add(matrix[i][rightStart]);
                }
                rightStart++;
            }
        }
        return list;
    }
}
