import javax.swing.JOptionPane;

public class Testapp3{

    public static void main(String args[]){
        String num1 = JOptionPane.showInputDialog(null, "Enter First Number :");
        String num2 = JOptionPane.showInputDialog(null, "Enter Second Number :");

        int n1 = Integer.parseInt(num1);
        int n2 = Integer.parseInt(num2);

        int sum = n1+n2;

        JOptionPane.showMessageDialog(null,"Answer is :"+sum);
    }
}