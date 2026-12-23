class Solution {
    public boolean isValidSudoku(char[][] board) {

        for(int i=0;i<9;i++)
        {
            HashSet<Character> set=new HashSet<>();
            for(int j=0;j<9;j++)
            {
                if(board[i][j]!='.')
                {
                    if(set.contains(board[i][j]))
                    return false;
                    else
                    set.add(board[i][j]);
                }
            }
        }
        for(int i=0;i<9;i++)
        {
            HashSet<Character> set=new HashSet<>();
            for(int j=0;j<9;j++)
            {
                if(board[j][i]!='.')
                {
                    if(set.contains(board[j][i]))
                    return false;
                    else
                    set.add(board[j][i]);
                }
            }
        }
        
        for(int i=0;i<9;i+=3)
        {
           
            for(int j=i;j<9;j+=3)
            {
                 HashSet<Character> set=new HashSet<>();
                for(int r=i;r<i+3;r++)
                {
                    for(int c=j;c<j+3;c++)
                    {
                        if(board[r][c]!='.')
                    {
                        if(set.contains(board[r][c]))
                        return false;
                        else
                        set.add(board[r][c]);
                    }
                    }
                }
                
            }
        }

        return true;
    }
}
