class Solution {
    public int[][] flipAndInvertImage(int[][] image) {
        int[][] arr=new int[image.length][image.length];
        for(int i=0;i<image.length;i++){
            for(int j=0;j<image.length;j++){
                if(image[i][j]==0){
                    image[i][j]=1;
                }
                else if(image[i][j]==1){
                    image[i][j]=0;
                }
            }
        }
        for(int i=0;i<image.length;i++){
            for(int j=image.length-1;j>=0;j--){
                arr[i][image.length-1-j]=image[i][j];
            }
        }
        return arr;
    }
}