
package text;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.print.PrinterException;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.Writer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.ImageIcon;
import javax.swing.JColorChooser;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.KeyStroke;
import javax.swing.filechooser.FileNameExtensionFilter;


public class TextEditor extends JFrame implements ActionListener{
    //File for file names
   File names = new File("names.txt");
   ArrayList<String> filenames = new ArrayList();
   
   //other classes object
    Welcome welcome;
    HighLighting highlighter=new HighLighting(this);
    
    //TextArea , ScrollBar, MenuBar
    JTextArea text;
    JScrollPane scroll;
    JMenuBar menuBar;
    
    //MenuBar Menues
    JMenu menuFile,menuFormat; 
    
    //File Items
    JMenuItem iNew,iOpen,iSave,iSaveAs,iPrint,iDelete,iExit;
    
    //Format Menu
    JMenu menuFont, menuSize;
    
    //Font Menu and Size menu Items
    JMenuItem wordWrap,iFontArial, iFontCSMS, iFontTNR,iSize8,iSize12,iSize16,iSize20,iSize24,iSize28,iSize32,iSize36,iSize40,iColor,iCursor;
     boolean wordWrapOn=false;
     
    //Edit Menu
    JMenu menuEdit;
    
    //Edit Menu Items
    JMenuItem iFind,iInsert,iCut,iCopy,iPaste,iSelectAll;
    
    //Background Color Menu
    JMenu menuBackgroundColor;
    
    //Backgorund Menu color
    JMenuItem iWhite,iBlack,iBlue;
 
    String fileAdress; 
    
    int c =0;
    JLabel count;
 
    JMenuItem back;
    JMenu menuView;
    JMenuItem fileShow,alphabeticSort,descendingSort,ascendingSort;
    
    
    public TextEditor(){
        
        
        //JFrame
        this.setTitle("TextEditor");
        this.setSize(800,700);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLocationRelativeTo(null);//TextEditor at centre

        //setting Icon
        ImageIcon icon = new ImageIcon(getClass().getResource("note.png"));
        this.setIconImage(icon.getImage());
        
        //TextArea and ScrollBar
        text = new JTextArea();
        text.setFont(new Font("Arial",Font.PLAIN,20));
        text.setMargin(new Insets(10,10,10,10));
        scroll = new JScrollPane(text,JScrollPane.VERTICAL_SCROLLBAR_ALWAYS,JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
        scroll.setBorder(BorderFactory.createEmptyBorder());
        
        //For updating count files
         String fileName="names.txt";
            String line;
            filenames.clear();
            try{
                BufferedReader br = new BufferedReader(new FileReader(fileName));
                if(!br.ready()){
                    //Do nothing
                }
                else{
                while((line=br.readLine())!=null){
                    filenames.add(line);
                }
                br.close();  
                 c = filenames.size();
                 
                }
            }
            catch(IOException ex){
                System.out.println(ex);
            }
        
        //MenuBar
        menuBar = new JMenuBar();
        this.setJMenuBar(menuBar);
        menuBar.setBackground(Color.lightGray);
        menuBar.setPreferredSize(new Dimension(70,70));
   
        //File Menu
        menuFile= new JMenu("File  ");
        menuBar.add(menuFile);  
        
        //File Menu Items
        iNew = new JMenuItem("New");
        menuFile.add(iNew);
        iNew.addActionListener(this);
        iNew.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_N,KeyEvent.CTRL_DOWN_MASK));
        
