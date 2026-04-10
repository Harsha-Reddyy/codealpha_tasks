import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

public class StudentGradeTracker extends JFrame {

    private JTextField nameField, marksField;
    private JTextArea displayArea;
    private ArrayList<Integer> marksList = new ArrayList<>();
    private ArrayList<String> nameList = new ArrayList<>();

    public StudentGradeTracker() {
        setTitle("Student Grade Tracker");
        setSize(400, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new FlowLayout());

        JLabel nameLabel = new JLabel("Student Name:");
        nameField = new JTextField(15);
        JLabel marksLabel = new JLabel("Marks:");
        marksField = new JTextField(15);

        JButton addButton = new JButton("Add Student");
        JButton summaryButton = new JButton("Show Summary");

        displayArea = new JTextArea(15, 30);
        displayArea.setEditable(false);

        add(nameLabel);
        add(nameField);
        add(marksLabel);
        add(marksField);
        add(addButton);
        add(summaryButton);
        add(new JScrollPane(displayArea));

        addButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String name = nameField.getText();
                int marks = Integer.parseInt(marksField.getText());

                nameList.add(name);
                marksList.add(marks);

                displayArea.append(name + " - " + marks + "\n");

                nameField.setText("");
                marksField.setText("");
            }
        });

        summaryButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                if (marksList.isEmpty()) {
                    displayArea.append("No data available!\n");
                    return;
                }

                int total = 0;
                int highest = marksList.get(0);
                int lowest = marksList.get(0);

                for (int mark : marksList) {
                    total += mark;
                    if (mark > highest) highest = mark;
                    if (mark < lowest) lowest = mark;
                }

                double average = (double) total / marksList.size();

                displayArea.append("\nAverage: " + average);
                displayArea.append("\nHighest: " + highest);
                displayArea.append("\nLowest: " + lowest + "\n\n");
            }
        });
    }

    public static void main(String[] args) {
        new StudentGradeTracker().setVisible(true);
    }
}