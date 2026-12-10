class Solution {
    public List<Integer> spiralOrder(int[][] matrix) {

        int columns = matrix[0].length;
        int rows = matrix.length;

        int total_ele = rows * columns;
        int te = 0;

        int new1[] = new int[total_ele];
        int k = 0;

        int top = 0, bottom = rows - 1;
        int left = 0, right = columns - 1;

        while (k < total_ele) {

            for (int j = left; j <= right && k < total_ele; j++) {
                new1[k++] = matrix[top][j];
            }
            top++;

            for (int i = top; i <= bottom && k < total_ele; i++) {
                new1[k++] = matrix[i][right];
            }
            right--;

            for (int j = right; j >= left && k < total_ele; j--) {
                new1[k++] = matrix[bottom][j];
            }
            bottom--;

            for (int i = bottom; i >= top && k < total_ele; i--) {
                new1[k++] = matrix[i][left];
            }
            left++;
        }

        List<Integer> ans = new ArrayList<>();

        for (int i = 0; i < total_ele; i++) {
            ans.add(new1[i]);
        }

        return ans;
    }
}