        iOpen = new JMenuItem("Open");
        menuFile.add(iOpen);
        iOpen.addActionListener(this);
        iOpen.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_O,KeyEvent.CTRL_DOWN_MASK));
               
        iSave = new JMenuItem("Save");
        menuFile.add(iSave);
        iSave.addActionListener(this);
        iSave.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_S,KeyEvent.CTRL_DOWN_MASK));
        
        iSaveAs = new JMenuItem("SaveAs");
        menuFile.add(iSaveAs);
        iSaveAs.addActionListener(this);    
        
        iPrint = new JMenuItem("Print");
        menuFile.add(iPrint);
        iPrint.addActionListener(this);
        iPrint.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_P,KeyEvent.CTRL_DOWN_MASK));
        
        iDelete = new JMenuItem("Delete");
        menuFile.add(iDelete);
        iDelete.addActionListener(this);
        iDelete.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_D,KeyEvent.CTRL_DOWN_MASK));
        
        iExit = new JMenuItem("Exit");
        iExit.addActionListener(this);
        menuFile.add(iExit);
        iExit.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_E,KeyEvent.CTRL_DOWN_MASK));
        
        
        //Format Menu
        menuFormat = new JMenu("Format   ");
        menuBar.add(menuFormat); 
        
        wordWrap = new JMenuItem("Word Wrap: ON");
        wordWrap.addActionListener(this);
        menuFormat.add(wordWrap);
        wordWrap.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_W,KeyEvent.CTRL_DOWN_MASK));

        //Font Menu
        menuFont = new JMenu("Font");
        menuFormat.add(menuFont);
        
        //Font Menu Items
        iFontArial = new JMenuItem("Arial");
        iFontArial.addActionListener(this);
        menuFont.add(iFontArial);
        
        iFontCSMS = new JMenuItem("Comic Sans MS");
        iFontCSMS.addActionListener(this);
        menuFont.add(iFontCSMS);
        
        iFontTNR = new JMenuItem("Times New Roman");
        iFontTNR.addActionListener(this);
        menuFont.add(iFontTNR);
        
        //Font Size Menu
        menuSize = new JMenu("Font Size");
        menuFormat.add(menuSize);
        
        //Font Size Menu Items
        iSize8 = new JMenuItem("8");
        iSize8.addActionListener(this);
        menuSize.add(iSize8);
        
        iSize12 = new JMenuItem("12");
        iSize12.addActionListener(this);
        menuSize.add(iSize12);
        
        iSize16 = new JMenuItem("16");
        iSize16.addActionListener(this);
        menuSize.add(iSize16);
        
        iSize20 = new JMenuItem("20");
        iSize20.addActionListener(this);
        menuSize.add(iSize20);
        
        iSize24 = new JMenuItem("24");
        iSize24.addActionListener(this);
        menuSize.add(iSize24);
        
        iSize28 = new JMenuItem("28");
        iSize28.addActionListener(this);
        menuSize.add(iSize28);
        
        iSize32 = new JMenuItem("32");
        iSize32.addActionListener(this);
        menuSize.add(iSize32);
        
        iSize36 = new JMenuItem("36");
        iSize36.addActionListener(this);
        menuSize.add(iSize36);
        
        iSize40 = new JMenuItem("40");
        iSize40.addActionListener(this);
        menuSize.add(iSize40);
        
        //Color Menu
        iColor = new JMenuItem("Color");
        menuFormat.add(iColor);
        iColor.addActionListener(this);
        
        //Edit Menu
        menuEdit = new JMenu("Edit  ");
        menuBar.add(menuEdit);
        
        //Edit Menu Items
        
        iFind = new JMenuItem("Find");    
        iFind.addActionListener(this);
        menuEdit.add(iFind);
        iFind.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_F,KeyEvent.CTRL_DOWN_MASK));
        
        iInsert= new JMenuItem("Insert");
        iInsert.addActionListener(this);
        menuEdit.add(iInsert);
        iInsert.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_I,KeyEvent.CTRL_DOWN_MASK));
        
        iCopy = new JMenuItem("Copy");    
        iCopy.addActionListener(this);
        menuEdit.add(iCopy);
        iCopy.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_C,KeyEvent.CTRL_DOWN_MASK));
        
        iPaste = new JMenuItem("Paste");    
        iPaste.addActionListener(this);
        menuEdit.add(iPaste);
        iPaste.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_V,KeyEvent.CTRL_DOWN_MASK));
        
        iCut = new JMenuItem("Cut");    
        iCut.addActionListener(this);
        menuEdit.add(iCut);
        iCut.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_X,KeyEvent.CTRL_DOWN_MASK));
        
        iSelectAll = new JMenuItem("Select All");    
        iSelectAll.addActionListener(this);
        menuEdit.add(iSelectAll);
        iSelectAll.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_A,KeyEvent.CTRL_DOWN_MASK));
        
        iCursor = new JMenuItem("Cursor: OFF");
        iCursor.addActionListener(this);
        menuEdit.add(iCursor);
        iCursor.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_Q,KeyEvent.CTRL_DOWN_MASK));
        
        //Background Menu
        menuBackgroundColor = new JMenu("Background Color   ");
        menuBar.add(menuBackgroundColor);
        menuBackgroundColor.addActionListener(this);
        
        //Background Menu Items
        iWhite = new JMenuItem("White");
        menuBackgroundColor.add(iWhite);
        iWhite.addActionListener(this);
        
        iBlack = new JMenuItem("Black");
        menuBackgroundColor.add(iBlack);
        iBlack.addActionListener(this);
        
        iBlue = new JMenuItem("Blue");
        menuBackgroundColor.add(iBlue);
        iBlue.addActionListener(this);

        //Counting Files
        count=new JLabel("Files Saved: "+c+"    ");
        menuBar.add(count);
        
        //file show
        fileShow = new JMenuItem("Show Files");
        fileShow.addActionListener(this);
        
        //Alphabetic sort
        alphabeticSort = new JMenuItem("Sort By Alphabet");
        alphabeticSort.addActionListener(this);
        
        //descending sort
        descendingSort = new JMenuItem("Sort by Size(Descending Order)");
        descendingSort.addActionListener(this);
        
        //Ascending sort
        ascendingSort = new JMenuItem("Sort by Size(Ascending Order)");
        ascendingSort.addActionListener(this);
        
        //View File Menu
        menuView = new JMenu("View Files");
        menuBar.add(menuView);
        menuView.add(fileShow);
        menuView.add(alphabeticSort);
        menuView.add(ascendingSort);
        menuView.add(descendingSort);
        menuBar.add(Box.createHorizontalGlue());
        //Back to Welcome to Page
        back = new JMenuItem("Back");
        back.setBackground(Color.LIGHT_GRAY);
        back.setMaximumSize(new Dimension(60,100));
        back.setPreferredSize(new Dimension(60,100));
        back.setMnemonic(KeyEvent.VK_S);

        back.addActionListener(this);      
        menuBar.add(back);
        
        fontMenu("Times New Roman",14,14);
        this.add(scroll);
        this.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        //Open File Option
        if(e.getSource()==iOpen){
          JFileChooser chooser = new JFileChooser();
          FileNameExtensionFilter textFilter=new FileNameExtensionFilter("Only Text Files(.txt)","txt");
         chooser.setAcceptAllFileFilterUsed(false);
         chooser.addChoosableFileFilter(textFilter);
        int chooserValue = chooser.showOpenDialog(this);
        if(chooserValue==JFileChooser.APPROVE_OPTION){
             fileAdress=chooser.getSelectedFile().toString();
             this.setTitle("TextEditor:    "+chooser.getSelectedFile().getName());
             BufferedReader br=null;
            try {
                br = new BufferedReader(new FileReader(chooser.getSelectedFile()));
                text.setText("");// For clearing previous text
               String buffer = br.readLine();
               while(buffer!=null){
                   text.append(buffer+"\n");
                buffer=br.readLine();
            }
            br.close();
            } catch (IOException ex) {
                JOptionPane.showMessageDialog(this,"File Not Found");
            }       
        }
    }
        
        //Save Option
        if(e.getSource()==iSave){
         save();    
        }
       
        //SaveAs Option
        if(e.getSource()==iSaveAs){
           saveAs();//calling function     
        }
        
        //Delete File Option
        if(e.getSource()==iDelete){
            if(fileAdress!=null){
            File files =new File(fileAdress);  
            if(files.delete()){
            text.setText("");
            this.setTitle("TextEditor:    New File");
            if(filenames.contains(files.getName())){// Removing from arraylist
            filenames.remove(files.getName()); 
            if(c>0){
            c--;
            count.setText("Files Saved: "+c+"  ");
            }
           rewriteDataFile();
            }
            
            fileAdress = null;
            JOptionPane.showMessageDialog(this,"File Deleted.");
            
            }
            else{
                JOptionPane.showMessageDialog(this, "File Not Delete.");
            }
            }           
        }
        
        //Print Option
        if(e.getSource()==iPrint){
            try {
                text.print();
            } catch (PrinterException ex) {
                Logger.getLogger(TextEditor.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
        
        
        //For Exit Option
        if(e.getSource()==iExit){
           System.exit(0);
        }
        
        /*Format Menu Methods         
        For WordWrap*/
        if(e.getSource()==wordWrap){
          if(wordWrapOn==false){
           wordWrapOn=true;
           text.setLineWrap(true);
           text.setWrapStyleWord(true);
           wordWrap.setText("Word Wrap: OFF");
           }
           else{
               text.setWrapStyleWord(false);
               text.setLineWrap(false);
               wordWrapOn=false;
               wordWrap.setText("Word Wrap: ON");
           }
       }
        
        //Font Change
        if(e.getSource()==iFontArial){
           Font font = text.getFont();
           text.setFont(new Font("Arial",Font.PLAIN,font.getSize()));    
        }
          else if(e.getSource()==iFontCSMS){
              Font font = text.getFont();
                   text.setFont(new Font("Comic Sans MS",Font.PLAIN,font.getSize()));
                   }  
          else if(e.getSource()==iFontTNR){
            Font font = text.getFont();
                   text.setFont(new Font("Times New Roman",Font.PLAIN,font.getSize()));
                   } 
        
               //Font Size
       if(e.getSource()==iSize8){
           text.setFont(new Font(text.getFont().getFamily(),Font.PLAIN,8));
       }
       else if(e.getSource()==iSize12){
           text.setFont(new Font(text.getFont().getFamily(),Font.PLAIN,12));
       }
       else if(e.getSource()==iSize16){
           text.setFont(new Font(text.getFont().getFamily(),Font.PLAIN,16));
       }
       else if(e.getSource()==iSize20){
           text.setFont(new Font(text.getFont().getFamily(),Font.PLAIN,20));
       }
       else if(e.getSource()==iSize24){
           text.setFont(new Font(text.getFont().getFamily(),Font.PLAIN,24));
       }
       else if(e.getSource()==iSize28){
           text.setFont(new Font(text.getFont().getFamily(),Font.PLAIN,28));
       }
        else if(e.getSource()==iSize32){
           text.setFont(new Font(text.getFont().getFamily(),Font.PLAIN,32));
       }
        else if(e.getSource()==iSize36){
           text.setFont(new Font(text.getFont().getFamily(),Font.PLAIN,36));
       }
        else if(e.getSource()==iSize40){
           text.setFont(new Font(text.getFont().getFamily(),Font.PLAIN,40));
       }
       
        //Color option
       if(e.getSource()==iColor){
           Color color = JColorChooser.showDialog(this, "Choose a Color", Color.yellow);
           text.setForeground(color);
       }

       /*Edit Menu Methods
        Find option*/
      if(e.getSource()==iFind){
           String myWord= JOptionPane.showInputDialog("Enter a word to Search:");
           if(myWord.isBlank()){
              highlighter.removeHighLight(text);//remove previous highlight
           }
           else{
         highlighter.highlight(text,myWord);
           }
       }
      
        //Insert
          if(e.getSource()==iInsert){
          JFileChooser chooser = new JFileChooser();
           FileNameExtensionFilter textFilter=new FileNameExtensionFilter("Only Text Files(.txt)","txt");
         chooser.setAcceptAllFileFilterUsed(false);
         chooser.addChoosableFileFilter(textFilter);
        int chooserValue = chooser.showOpenDialog(this);
        if(chooserValue==JFileChooser.APPROVE_OPTION){
             BufferedReader br=null;
            try {
                br = new BufferedReader(new FileReader(chooser.getSelectedFile()));
               String buffer = br.readLine();
               while(buffer!=null){
                   text.append(buffer+" ");
                buffer=br.readLine();
            }
            br.close();
         
            } catch (IOException ex) {
                JOptionPane.showMessageDialog(this,"File Not Found");
            }
            
        }
    }
          
          
          //Copy Option
          if(e.getSource()==iCopy){
              text.copy();
          }
          
          //Paste Option
          if(e.getSource()==iPaste){
              text.paste();
          }
          
          //Cut Option
          if(e.getSource()==iCut){
              text.cut();
          }
          
          //SelectAll Option
          if(e.getSource()==iSelectAll){
              text.selectAll();
          }
          
          //Cursor Option
        if(e.getSource()==iCursor){         
        if(iCursor.getText().equals("Cursor: OFF")){
             iCursor.setText("Cursor: ON");  
             text.setFocusable(false);
        }
        else if(iCursor.getText().equalsIgnoreCase("Cursor: ON")){
           iCursor.setText("Cursor: OFF");
           text.setFocusable(true);
           }
       }
        
        
        /*Background Color Menu Items
        White Background Color
        */
        if(e.getSource()==iWhite){
            text.setForeground(Color.black);
            text.setBackground(Color.white);
            text.setCaretColor(Color.black);
        }
        
        //Black background Color
        if(e.getSource()==iBlack){
            text.setForeground(Color.white);
            text.setBackground(Color.black);
             text.setCaretColor(Color.white);
        }
        
        //Blue Background Color
        if(e.getSource()==iBlue){
            text.setForeground(Color.white);
            text.setBackground(Color.blue);
             text.setCaretColor(Color.white);
        }
        
        if(e.getSource()==fileShow){
            String fileName="names.txt";
            String line;
            String print="";
            filenames.clear();
            try{
                BufferedReader br = new BufferedReader(new FileReader(fileName));
                if(!br.ready()){
                    JOptionPane.showMessageDialog(this, "Files not found.");
                }
                else{
                while((line=br.readLine())!=null){
                    filenames.add(line);
                    print+=line+"\n";
                }
                br.close();  
                 JOptionPane.showMessageDialog(this,print);
                }
            }
            catch(IOException ex){
                System.out.println(ex);
            }
   
        }
             
        if(e.getSource()==alphabeticSort){
           Collections.sort(filenames);
           rewriteDataFile();
        }
        
        if(e.getSource()==back){
            welcome = new Welcome();
            this.setVisible(false);
        }
        /*File Menu Methods        
          New File Option*/
        if(e.getSource()==iNew){
            text.setText("");
            this.setTitle("TextEditor:    New File");
            fileAdress = null;       
        }
        
        if(e.getSource()==descendingSort){
            descendingOrder();
        }
        
        if(e.getSource()==ascendingSort){
            ascendingOrder();
        }
    }

    //saveAs Function
    public void saveAs(){
         JFileChooser chooser= new JFileChooser();
         FileNameExtensionFilter textFilter=new FileNameExtensionFilter("Only Text Files(.txt)","txt");
         chooser.setAcceptAllFileFilterUsed(false);
         chooser.addChoosableFileFilter(textFilter);
        int chooserValue= chooser.showSaveDialog(this);
        if(chooserValue== JFileChooser.APPROVE_OPTION){
            fileAdress=chooser.getSelectedFile().getAbsolutePath();
            String file= chooser.getSelectedFile().getAbsolutePath();
            if(!file.contains(".txt")){
                file=file+".txt";
                fileAdress=chooser.getSelectedFile().getAbsolutePath()+".txt";
            }
            File filecheck = new File(fileAdress);
            if(filecheck.exists()){
                int option = JOptionPane.showConfirmDialog(this, chooser.getSelectedFile().getName()+".txt is already exists.\n Do you want to replace it?");
                if(option==0){// 0 means yes
                save();
                }
            }
            else{
            try {
                PrintWriter  fou= new PrintWriter(file);
                fou.print(text.getText());
                fou.close();
                this.setTitle("TextEditor:    "+chooser.getSelectedFile().getName()+".txt");
                c++;
                count.setText("Files Saved: "+c+"    ");
                filenames.add(chooser.getSelectedFile().getName()+".txt");
                try{
                    FileWriter fw = new FileWriter(names);
                    Writer output = new BufferedWriter(fw);
                    int size=filenames.size();
                    for(int i=0;i<size;i++){
                    output.write(filenames.get(i)+"\n");
                    }
                    output.close();
                }
                catch(IOException e){
                    System.out.println(e);
                }
                
            } catch (FileNotFoundException ex) {
                Logger.getLogger(TextEditor.class.getName()).log(Level.SEVERE, null, ex);
                JOptionPane.showMessageDialog(this,"File Not Saved.");
            }
            
        }
        }
    }
    
    void save(){
         if(fileAdress==null){
           saveAs();    
           }
           else{
               try{
                PrintWriter  fou= new PrintWriter(fileAdress);
                fou.print(text.getText());
                fou.close();
            }
            catch(FileNotFoundException ex){
                JOptionPane.showMessageDialog(this, "File Not Saved.");
            }
           }
    }
    
    void fontMenu(String name , int size,int itemSize){
        menuFile.setFont(new Font(name,Font.BOLD,size));
        menuEdit.setFont(new Font(name,Font.BOLD,size));
        menuFormat.setFont(new Font(name,Font.BOLD,size));
        menuBackgroundColor.setFont(new Font(name,Font.BOLD,size));    
       back.setFont(new Font(name,Font.BOLD,size)); 
       count.setFont(new Font(name,Font.BOLD,size));
       menuView.setFont(new Font(name,Font.BOLD,size));
       
       iNew.setFont(new Font(name,Font.PLAIN,itemSize));
       iOpen.setFont(new Font(name,Font.PLAIN,itemSize));
       iSave.setFont(new Font(name,Font.PLAIN,itemSize));
       iSaveAs.setFont(new Font(name,Font.PLAIN,itemSize));
       iPrint.setFont(new Font(name,Font.PLAIN,itemSize));
       iDelete.setFont(new Font(name,Font.PLAIN,itemSize));
       iExit.setFont(new Font(name,Font.PLAIN,itemSize));
       
      // JMenuItem wordWrap,iFontArial, iFontCSMS, iFontTNR,iSize8,iSize12,iSize16,iSize20,iSize24,iSize28,iSize32,iSize36,iSize40,iColor,iCursor;
        wordWrap.setFont(new Font(name,Font.PLAIN,itemSize));
        iFontArial.setFont(new Font(name,Font.PLAIN,itemSize));
        iFontCSMS.setFont(new Font(name,Font.PLAIN,itemSize));
        iFontTNR.setFont(new Font(name,Font.PLAIN,itemSize));
        iSize8.setFont(new Font(name,Font.PLAIN,itemSize));
        iSize12.setFont(new Font(name,Font.PLAIN,itemSize));
        iSize16.setFont(new Font(name,Font.PLAIN,itemSize));
        iSize20.setFont(new Font(name,Font.PLAIN,itemSize));
        iSize24.setFont(new Font(name,Font.PLAIN,itemSize));
        iSize28.setFont(new Font(name,Font.PLAIN,itemSize));
        iSize32.setFont(new Font(name,Font.PLAIN,itemSize));
        iSize36.setFont(new Font(name,Font.PLAIN,itemSize));
        iSize40.setFont(new Font(name,Font.PLAIN,itemSize));
        iColor.setFont(new Font(name,Font.PLAIN,itemSize));
        iCursor.setFont(new Font(name,Font.PLAIN,itemSize));
        
        //JMenuItem iFind,iInsert,iCut,iCopy,iPaste,iSelectAll;
        iFind.setFont(new Font(name,Font.PLAIN,itemSize));
        iInsert.setFont(new Font(name,Font.PLAIN,itemSize));
        iCut.setFont(new Font(name,Font.PLAIN,itemSize));
        iCopy.setFont(new Font(name,Font.PLAIN,itemSize));
        iPaste.setFont(new Font(name,Font.PLAIN,itemSize));
        iSelectAll.setFont(new Font(name,Font.PLAIN,itemSize));
        
        //JMenuItem iWhite,iBlack,iBlue;
        iWhite.setFont(new Font(name,Font.PLAIN,itemSize));
        iBlack.setFont(new Font(name,Font.PLAIN,itemSize));
        iBlue.setFont(new Font(name,Font.PLAIN,itemSize));
        menuFont.setFont(new Font(name,Font.PLAIN,itemSize));
        menuSize.setFont(new Font(name,Font.PLAIN,itemSize));
        fileShow.setFont(new Font(name,Font.PLAIN,itemSize));
        alphabeticSort.setFont(new Font(name,Font.PLAIN,itemSize));
        descendingSort.setFont(new Font(name,Font.PLAIN,itemSize));
        ascendingSort.setFont(new Font(name,Font.PLAIN,itemSize));
        
    }
    //Descending sort method
    void descendingOrder(){
        String a1[]=new String[filenames.size()];
        for(int i = 0;i<filenames.size();i++){
            a1[i]=filenames.get(i);
        }
        for(int i=0;i<a1.length;i++){
            for(int j = 0;j<a1.length-1;j++){ 
            File f1=new File("C:\\Users\\asifk\\Documents\\"+a1[j+1]);
            File f2=new File("C:\\Users\\asifk\\Documents\\"+a1[j]);
            if(f1.length()>f2.length()){
                String temp = a1[j+1];
                a1[j+1]=a1[j];
                a1[j]=temp;
            }
            
            }
        }
        
        filenames.clear();
        for(int i=0;i<a1.length;i++){
        filenames.add(a1[i]);
        }
        
        rewriteDataFile();
    }
    
    //Ascending Sort method
       void ascendingOrder(){
        String a1[]=new String[filenames.size()];
        for(int i = 0;i<filenames.size();i++){
            a1[i]=filenames.get(i);
        }
        for(int i=0;i<a1.length;i++){
            for(int j = 0;j<a1.length-1;j++){ 
            File f1=new File("C:\\Users\\asifk\\Documents\\"+a1[j+1]);
            File f2=new File("C:\\Users\\asifk\\Documents\\"+a1[j]);
            if(f1.length()<f2.length()){
                String temp = a1[j+1];
                a1[j+1]=a1[j];
                a1[j]=temp;
            }
            
            }
        }
        
        filenames.clear();
        for(int i=0;i<a1.length;i++){
        filenames.add(a1[i]);
        }
        
        rewriteDataFile();
    }
    
    //Rewrite File method
    void rewriteDataFile(){
         try{
            FileWriter fw = new FileWriter("names.txt", false);
            PrintWriter pw = new PrintWriter(fw, false);
            pw.flush();
            pw.close();
            fw.close();
    }catch(Exception exception){
        System.out.println("Exception have been caught");
    }
            try{
                FileWriter fw = new FileWriter(names);
                Writer output = new BufferedWriter(fw);
                int size=filenames.size();
               for(int i=0;i<size;i++){
                output.write(filenames.get(i).toString()+"\n");
                 }
                    output.close();
                }
                catch(Exception ex){
                    System.out.println(ex);
                }
    }
  
   
}

