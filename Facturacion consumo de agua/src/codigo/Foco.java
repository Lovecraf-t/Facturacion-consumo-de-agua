package codigo;

import javax.swing.*;
import java.awt.event.*;
/**
 *
 * @author jojo
 */
public class Foco extends FocusAdapter {
    public void focusGained(FocusEvent e){
        JTextField t = (JTextField) e.getSource();
        t.selectAll();
    }
}
