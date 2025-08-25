
package text;

import java.awt.Color;
import javax.swing.text.BadLocationException;
import javax.swing.text.DefaultHighlighter;
import javax.swing.text.Document;
import javax.swing.text.Highlighter;
import javax.swing.text.JTextComponent;

public class HighLighting{
    TextEditor gui;
    public HighLighting(TextEditor gui){
        this.gui=gui;
    }

public class MyHighLightPainter extends DefaultHighlighter.DefaultHighlightPainter{
    public MyHighLightPainter(Color color){
        super(color);
    }
}

Highlighter.HighlightPainter  myHighligher=new MyHighLightPainter(Color.yellow); //DefaultHighlighter.DefaultHighlightPainter implements Highlighter.HighlightPainter
   public void highlight(JTextComponent textComp, String pattern){
       removeHighLight(textComp);
       try{
       Highlighter highlighter = textComp.getHighlighter();
       Document doc = textComp.getDocument();
       String text = doc.getText(0, doc.getLength());
       int pos=0;
       
       while((pos=text.toUpperCase().indexOf(pattern.toUpperCase(),pos))>=0){
           highlighter.addHighlight(pos, pos+pattern.length(), myHighligher); //takes Highlighter.HighlightPainter object and method of Highlighter
           pos+=pattern.length();
       }
       }
       catch(BadLocationException ex){
         
       }
   }
   public void removeHighLight(JTextComponent textComp){
       Highlighter highlight = textComp.getHighlighter();
       Highlighter.Highlight[] highlights= highlight.getHighlights();//method of Highlighter
       
        for (Highlighter.Highlight highlight1 : highlights) {
            if (highlight1.getPainter() instanceof MyHighLightPainter) {
                highlight.removeHighlight(highlight1);//method of Highlighter
            }
        }
}
}
