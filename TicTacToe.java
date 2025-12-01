import java.util.Scanner;

public class TicTacToe
{   
    public static void main(String[] args)
    {
        Scanner in = new Scanner(System.in);
         
        int row = 1;
        int column = 1;
        char player = 'X';
        char[][] grid = new char[3][3];
        for (int r = 0; r < grid.length; r++)
        {
            for (int c = 0; c < grid[r].length; c++)
            {
                grid[r][c] = ' ';
            }
            System.out.println();
        }
        
        printGrid(grid);
        while (true)
        {
            System.out.print(player + ", make your next move 'row,col': ");
            String input = in.nextLine();
            
            while (input.length() != 3 || !Character.isDigit(input.charAt(0)) || !Character.isDigit(input.charAt(2)) || input.charAt(1) != ',')
            {
                System.out.println("enter valid input ple: ");
                input = in.nextLine();
            }
                            
            row = Integer.parseInt(input.substring(0, 1));
            column = Integer.parseInt(input.substring(2));
            
            // check valid input
            while (row < 1 || row > 3 || column < 1 || column > 3 || grid[row-1][column-1] != ' ')
            {
                System.out.println("enter valid move ple: ");
                input = in.nextLine();
            
                // check valid move
                while (input.length() != 3 || !Character.isDigit(input.charAt(0)) || !Character.isDigit(input.charAt(2)) || input.charAt(1) != ',')
                {
                    System.out.println("enter a valid inp pls: ");
                    input = in.nextLine();
                }
                row = Integer.parseInt(input.substring(0, 1));
                column = Integer.parseInt(input.substring(2));
            }
            
            //set move
            grid[row-1][column-1] = player;
            
            printGrid(grid);
            if (checkWin(grid, player))
            {
                System.out.println(player + " wins yay yippee");
                break;
            }
            
            //switch player
            if (player == 'X') player = 'O';
            else player = 'X';
            

        }
    }

    public static boolean checkWin(char[][] gr, char player)
    {
        //check rows
        for (int r = 0; r < gr.length; r++)
        {
            if (gr[r][0]==gr[r][1]&&gr[r][1]==gr[r][2]&&gr[r][2]==player)
            {
                return true;
            }
        }
        
        //check columns
        for (int c = 0; c < gr.length; c++)
        {
            if (gr[0][c]==gr[1][c]&&gr[1][c]==gr[2][c]&&gr[2][c]==player)
            {
                return true;
            }
        }
        
        //check diagonals
        if (gr[0][0]==gr[1][1]&&gr[1][1]==gr[2][2]&&gr[2][2]==player) return true;
        if (gr[0][2]==gr[1][1]&&gr[1][1]==gr[2][0]&&gr[2][0]==player) return true;
        
        return false;
    }
    
    public static void printGrid(char[][] gr)
    {
        System.out.print("\f");
        System.out.println("(1)(2)(3)");
        
        for (int r = 0; r < gr.length; r++)
        {
            for (int c = 0; c < gr[r].length; c++)
            {
                System.out.print("[" + gr[r][c] + "]");
            }
            System.out.print("(");
            System.out.println(r+1 + ")");
        }
    }
    
    public static void handleInvalid()
    {
        System.out.println("Please enter a valid move 'row,col'");
    }
}


