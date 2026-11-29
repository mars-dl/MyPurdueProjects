import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import GUIClasses.*;

public class StartGUI {

    public static void main() {
        SwingUtilities.invokeLater(() -> startGUI());
    }

    private static void startGUI() {
        //creates a panel of buttons that the user can press to view the program in a new window
        JButton basicCalculator = new JButton("Basic Calculator");
        JButton pascalsPyramid = new JButton("Pascal's Pyramid");
        JButton connectFour = new JButton("Connect Four");
        JButton paint = new JButton("Paint");

        //Basic Calculator
        JFrame calcFrame = new JFrame("Basic Calculator");
        calcFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        calcFrame.add(createCalcPanel());
        calcFrame.pack();

        //Pascal's pyramid
        JFrame pascalsFrame = new JFrame("Pascal's Pyramid");
        pascalsFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        pascalsFrame.add(createPascalsPanel());
        pascalsFrame.setSize(600, 200);

        ActionListener handler = new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (e.getActionCommand().equals("Basic Calculator")) {
                    calcFrame.setVisible(true);
                } else if (e.getActionCommand().equals("Pascal's Pyramid")) {
                    pascalsFrame.setVisible(true);
                } else if (e.getActionCommand().equals("Connect Four")) {
                    //Connect four
                    //this is here so that a new session can be started every time the user closes and clicks on the program again
                    JFrame connectFrame = new JFrame("Connect Four");
                    connectFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
                    connectFrame.add(createConnectPanel());
                    connectFrame.pack();
                    connectFrame.setVisible(true);
                } else if (e.getActionCommand().equals("Paint")) {
                    Paint.main(null);
                }
            }
        };
        basicCalculator.addActionListener(handler);
        pascalsPyramid.addActionListener(handler);
        connectFour.addActionListener(handler);
        paint.addActionListener(handler);

        JPanel homePanel = new JPanel();
        homePanel.setLayout(new GridLayout(1, 0));
        homePanel.add(basicCalculator);
        homePanel.add(pascalsPyramid);
        homePanel.add(connectFour);
        homePanel.add(paint);

        JFrame home = new JFrame("Home");
        home.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        home.add(homePanel);
        home.setSize(600, 200);
        home.setVisible(true);

    }

    //moves the code to create the panel to add to calcFrame to a method for readability
    private static JPanel createCalcPanel() {
        JPanel toReturn = new JPanel();
        toReturn.setLayout(new GridLayout(2, 0));

        JTextField calcEquation = new JTextField("Equation Here");
        JLabel calcStatusLabel = new JLabel("Waiting");
        JButton calcButton = new JButton("Calculate");

        calcButton.addActionListener(e -> {
            BasicCalculatorGUI bcGUI = new BasicCalculatorGUI();
            String result = "";
            try {
                result = bcGUI.calculate(calcEquation.getText());
            } catch (Exception ex) {
                result = "Error";
            }
            calcStatusLabel.setText(result);
        });

        toReturn.add(calcEquation);
        toReturn.add(calcStatusLabel);
        toReturn.add(calcButton);
        return toReturn;
    }

    //same reason as above
    private static JPanel createPascalsPanel() {
        JPanel toReturn = new JPanel();
        toReturn.setLayout(new BorderLayout());

        //creates panel of fields that the user should enter in
        JPanel fields = new JPanel();
        fields.setLayout(new GridLayout(3, 2));
        JLabel numLayersLabel = new JLabel("Number of Layers:");
        JTextField numLayersField = new JTextField(1);
        JLabel showLayerLabel = new JLabel("Layer to Show:");
        JTextField showLayerField = new JTextField(1);
        JButton create = new JButton("Create");
        fields.add(numLayersLabel);
        fields.add(numLayersField);
        fields.add(showLayerLabel);
        fields.add(showLayerField);
        fields.add(create);

        //Since line breaks "\n" don't work, the result is shown as a single long strong
        JPanel resultsPanel = new JPanel();
        resultsPanel.setLayout(new BorderLayout());
        JLabel resultsLabel = new JLabel("Waiting");
        resultsPanel.add(resultsLabel, BorderLayout.CENTER);

        create.addActionListener(e -> {
            PascalsPyramidGUI ppGUI = new PascalsPyramidGUI();
            String result;
            try {
                result  = ppGUI.createPascalsPyramid(Integer.parseInt(numLayersField.getText()),
                        Integer.parseInt(showLayerField.getText()));
            } catch (Exception ex) {
                result = "Error";
            }
            resultsLabel.setText(result);
        });

        toReturn.add(fields, BorderLayout.WEST);
        toReturn.add(resultsPanel, BorderLayout.EAST);
        return toReturn;
    }

    private static JPanel createConnectPanel() {
        ConnectFourGUI cfGUI = new ConnectFourGUI();

        JPanel toReturn = new JPanel();
        toReturn.setLayout(new BorderLayout());

        //creates a panel of miscellaneous information, current player and column numbers
        JPanel gameStatus = new JPanel();
        gameStatus.setLayout(new GridLayout(2, 0));
        JLabel statusLabel = new JLabel("Player 1 (X)");
        JLabel playLabel = new JLabel("  1     2     3     4     5     6     7   ");
        gameStatus.add(statusLabel);
        gameStatus.add(playLabel);

        //creates a visual representation of the board
        JPanel board = new JPanel();
        board.setLayout(new GridLayout(6, 1));
        JLabel row0 = new JLabel(cfGUI.getRow(0));
        JLabel row1 = new JLabel(cfGUI.getRow(1));
        JLabel row2 = new JLabel(cfGUI.getRow(2));
        JLabel row3 = new JLabel(cfGUI.getRow(3));
        JLabel row4 = new JLabel(cfGUI.getRow(4));
        JLabel row5 = new JLabel(cfGUI.getRow(5));
        board.add(row0);
        board.add(row1);
        board.add(row2);
        board.add(row3);
        board.add(row4);
        board.add(row5);

        //creates a panel of buttons that are used for play
        JPanel buttons = new JPanel();
        buttons.setLayout(new GridLayout(1, 7));
        JButton col0 = new JButton("1");
        JButton col1 = new JButton("2");
        JButton col2 = new JButton("3");
        JButton col3 = new JButton("4");
        JButton col4 = new JButton("5");
        JButton col5 = new JButton("6");
        JButton col6 = new JButton("7");
        buttons.add(col0);
        buttons.add(col1);
        buttons.add(col2);
        buttons.add(col3);
        buttons.add(col4);
        buttons.add(col5);
        buttons.add(col6);

        ActionListener handler = new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int col = Integer.parseInt(e.getActionCommand()) - 1;

                //outcome of the play made, 0 if game should continue, 1 or 2 if that player won
                int outcome = cfGUI.play(col);

                //update statusLabel with the current player
                if (outcome == 0) {
                    //if there is no winner
                    if (Integer.parseInt(cfGUI.getPlayer()) == 1) {
                        statusLabel.setText("Player 1 (X)");
                    } else {
                        statusLabel.setText("Player 2 (O)");
                    }
                } else {
                    //if there is a winner
                    statusLabel.setText("Player " + outcome + " wins! Close to restart.");
                }

                //update the board to reflect the dropped peice
                String newRow = cfGUI.getRow(cfGUI.getY());
                if (cfGUI.getY() == 0) {
                    row0.setText(newRow);
                } else if (cfGUI.getY() == 1) {
                    row1.setText(newRow);
                } else if (cfGUI.getY() == 2) {
                    row2.setText(newRow);
                } else if (cfGUI.getY() == 3) {
                    row3.setText(newRow);
                } else if (cfGUI.getY() == 4) {
                    row4.setText(newRow);
                } else if (cfGUI.getY() == 5) {
                    row5.setText(newRow);
                }
            }
        };

        col0.addActionListener(handler);
        col1.addActionListener(handler);
        col2.addActionListener(handler);
        col3.addActionListener(handler);
        col4.addActionListener(handler);
        col5.addActionListener(handler);
        col6.addActionListener(handler);

        toReturn.add(gameStatus, "North");
        toReturn.add(board, "Center");
        toReturn.add(buttons, "South");
        return toReturn;
    }
}