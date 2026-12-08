class Solution {
    public boolean isValidSudoku(char[][] board) {
        // Set<Character>[] rows = new HashSet[9];
        // Set<Character>[] cols = new HashSet[9];
        // Set<Character>[] boxes = new HashSet[9];

        // for(int i=0; i<9; i++){
        //     rows[i] = new HashSet<>();
        //     cols[i] = new HashSet<>();
        //     boxes[i] = new HashSet<>();
        // }

        // for(int i=0 ;i<9; i++){
        //     for(int j=0; j<9; j++){

        //         if(board[i][j] == '.'){
        //             continue;
        //         }
        //     int k = ((i/3)*3)+(j/3);

        //     if(!rows[i].add(board[i][j]) || !cols[j].add(board[i][j]) || !boxes[k].add(board[i][j])){
        //     return false;
        //     }
        //     }
        // }
        // return true;







        // Second try
        Set<Character>[] line = new HashSet[9];
        Set<Character>[] col = new HashSet[9];
        Set<Character>[] box = new HashSet[9];

        for(int i=0; i<9; i++){
            line[i] = new HashSet<>();
            col[i] = new HashSet<>();
            box[i] = new HashSet<>();
        }

        for(int i=0; i<9; i++){
            for(int j=0; j<9; j++){

                int k = ((i/3)*3) + (j/3);

                if(board[i][j] == '.'){
                    continue;
                }

                if(!line[i].add(board[i][j]) || !col[j].add(board[i][j]) || !box[k].add(board[i][j])){
                    return false;
                }
            }

        }

        return true;
    }

}
