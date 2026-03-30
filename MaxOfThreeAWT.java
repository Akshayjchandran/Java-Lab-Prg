import java.awt.*;
import java.awt.event.*;

public class MaxOfThreeAWT extends Frame implements ActionListener {

    Label l1, l2, l3, l4;
    TextField t1, t2, t3, result;
    Button b;

    MaxOfThreeAWT() {
        
        setLayout(new FlowLayout());

       
        l1 = new Label("Enter First Number:");
        l2 = new Label("Enter Second Number:");
        l3 = new Label("Enter Third Number:");
        l4 = new Label("Maximum is:");

        t1 = new TextField(10);
        t2 = new TextField(10);
        t3 = new TextField(10);
        result = new TextField(10);
        result.setEditable(false);

        b = new Button("Find Maximum");

        
        add(l1); add(t1);
        add(l2); add(t2);
        add(l3); add(t3);
        add(b);
        add(l4); add(result);

        
        b.addActionListener(this);

        
        setSize(300, 250);
        setTitle("Maximum of 3 Numbers");
        setVisible(true);

         
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent we) {
                dispose();
            }
        });
    }

    
    public void actionPerformed(ActionEvent e) {
        try {
            int a = Integer.parseInt(t1.getText());
            int b = Integer.parseInt(t2.getText());
            int c = Integer.parseInt(t3.getText());

            int max;

            if (a > b && a > c)
                max = a;
            else if (b > c)
                max = b;
            else
                max = c;

            result.setText(String.valueOf(max));

        } catch (Exception ex) {
            result.setText("Invalid Input");
        }
    }

   
    public static void main(String[] args) {
        new MaxOfThreeAWT();
    }
}
