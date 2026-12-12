import java.awt.*;
import javax.swing.*;

public class Components{

   

    public static void main(String[] args)
    {
        JFrame frame = new JFrame("Components By Varun");
        JPanel panel = new JPanel();
        JLabel label = new JLabel("Lable By Varun");
        JTextField tf = new JTextField("JTextField By Varun");
        JPasswordField pf = new JPasswordField("Password");
        JTextArea ta = new JTextArea("Area to Text ....Varun Man");
        JScrollPane scroll = new JScrollPane(ta);
        JSlider slide = new JSlider(0,100,30);

        JCheckBox cb = new JCheckBox("Varun");
        JButton btn = new JButton("Varun");
        JRadioButton rb = new JRadioButton("Male");
        JRadioButton rbf = new JRadioButton("Female");

        ButtonGroup bg = new ButtonGroup();
        bg.add(rb);
        bg.add(rbf);


//string[]

    String[] list = new String[] {"one" , "two" , "three"};
    JList<String> jl = new JList<String>(list);
//string[] combo box
    String[] combobox = new String[] {"combo box 1" , "combo box 2", "combo box 3"};
    JComboBox<String> cbx = new JComboBox<String>(combobox);
//matrix table
String[][] tableData = new String[][]{
    {"Varun","batch 2","bca"},
    {"krishna","batch 1","bca"},
    {"zee","batch 2","bca"}
};
String[] tableHeading = new String[] {"col1" , "col2" , "col3"};
JTable table = new JTable(tableData,tableHeading);

    frame.setLayout(new GridLayout(2,4,20,20));
        panel.add(rb);
        panel.add(rbf);
        frame.add(jl);
        frame.add(table);
        frame.add(cbx);
        frame.add(slide);
        frame.add(panel,BorderLayout.CENTER);
        frame.add(label);
        frame.add(tf);
        frame.add(pf);
        frame.add(cb);
        frame.add(btn);
        frame.add(scroll);


        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(800,400);
        frame.setVisible(true);
    }
}