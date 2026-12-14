class Solution {
//     Why the shorter line can be discarded

// Say heights[i] = 3, heights[j] = 8, and the width is 10. The area is 3 * 10 = 30.

// Now keep i and try any other right line between them:
// - The width is smaller than 10.
// - The height is still at most 3, because line i caps it.

// So every remaining container using line i has an area below 30, whatever the heights inside are. Line i has already had its best result, so you can drop it with i++.
    public int maxArea(int[] heights) {
        int i = 0;
        int j = heights.length - 1;
        int max = 0;
        while (i < j) {
            int area = Math.min(heights[i], heights[j]) * (j - i);
            if (area > max) {
                max = area;
            }
            if (heights[i] > heights[j]) {
                j--;
            } else {
                i++;
            }
        }
        return max;
    }
}
