
class Solution {
    public List<Integer> spiralOrder(int[][] matrix) {
        int n = matrix.length;
        int m = matrix[0].length;

        int topRow = 0;
        int bottomRow = n - 1;
        int leftCol = 0;
        int rightCol = m - 1;

        List<Integer> ans = new ArrayList<>();

        while (topRow <= bottomRow && leftCol <= rightCol) {

            // 1. Left to Right
            for (int i = leftCol; i <= rightCol; i++) {
                ans.add(matrix[topRow][i]);
            }
            topRow++;

            // 2. Top to Bottom
            for (int j = topRow; j <= bottomRow; j++) {
                ans.add(matrix[j][rightCol]);
            }
            rightCol--;

            // 3. Right to Left
            if (topRow <= bottomRow) {
                for (int i = rightCol; i >= leftCol; i--) {
                    ans.add(matrix[bottomRow][i]);
                }
                bottomRow--;
            }

            // 4. Bottom to Top
            if (leftCol <= rightCol) {
                for (int j = bottomRow; j >= topRow; j--) {
                    ans.add(matrix[j][leftCol]);
                }
                leftCol++;
            }
        }

        return ans;
    }
}
