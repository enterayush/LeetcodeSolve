class Solution {
    public double largestTriangleArea(int[][] points) {
        double ans =0;
        for(int i =0;i<points.length;i++){
            for(int j =0;j<points.length;j++){
                for(int k =0;k<points.length;k++){
                    int x1= points[i][0];
                    int y1= points[i][1];
                    int x2= points[j][0];
                    int y2= points[j][1];
                    int x3= points[k][0];
                    int y3= points[k][1];
                    double area =(double) ((x1*(y2-y3)+x2*(y3-y1)+x3*(y1-y2)))/2;
                    ans = Math.max(ans,area);
                    
                }
            }
        }
        return ans;
    }
}