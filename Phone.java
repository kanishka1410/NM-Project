import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
public class Phone extends JFrame
{
    public static String res="+91 ";
     public static JTextArea display=new JTextArea(5,20);
    public static JFrame f=new JFrame();

public static void main(String[] args)
{
    
   
   f.setTitle("DIAL");
    f.setVisible(true);
    f.setDefaultCloseOperation(EXIT_ON_CLOSE);
    JPanel p=new JPanel(new GridLayout(4,3));
    JPanel callpanel=new JPanel(new GridLayout(1,2));
    f.add(p);
    f.add(display,BorderLayout.NORTH);
    f.add(p,BorderLayout.CENTER);
    f.add(callpanel,BorderLayout.SOUTH);
    display.setEditable(false);
    display.setFont(new Font("Arial",Font.BOLD,25));
    String[] buttons={"1","2","3","4","5","6","7","8","9","0","*","#"};
    String[] btns={"CLR","CALL"};
      display.setText(res);
    ButtonHandler handler=new ButtonHandler();

    for(String s:buttons)
    {
        JButton b=new JButton(s);
        b.setFont(new Font("Arial",Font.BOLD,20));
         b.setBackground(Color.GRAY);       
    b.setForeground(Color.WHITE);  
        b.addActionListener(handler);
        p.add(b);
        

    }
    for(String s:btns)
    {
        JButton b=new JButton(s);
         if(s.equals("CALL")) {
        b.setBackground(Color.GREEN);   
        b.setForeground(Color.WHITE);
    } 
    if(s.equals("CLR"))
    {
        b.setBackground(Color.RED);
        b.setForeground(Color.WHITE);
        
    }
     b.setFont(new Font("Arial", Font.BOLD, 30));
        b.addActionListener(handler);
        callpanel.add(b);
}
}
private  static class ButtonHandler implements ActionListener
{
public void actionPerformed(ActionEvent e)
{
String cmd=e.getActionCommand();

if(cmd.matches("^[0-9]$"))
{
    res+=cmd;
    display.setText(res);
   
}
if(cmd.matches("CALL"))
{
    if(res.length()==14)
    {
    JOptionPane.showMessageDialog(f,"DIALLING:"+res);
    display.setText("+91 ");
    }
    else{
        JOptionPane.showMessageDialog(f,"NUMBER SHOULD BE 10 DIGITS");
        display.setText("+91 ");
    }
    
}
if(cmd.matches("CLR"))
{
    res="+91 ";
    display.setText(res);
}
}
}




}