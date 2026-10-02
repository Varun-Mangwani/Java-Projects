import javax.swing.*;

public class Swing{
    public static void main(String[] args)
    {
        int val;
        val = Integer.parseInt(JOptionPane.showInputDialog("Enter The Integer: "));
        if(val % 2 == 0)
        {
            JOptionPane.showMessageDialog(null,"Input Is Even");

        }else{
            JOptionPane.showMessageDialog(null,"Input Is Odd");
        }
        
    }
};