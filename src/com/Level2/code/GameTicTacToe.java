// Level 2 - Task 1: Develop a two-player console Tic-Tac-Toe game

package com.Level2.code;

import java.util.Scanner;
// Note - Enter 0 0 for 1st block, likewise --- 0 1 -> 2nd / 0 2 -> 3rd / 1 0 -> 4th 
//                    1 1 -> 5th / 1 2 -> 6th / 2 0 -> 7th / 2 1 -> 8th / 2 2 -> 9th
public class GameTicTacToe {

    public static void main(String[] args) {

        System.out.println("Welcome to Tic-Tac-Toe");

        Scanner sc = new Scanner(System.in);
        
		char [][] board = { {' ', ' ', ' '}, {' ', ' ', ' '}, {' ', ' ', ' '} };
		
		// starts with player x till 9 moves
        char player = 'X';
        
        for (int turn = 0; turn < 9; turn++) {

            // Print board
            for (int i = 0; i < 3; i++) {
                System.out.println("-------------");
                for (int j = 0; j < 3; j++) {
                    System.out.print("| " + board[i][j] + " ");
                }
                System.out.println("|");
            }
            System.out.println("-------------");

            // Input
            System.out.println("Player " + player + " enter row and column (0-2):");
            int row = sc.nextInt();
            int col = sc.nextInt();

            // Range check - should enter 0 1 2 /   not less than 0 , not greater than 2 
            if (row < 0 || row > 2 || col < 0 || col > 2) {
                System.out.println("Invalid input! Enter between 0-2");
                turn--;
                continue;
            }

            // Already filled check
            if (board[row][col] != ' ') {
                System.out.println("Cell already filled!");
                turn--;
                continue;
            }

            board[row][col] = player;

            //Win check
            if (checkWin(board, player)) {
                printBoard(board);
                System.out.println("Player " + player + " wins!  Congratulations......");
                break;
            }

            // Switch player
            player = (player == 'X') ? 'O' : 'X';

            // Draw condition
            if (turn == 8) {
                printBoard(board);
                System.out.println("Game Draw!");
            }
        }

        sc.close();
    }

    // Print function
    static void printBoard(char[][] board) {
        for (int i = 0; i < 3; i++) {
            System.out.println("-------------");
            for (int j = 0; j < 3; j++) {
                System.out.print("| " + board[i][j] + " ");
            }
            System.out.println("|");
        }
        System.out.println("-------------");
    }

    // WIN CHECK METHOD (Method 1 - Most common)
    static boolean checkWin(char[][] b, char p) {

        for (int i = 0; i < 3; i++) {
            if (b[i][0] == p && b[i][1] == p && b[i][2] == p) return true;
            if (b[0][i] == p && b[1][i] == p && b[2][i] == p) return true;
        }

        if (b[0][0] == p && b[1][1] == p && b[2][2] == p) return true;
        if (b[0][2] == p && b[1][1] == p && b[2][0] == p) return true;

        return false;
    }
}