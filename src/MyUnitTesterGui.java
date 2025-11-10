import javax.swing.*;
import java.awt.*;

public class MyUnitTesterGui extends JFrame
{
    private JTextField classNameField;
    private JTextArea outputArea;
    private JButton runButton;

    public MyUnitTesterGui(){
        initializeGui();
    }

    public void initializeGui(){
        setTitle("MyUnitTester");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(400,400);
        setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel(new BorderLayout(10,10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(10,10,10,10));

        JPanel topPanel = new JPanel(new  BorderLayout(10, 10));
        JLabel label = new JLabel("Test Class: ");
        classNameField = new JTextField();
        runButton = new JButton("Run Test");

        topPanel.add(label,BorderLayout.WEST);
        topPanel.add(classNameField,BorderLayout.CENTER);
        topPanel.add(runButton,BorderLayout.EAST);

        outputArea = new JTextArea();
        outputArea.setEditable(false);
        outputArea.setFont(new Font("Monospaced",Font.PLAIN,10));
        JScrollPane scrollPane = new JScrollPane(outputArea);

        mainPanel.add(topPanel,BorderLayout.NORTH);
        mainPanel.add(scrollPane,BorderLayout.CENTER);

        add(mainPanel);

        runButton.addActionListener(e -> runTest());
        classNameField.addActionListener(e -> runTest());
    }

    private void runTest(){
        String className = classNameField.getText();

        if(className.isEmpty()){
            JOptionPane.showMessageDialog(this,"Class name is empty", "Error",JOptionPane.ERROR_MESSAGE);
            return;
        }

        runButton.setEnabled(false);
        outputArea.setText("Running Tests...\n");
    }
}
