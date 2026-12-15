class Solution {
    public boolean isValidSudoku(char[][] board) {
        //1. Using HashSet with string keys, TimeComplexity=O(1) and SpaceComplexity=O(1).
            HashSet<String> set = new HashSet<>();
            for(int i=0; i<9; i++){
                for(int j=0; j<9; j++){
                    char ch = board[i][j];
                    if(ch != '.'){
                        if(!set.add(ch+"in row"+i) || !set.add(ch+"in col"+j) || !set.add(ch+"in box"+(i/3)+(j/3))) return false;
                    }
                }
            }
            return true;
    }
}
