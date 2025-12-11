package View;

import java.awt.Dimension;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JScrollBar;
import javax.swing.plaf.basic.BasicScrollBarUI;

@SuppressWarnings("serial")
public class JScrollPane extends javax.swing.JScrollPane {

    public JScrollPane(JComponent component) {
        super(component);

        setBackground(null);
        // 🔥 FIX: Use the general GUI background for the viewport
        getViewport().setBackground(GUIConstants.background); 
        setBorder(null);

        JScrollBar scrollBar = new JScrollBar();
        scrollBar.setBackground(null);
        scrollBar.setBorder(null);

        scrollBar.setUI(new BasicScrollBarUI() {

            @Override
            protected void configureScrollBarColors() {
                // 🔥 FIX: Use hover color (light gray) for the scrollbar track
                this.trackColor = GUIConstants.hover; 
                // 🔥 FIX: Use accent blue for the scrollbar thumb
                this.thumbColor = GUIConstants.blue; 
            }

            // Remove the default buttons
            @Override
            protected JButton createDecreaseButton(int orientation) {
                return createZeroButton();
            }

            @Override
            protected JButton createIncreaseButton(int orientation) {
                return createZeroButton();
            }

            private JButton createZeroButton() {
                JButton btn = new JButton();
                btn.setPreferredSize(new Dimension(0, 0));
                btn.setMaximumSize(new Dimension(0, 0));
                btn.setMinimumSize(new Dimension(0, 0));
                return btn;
            }
        });

        setVerticalScrollBar(scrollBar);
        setHorizontalScrollBarPolicy(HORIZONTAL_SCROLLBAR_NEVER);

        // Define scrollbar dimensions
        getVerticalScrollBar().setPreferredSize(new Dimension(5, 0));
        getHorizontalScrollBar().setPreferredSize(new Dimension(0, 5));
        
        // Ensure smooth scrolling
        getVerticalScrollBar().setUnitIncrement(16);
    }
}