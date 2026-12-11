class Solution {
    public boolean isValidSudoku(char[][] board) {

        // Check rows
        for(int i = 0; i < 9; i++)
        {
            for(int counter = 1; counter <= 9; counter++)
            {
                int c = 0;

                for(int j = 0; j < 9; j++)
                {
                    if(board[i][j] == (char)(counter + '0'))
                    {
                        c++;
                    }

                    if(c > 1)
                        return false;
                }
            }
        }

        // Check columns
        for(int i = 0; i < 9; i++)
        {
            for(int counter = 1; counter <= 9; counter++)
            {
                int c = 0;

                for(int j = 0; j < 9; j++)
                {
                    if(board[j][i] == (char)(counter + '0'))
                    {
                        c++;
                    }

                    if(c > 1)
                        return false;
                }
            }
        }

        // Check 3x3 boxes
        for(int i = 0; i < 9; i += 3)
        {
            for(int j = 0; j < 9; j += 3)
            {
                for(int counter = 1; counter <= 9; counter++)
                {
                    int c = 0;

                    for(int r = i; r < i + 3; r++)
                    {
                        for(int col = j; col < j + 3; col++)
                        {
                            if(board[r][col] == (char)(counter + '0'))
                            {
                                c++;
                            }

                            if(c > 1)
                                return false;
                        }
                    }
                }
            }
        }

        return true;
    }
}
