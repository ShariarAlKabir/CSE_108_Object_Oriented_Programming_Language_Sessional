import javax.swing.JOptionPane;

public class Construcor {
    int x,y,z;
    Construcor(int a, int b, int c) {
        x = a;
        y = b;
        z = c;

    }
    public static void modyfi(double[] array){
        for(int i=0;i<array.length;i++){
            array[i]=array[i]*2;
        }
    }
    public static void main(String[] args) {
        String s1=JOptionPane.showInputDialog("Input 1st number");
        String s2=JOptionPane.showInputDialog("Input 2nd number");
        int num1=Integer.parseInt(s1);
        int num2=Integer.parseInt(s2);
        int sum=num1+num2;
        JOptionPane.showMessageDialog(null,"The sum is "+sum);
    }
}
