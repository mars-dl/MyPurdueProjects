import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import GUIClasses.*;

void main() {
    SwingUtilities.invokeLater(() -> startGUI());
}

private void startGUI() {
    JButton basicCalculator = new JButton("Basic Calculator");
    JButton pascalsPyramid = new JButton("Pascal's Pyramid");
    JButton connectFour = new JButton("Connect Four");
    JButton paint = new JButton("Paint");

    //Basic Calculator
    JFrame calcFrame = new JFrame("Basic Calculator");
    calcFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
    JPanel calcPanel = createCalcPanel();
    calcFrame.add(calcPanel);
    calcFrame.pack();

    JFrame pascalsFrame = new JFrame("Pascal's Pyramid");
    pascalsFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
    JPanel pascalsPanel = createPascalsPanel();
    pascalsFrame.add(pascalsPanel);
    pascalsFrame.setSize(600, 200);



    JFrame connectFrame = new JFrame("Connect Four");

    ActionListener handler = new ActionListener() {
        @Override
        public void actionPerformed(ActionEvent e) {
            if (e.getActionCommand().equals("Basic Calculator")) {
                calcFrame.setVisible(true);
            } else if (e.getActionCommand().equals("Pascal's Pyramid")) {
                pascalsFrame.setVisible(true);
            } else if (e.getActionCommand().equals("Connect Four")) {

            } else if (e.getActionCommand().equals("paint")) {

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
    home.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    home.add(homePanel);
    home.setSize(600, 200);
    home.setVisible(true);

}

//moves the code to create the panel to add to calcFrame to a method for readability
private JPanel createCalcPanel() {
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

//moves the code to create the panel to add to pascalsFrame to a method for readability
private JPanel createPascalsPanel() {
    JPanel toReturn = new JPanel();
    toReturn.setLayout(new BorderLayout());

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
