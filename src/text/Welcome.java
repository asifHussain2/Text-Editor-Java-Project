
package text;


import java.awt.Color;
    import java.awt.FlowLayout;
    import java.awt.Font;
    import java.awt.event.ActionEvent;
    import java.awt.event.ActionListener;
    import javax.swing.ImageIcon;
    import javax.swing.JButton;
    import javax.swing.JFrame;
    import javax.swing.JLabel;




public class Welcome extends JFrame implements ActionListener{
    TextEditor text;
    JButton start;
    JLabel label;
    JLabel background;
    Welcome(){
          //JFrame
        this.setTitle("TextEditor");
        this.setSize(800,700);
        this.setLayout(new FlowLayout());
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLocationRelativeTo(null);//TextEditor at centre
        this.getContentPane().setBackground(Color.white);
        
        ImageIcon img = new ImageIcon(getClass().getResource("text.png"));
       background = new JLabel("",img,JLabel.CENTER);
       this.add(background);
       
        
        
        //setting Icon
        ImageIcon icon = new ImageIcon(getClass().getResource("note.png"));
        this.setIconImage(icon.getImage());

      
        //Welcome Label
        label = new JLabel("Welcome To Text Editor");
        label.setFont(new Font("Times New Roman",Font.BOLD,50));
        label.setForeground(Color.black);
        label.setBounds(200,140,600 ,400);
        background.add(label);

        
        //Button
        start = new JButton("Start");
        start.setBackground(Color.CYAN);
        start.setFont(new Font("Times New Roman", Font.BOLD, 25));
        start.setBounds(400 , 400, 150, 70);
        start.addActionListener(this);
       background.add(start);
        this.setVisible(true);
    
}

    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource()==start){
            text=new TextEditor();
            this.setVisible(false);
        }
    }
}
