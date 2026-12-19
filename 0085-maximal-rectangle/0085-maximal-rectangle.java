class Solution {
    public int maximalRectangle(char[][] matrix) {
        int rows=matrix.length, cols=matrix[0].length;
        int[] heights=new int[cols];
        int maxarea=0;
        for(int i=0;i<rows;i++){
            for(int j=0;j<cols;j++){
                if(matrix[i][j]=='1') heights[j]+=1;
                else heights[j]=0;
            }
             maxarea=Math.max(maxarea,largestarea(heights));
        }
       return maxarea;
    }
    public int largestarea(int []heights){
        int n=heights.length, maxarea=0;
        Stack<Integer> s= new Stack<>();
        for(int i=0;i<=n;i++){
            int h= (i==n) ? 0 : heights[i];
            while(!s.isEmpty() && h<heights[s.peek()]){
                int height=heights[s.pop()];
                int width= s.isEmpty() ? i : i-s.peek() -1;
                int area=height*width;
                maxarea=Math.max(maxarea,area);
            }
            s.push(i);
        }
        return maxarea;
    }
}