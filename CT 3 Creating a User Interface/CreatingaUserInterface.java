import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Random;

public class MenuApplication extends JFrame implements ActionListener {

    private JTextArea textArea;
    private JMenuItem dateTimeItem, writeFileItem, colorItem, exitItem;
    private Random random;

    public MenuApplication() {
        
        setTitle("Menu Application");
        setSize(500, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        random = new Random();

        textArea = new JTextArea();
        textArea.setEditable(false);
        add(new JScrollPane(textArea), BorderLayout.CENTER);

        JMenuBar menuBar = new JMenuBar();
        JMenu menu = new JMenu("Options");

        dateTimeItem = new JMenuItem("Show Date & Time");
        writeFileItem = new JMenuItem("Write to File");
        colorItem = new JMenuItem("Change Background Color");
        exitItem = new JMenuItem("Exit");

        dateTimeItem.addActionListener(this);
        writeFileItem.addActionListener(this);
        colorItem.addActionListener(this);
        exitItem.addActionListener(this);

        menu.add(dateTimeItem);
        menu.add(writeFileItem);
        menu.add(colorItem);
        menu.add(exitItem);

        menuBar.add(menu);
        setJMenuBar(menuBar);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == dateTimeItem) {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
            String dateTime = LocalDateTime.now().format(formatter);
            textArea.setText("Current Date and Time:\n" + dateTime);
        }

        else if (e.getSource() == writeFileItem) {
            try (FileWriter writer = new FileWriter("log.txt")) {
                writer.write(textArea.getText());
                JOptionPane.showMessageDialog(this, "Text written to log.txt");
            } catch (IOException ex) {
                JOptionPane.showMessageDialog(this, "Error writing to file");
            }
        }

        else if (e.getSource() == colorItem) {
            
            int red = random.nextInt(50);
            int green = 150 + random.nextInt(106); // 150–255
            int blue = random.nextInt(50);

            Color greenHue = new Color(red, green, blue);
            getContentPane().setBackground(greenHue);
        }

        else if (e.getSource() == exitItem) {
            System.exit(0);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new MenuApplication().setVisible(true);
        });
    }
}