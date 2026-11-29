class Solution {
    public List<Integer> spiralOrder(int[][] matrix) {
        int row = matrix.length;
        int col = matrix[0].length;
        int minr  = 0;
        int minc = 0;
        int maxc = col-1;
        int maxr = row-1;
        int tne = row*col;
        int count=0;
        List<Integer> list = new ArrayList<>();
        while(minr<=maxr && minc<=maxc){
            for(int j= minc ;j<=maxc && count<tne;j++){
                list.add(matrix[minr][j]);
                count++;
            }
            minr++;
            for(int i=minr ; i<=maxr&&count<tne;i++){
                list.add(matrix[i][maxc]);
                count++;
            }
            maxc--;
            for(int j=maxc;j>=minc&&count<tne;j--){
                list.add(matrix[maxr][j]);
                count++;
            }
            maxr--;
            for(int i=maxr;i>=minr&&count<tne;i--){
                list.add(matrix[i][minc]);
                count++;
            }
            minc++;
        }
        return list;



    }
}