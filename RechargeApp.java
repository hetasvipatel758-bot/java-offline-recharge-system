import java.awt.*;
import javax.swing.*;

public class RechargeApp {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> new HomePage());
    }
}

// ---------------- HOME PAGE ----------------

class HomePage extends JFrame {

    HomePage() {

        setTitle("Mobile Recharge");
        setSize(450, 800);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        // Background image
        ImageIcon bgIcon = new ImageIcon("background1.png");
        JLabel background = new JLabel(bgIcon);
        background.setBounds(0, 0, 450, 800);

        // Recharge button
        JButton rechargeBtn = new JButton("RECHARGE");
        rechargeBtn.setBounds(150, 500, 200, 50);
        rechargeBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));


         rechargeBtn.addActionListener(e -> {
            new PhonePage();   // open phone page
            dispose();        // close home page
        });

        background.add(rechargeBtn);
        add(background);

        setVisible(true);
    }
}

// ---------------- PHONE NUMBER PAGE ----------------

class PhonePage extends JFrame {

    PhonePage() {

        setTitle("Enter Phone Number");
        setSize(450, 800);
        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JLabel label = new JLabel("Enter Phone Number:");
        label.setBounds(150, 250, 200, 30);

        JTextField phoneField = new JTextField();
        phoneField.setBounds(100, 300, 300, 45);

        //next button
        JButton nextBtn = new JButton("NEXT");
        nextBtn.setBounds(125, 380, 200, 50);
        nextBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));


        //background image
        ImageIcon bgIcon = new ImageIcon("background2.png");
        JLabel background = new JLabel(bgIcon);
        background.setBounds(0, 0, 450, 800);

        nextBtn.addActionListener(e -> {

            String phone = phoneField.getText();

            if (phone.matches("\\d{10}")) {
                new OperatorPage(phone);
                dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Invalid Number");
            }
        });

        add(label);
        add(phoneField);
        add(nextBtn);
        add(background);
        setVisible(true);
    }
}
class OperatorPage extends JFrame {

    OperatorPage(String phone) {

        setTitle("Operator");
        setSize(450,800);
        setLayout(null);

        ImageIcon bgIcon = new ImageIcon("background5.png");
        JLabel background = new JLabel(bgIcon);
        background.setBounds(0, 0, 450, 800);

        JLabel num = new JLabel("Number: "+phone);
        num.setBounds(150,150,300,30);

        String[] ops = {"Jio","Airtel","VI","BSNL"};
        JComboBox<String> operator = new JComboBox<>(ops);
        operator.setBounds(100,220,300,40);

        JComboBox<String> offers = new JComboBox<>();
        offers.setBounds(100,290,300,40);

        operator.addActionListener(e -> {
            offers.removeAllItems();
            switch(operator.getSelectedItem().toString()) {
                case "Jio":
                    offers.addItem("₹199 - 1.5GB");
                    offers.addItem("₹399 - Unlimited");
                    offers.addItem("₹3599 - Unlimited");
                    break;
                case "Airtel":
                    offers.addItem("₹299 - 2GB");
                    offers.addItem("₹599 - 84 Days");
                    offers.addItem("₹999 - 180 Days");
                    break;
                case "VI":
                    offers.addItem("₹249 - 1GB");
                    offers.addItem("₹459 - Unlimited");
                    offers.addItem("₹899 - 90 Days");
                    break;
                case "BSNL":
                    offers.addItem("₹187 - 28 Days");
                    offers.addItem("₹397 - 90 Days");
                    offers.addItem("₹597 - 180 Days");
            }
        });

        JButton pay = new JButton("PROCEED");
        pay.setBounds(150,360,200,50);
        pay.setCursor(new Cursor(Cursor.HAND_CURSOR));

        pay.addActionListener(e -> {
            new PaymentPage();
            dispose();
        });

        add(num);
        add(operator);
        add(offers);
        add(pay);
        add(background);
        setVisible(true);
    }
}

// ---------------- PAYMENT PAGE ----------------
class PaymentPage extends JFrame {

    PaymentPage() {

        setTitle("Payment");
        setSize(450,800);
        setLayout(null);

        ImageIcon bgIcon = new ImageIcon("background3.png");
        JLabel background = new JLabel(bgIcon);
        background.setBounds(0, 0, 450, 800);

        JButton pay = new JButton("PAY NOW");
        pay.setBounds(75,380,300,40);
        pay.setCursor(new Cursor(Cursor.HAND_CURSOR));

        pay.addActionListener(e -> {
            new SuccessPage();
            dispose();
        });

        add(pay);
        add(background);
        setVisible(true);
    }
}
class SuccessPage extends JFrame {

    SuccessPage() {

        setTitle("Success");
        setSize(450,800);              // NEW SIZE
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JLabel bg = new JLabel(new ImageIcon("background4.png"));
        bg.setBounds(0,0,450,800);     // NEW SIZE
        bg.setLayout(null);

        ConfettiPanel confetti = new ConfettiPanel();
        confetti.setBounds(0,0,450,800);
        confetti.setOpaque(false);

        JLabel text = new JLabel("Recharge Successful!!!");
        text.setFont(new Font("Arial",Font.BOLD,24));
        text.setBounds(75,380,300,40);  

        bg.add(text);
        bg.add(confetti);
        add(bg);

        setVisible(true);
    }
}
class ConfettiPanel extends JPanel {

    int[] x = new int[35];
    int[] y = new int[35];
    Color[] c = new Color[35];

    ConfettiPanel() {

        for(int i=0;i<35;i++) {
            x[i] = (int)(Math.random()*450);   
            y[i] = (int)(Math.random()*800);   
            c[i] = new Color(
                    (int)(Math.random()*255),
                    (int)(Math.random()*255),
                    (int)(Math.random()*255));
        }

        Timer t = new Timer(40, e -> {
            for(int i=0;i<35;i++) {
                y[i] += 2;                     // slower fall
                if(y[i] > 800) y[i] = 0;
            }
            repaint();
        });

        t.start();
    }

    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        for(int i=0;i<35;i++) {
            g.setColor(c[i]);
            g.fillOval(x[i], y[i], 10, 10);
        }
    }
}
