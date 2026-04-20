
package fourqueens;

import javax.swing.JOptionPane;

public class FourQueens {

    public static void main(String[] args) {
        int [][]board = new int[4][4];
        print(board);
        if(!addQueen(0,board))
            JOptionPane.showMessageDialog(null, "Solution doesn't exist!");
    }
    
    static boolean addQueen(int col, int[][]board){   //add new queen
        if(col==4)
            return true;   
        for(int i=0; i<4; i++){
            if(safe(board,i,col)){
                board[i][col]=1;   
                print(board);
                
                if(addQueen(col+1, board))   //recursion for the next column
                    return true;
                
                board[i][col]=0;   //backtrack: remove queen if doesn't lead to solution
            }
        }
        return false;
   }
    
    static boolean safe(int[][]board, int row, int col){   //make sure position is safe
        int i;
        int j;
        for(j=0; j<col; j++){   //check row on the left
            if(board[row][j]==1)
                return false;
        }
        for(i=row, j=col; i>=0 && j>=0; i--, j--){   //check upper left diagonal
            if(board[i][j]==1)
                return false;
        }
        for(i=row, j=col; i<4 && j>=0; i++, j--){   //check lower left diagonal
            if(board[i][j]==1)
                return false;
        }
        return true;
    }
    
    static void print(int[][]board){   //print board
        for(int i=0; i<4; i++){
            for(int j=0; j<4; j++){
                System.out.print(board[i][j]+" ");
            }
            System.out.println();
        }
        System.out.println(); 
    }
}
