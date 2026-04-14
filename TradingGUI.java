import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class TradingGUI extends JFrame {
    User u;
    Market m;

    JTextArea mktInfo;
    JTextArea myInfo;
    JTextArea logBox;

    JTextField numField;
    JTextField amtField;

    public TradingGUI() {
        m = new Market();
        
        // start stuff
        String n = JOptionPane.showInputDialog("Type your name:");
        if (n == null || n.equals("")) {
            n = "NoName";
        }
        
        String c = JOptionPane.showInputDialog("Starting money:");
        double startMoney = 1000;
        try {
            startMoney = Double.parseDouble(c);
        } catch (Exception e) {
            // just ignore if they type letters
        }
        
        u = new User(n, startMoney);

        // GUI setup
        super.setTitle("Trade Simulator - " + u.getName());
        setSize(850, 550);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        mktInfo = new JTextArea();
        mktInfo.setEditable(false);
        
        myInfo = new JTextArea();
        myInfo.setEditable(false);
        
        logBox = new JTextArea();
        logBox.setEditable(false);

        JPanel pLeft = new JPanel(new BorderLayout());
        pLeft.add(new JScrollPane(mktInfo), BorderLayout.CENTER);
        
        JPanel pControls = new JPanel();
        pControls.setLayout(new GridLayout(3, 2));
        
        pControls.add(new JLabel("Stock Num:"));
        numField = new JTextField();
        pControls.add(numField);
        
        pControls.add(new JLabel("How many:"));
        amtField = new JTextField();
        pControls.add(amtField);
        
        JButton btnBuy = new JButton("Buy Stock");
        JButton btnSell = new JButton("Sell Stock");
        pControls.add(btnBuy);
        pControls.add(btnSell);
        
        pLeft.add(pControls, BorderLayout.SOUTH);

        JPanel pRight = new JPanel(new GridLayout(2, 1));
        pRight.add(new JScrollPane(myInfo));
        pRight.add(new JScrollPane(logBox));

        add(pLeft, BorderLayout.WEST);
        add(pRight, BorderLayout.CENTER);

        JPanel pBot = new JPanel();
        JButton nxtBtn = new JButton("Next Day");
        pBot.add(nxtBtn);
        add(pBot, BorderLayout.SOUTH);

        // actions
        btnBuy.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                doTrade(true);
            }
        });

        btnSell.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                doTrade(false);
            }
        });

        nxtBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String s = m.simulateTime();
                updateScreen(s);
            }
        });

        updateScreen("Welcome " + u.getName() + " to the market.");
    }

    public void doTrade(boolean buying) {
        try {
            int idx = Integer.parseInt(numField.getText()) - 1;
            int q = Integer.parseInt(amtField.getText());
            
            Stock s = m.getStockByIndex(idx);
            
            if (s != null) {
                String str = "";
                if (buying == true) {
                    str = u.buyStock(s, q);
                } else {
                    str = u.sellStock(s, q);
                }
                updateScreen(str);
            } else {
                updateScreen("Wrong stock number.");
            }
        } catch (Exception e) {
            updateScreen("Error: Please enter numbers only!");
        }
        
        // clean boxes
        numField.setText("");
        amtField.setText("");
    }

    public void updateScreen(String msg) {
        // draw market
        mktInfo.setText(m.getMarketString());
        
        // draw my info
        double myCash = u.getCash();
        double myTotal = myCash + u.getPort().getTotalValue();
        
        // rounding hack so it doesnt have long decimals
        myCash = Math.round(myCash * 100.0) / 100.0;
        myTotal = Math.round(myTotal * 100.0) / 100.0;

        String pText = "++ Account Data ++\n" +
                       "Cash: $" + myCash + "\n" +
                       u.getPort().getPortfolioString() +
                       "Net Worth: $" + myTotal + "\n";
        myInfo.setText(pText);
        
        // draw logs
        logBox.setText("--- System Alerts ---\n" + msg + "\n\n" + u.getHistoryString());
    }

    public static void main(String[] args) {
        // running it
        TradingGUI g = new TradingGUI();
        g.setVisible(true);
    }
}
