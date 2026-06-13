import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class TicTacToe extends JFrame implements ActionListener {

    JButton[] buttons = new JButton[9];

    char[] board = {
            ' ',' ',' ',
            ' ',' ',' ',
            ' ',' ',' '
    };

    boolean singlePlayer = true;

    public TicTacToe() {

        setTitle("Tic Tac Toe AI");
        setSize(500, 550);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JPanel topPanel = new JPanel();

        JButton singleBtn = new JButton("Single Player");
        JButton multiBtn = new JButton("Multi Player");

        singleBtn.addActionListener(e -> {
            singlePlayer = true;
            resetGame();
        });

        multiBtn.addActionListener(e -> {
            singlePlayer = false;
            resetGame();
        });

        topPanel.add(singleBtn);
        topPanel.add(multiBtn);

        add(topPanel, BorderLayout.NORTH);

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(3,3));

        for(int i=0;i<9;i++){

            buttons[i] = new JButton("");

            buttons[i].setFont(
                    new Font("Arial",
                    Font.BOLD,50));

            buttons[i].addActionListener(this);

            panel.add(buttons[i]);
        }

        add(panel, BorderLayout.CENTER);

        setVisible(true);
    }

    char currentPlayer = 'X';

    @Override
    public void actionPerformed(ActionEvent e) {

        JButton clicked =
                (JButton)e.getSource();

        for(int i=0;i<9;i++){

            if(buttons[i] == clicked &&
                    board[i] == ' ') {

                board[i] = currentPlayer;

                buttons[i].setText(
                        String.valueOf(currentPlayer));

                if(checkGameOver())
                    return;

                if(singlePlayer){

                    aiMove();

                }else{

                    currentPlayer =
                            currentPlayer=='X'
                                    ? 'O'
                                    : 'X';
                }
            }
        }
    }

    // AI Move
    private void aiMove(){

        int bestScore =
                Integer.MIN_VALUE;

        int bestMove = -1;

        for(int i=0;i<9;i++){

            if(board[i]==' '){

                board[i]='O';

                int score =
                        minimax(
                                board,
                                false,
                                Integer.MIN_VALUE,
                                Integer.MAX_VALUE
                        );

                board[i]=' ';

                if(score > bestScore){

                    bestScore = score;
                    bestMove = i;
                }
            }
        }

        if(bestMove != -1){

            board[bestMove]='O';

            buttons[bestMove]
                    .setText("O");
        }

        checkGameOver();
    }

    // Minimax + Alpha Beta
    private int minimax(
            char[] board,
            boolean isMax,
            int alpha,
            int beta){

        int score = evaluate();

        if(score != -100)
            return score;

        if(isMax){

            int best =
                    Integer.MIN_VALUE;

            for(int i=0;i<9;i++){

                if(board[i]==' '){

                    board[i]='O';

                    best = Math.max(
                            best,
                            minimax(
                                    board,
                                    false,
                                    alpha,
                                    beta
                            )
                    );

                    board[i]=' ';

                    alpha =
                            Math.max(alpha,best);

                    if(beta <= alpha)
                        break;
                }
            }

            return best;

        }else{

            int best =
                    Integer.MAX_VALUE;

            for(int i=0;i<9;i++){

                if(board[i]==' '){

                    board[i]='X';

                    best = Math.min(
                            best,
                            minimax(
                                    board,
                                    true,
                                    alpha,
                                    beta
                            )
                    );

                    board[i]=' ';

                    beta =
                            Math.min(beta,best);

                    if(beta <= alpha)
                        break;
                }
            }

            return best;
        }
    }

    private int evaluate(){

        char winner = getWinner();

        if(winner=='O')
            return 10;

        if(winner=='X')
            return -10;

        boolean full = true;

        for(char c: board){

            if(c==' '){
                full = false;
                break;
            }
        }

        if(full)
            return 0;

        return -100;
    }

    private char getWinner(){

        int[][] win = {

                {0,1,2},
                {3,4,5},
                {6,7,8},

                {0,3,6},
                {1,4,7},
                {2,5,8},

                {0,4,8},
                {2,4,6}
        };

        for(int[] w : win){

            if(board[w[0]]!=' ' &&
                    board[w[0]]
                            == board[w[1]]
                    &&
                    board[w[1]]
                            == board[w[2]]){

                return board[w[0]];
            }
        }

        return ' ';
    }

    private boolean checkGameOver(){

        char winner = getWinner();

        if(winner!=' '){

            JOptionPane.showMessageDialog(
                    this,
                    winner + " Wins!"
            );

            resetGame();

            return true;
        }

        boolean draw = true;

        for(char c : board){

            if(c==' '){

                draw = false;
                break;
            }
        }

        if(draw){

            JOptionPane.showMessageDialog(
                    this,
                    "Draw!"
            );

            resetGame();

            return true;
        }

        return false;
    }

    private void resetGame(){

        for(int i=0;i<9;i++){

            board[i]=' ';
            buttons[i].setText("");
        }

        currentPlayer='X';
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(
                TicTacToe::new
        );
    }
}