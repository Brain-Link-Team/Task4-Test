import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

import java.awt.*;
import javax.swing.*;

class T4Test {

    //INTEGRATION TEST
    @Test
    void checkclass() {
        T4 t4 = new T4();
        JFrame frame = t4.frame;
        JMenuBar menuBar = t4.menuBar;
        JMenu menu = menuBar.getMenu(0);
        JMenuItem item = menu.getItem(2);
        assertNotNull(frame);
        assertEquals(2, frame.getContentPane().getComponentCount());
        assertEquals(1, menuBar.getComponentCount());

        item.doClick();
        assertTrue(true);
    }

    //UNIT TEST
    @Test
    void checkhomepanel() {
        T4 t1 = new T4();
        JPanel panel= t1.homePanel();
        JLabel label =(JLabel)panel.getComponent(0);
        assertNotNull(panel);
        assertEquals(1, panel.getComponentCount());
        assertTrue(panel.getComponent(0) instanceof JLabel);
        assertEquals("Welcome to Main Page, you can toggle the options above",label.getText());
        assertEquals(Color.WHITE, label.getForeground());
    }

    //UNIT TEST
    @Test
    void checkpanel(){
        T4 t2 = new T4();
        JPanel panel= t2.panel("images/NG.jpg");
        assertNotNull(panel);
        assertEquals(Color.BLACK, panel.getBackground());
        assertTrue(panel.getComponent(0) instanceof JLabel);
        JLabel label =(JLabel)panel.getComponent(0);
        assertNotNull(label.getIcon());
    }

    //UNIT TEST
    @Test
    void checkmenu() {
        T4 t3 = new T4();
        JMenuBar menuBar = t3.menu();
        assertEquals(1, menuBar.getComponentCount());
        assertTrue(t3.menuBar.getComponent(0) instanceof JMenu);
        assertEquals("Images of Animals", menuBar.getMenu(0).getText());
    }


}