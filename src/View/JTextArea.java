package View;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.event.FocusEvent;
import java.awt.event.FocusListener;
import javax.swing.BorderFactory;


@SuppressWarnings("serial")
public class JTextArea extends javax.swing.JTextArea {

    private String hint;
    
    // Constructor 1: For Input Fields (with hint text)
    public JTextArea(String hint,int textSize,int padding){
        super();
        this.hint=hint;
        setFont(new Font("Segoe UI Emoji",Font.BOLD,textSize));
        
        // 🔥 FIX: Use hover/light gray background for input areas on white panels
        setBackground(GUIConstants.hover); 
        setText(hint);
        setForeground(GUIConstants.textAreaHint);
        setBorder(BorderFactory.createEmptyBorder(padding, padding, padding, padding));
        
        // Ensure wrap and line breaks are active for multi-line text input
        setLineWrap(true); 
        setWrapStyleWord(true);

        addFocusListener(new FocusListener() {
            @Override
            public void focusLost(FocusEvent e) {
                if(getText().equals("")){
                    setText(hint);
                    setForeground(GUIConstants.textAreaHint);
                }
            }

            @Override
            public void focusGained(FocusEvent e) {
                    if(getText().equals(hint)){
                    setText("");
                    // 🔥 FIX: Use black text for visibility on the light background
                    setForeground(GUIConstants.black); 
                }
            }
        });
    }

    // Constructor 2: For Read-Only Text Display
    public JTextArea(String text,int textSize,Color color,int style){
        super();
        setFont(new Font("Segoe UI",style,textSize));
        setText(text);
        setForeground(color);
        setEditable(false);
        setBackground(null); // Transparent background for display
        
        // Enable wrapping and line breaks for post content display
        setLineWrap(true); 
        setWrapStyleWord(true); 
        
        setPreferredSize(new Dimension(100,(int)getPreferredSize().getHeight()));
    }

    public boolean isEmpty() {
        return getText().equals(hint) || getText().equals("");
    }
}