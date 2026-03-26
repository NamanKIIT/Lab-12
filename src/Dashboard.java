import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

class PersonalLifeManager {
    JFrame frame;
    CardLayout card;
    JPanel mainPanel;

    PersonalLifeManager() {
        frame = new JFrame("Personal Life Manager");
        card = new CardLayout();
        mainPanel = new JPanel(card);

        DashboardPanel dashboard = new DashboardPanel();
        TaskPanel task = new TaskPanel();
        MoodPanel mood = new MoodPanel();

        mainPanel.add(dashboard, "dashboard");
        mainPanel.add(task, "task");
        mainPanel.add(mood, "mood");

        frame.add(mainPanel);
        frame.setSize(400,400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }

    class DashboardPanel extends JPanel {
        DashboardPanel() {
            setLayout(new GridLayout(3,1));

            JButton taskBtn = new JButton("Task Manager");
            JButton moodBtn = new JButton("Mood Tracker");

            add(new JLabel("Dashboard",SwingConstants.CENTER));
            add(taskBtn);
            add(moodBtn);

            taskBtn.addActionListener(new ActionListener(){
                public void actionPerformed(ActionEvent e){
                    card.show(mainPanel,"task");
                }
            });

            moodBtn.addActionListener(new ActionListener(){
                public void actionPerformed(ActionEvent e){
                    card.show(mainPanel,"mood");
                }
            });
        }
    }

    class TaskPanel extends JPanel {
        DefaultListModel<String> model;
        JList<String> list;

        TaskPanel() {
            setLayout(new BorderLayout());

            model = new DefaultListModel<>();
            list = new JList<>(model);

            JTextField field = new JTextField();

            JButton add = new JButton("Add");
            JButton done = new JButton("Complete");
            JButton delete = new JButton("Delete");
            JButton back = new JButton("Back");

            JPanel top = new JPanel(new BorderLayout());
            top.add(field,BorderLayout.CENTER);
            top.add(add,BorderLayout.EAST);

            JPanel bottom = new JPanel();
            bottom.add(done);
            bottom.add(delete);
            bottom.add(back);

            add(top,BorderLayout.NORTH);
            add(new JScrollPane(list),BorderLayout.CENTER);
            add(bottom,BorderLayout.SOUTH);

            add.addActionListener(new ActionListener(){
                public void actionPerformed(ActionEvent e){
                    model.addElement(field.getText());
                    field.setText("");
                }
            });

            done.addActionListener(new ActionListener(){
                public void actionPerformed(ActionEvent e){
                    int i = list.getSelectedIndex();
                    if(i!=-1){
                        model.set(i,model.get(i)+" ✔");
                    }
                }
            });

            delete.addActionListener(new ActionListener(){
                public void actionPerformed(ActionEvent e){
                    int i = list.getSelectedIndex();
                    if(i!=-1){
                        model.remove(i);
                    }
                }
            });

            back.addActionListener(new ActionListener(){
                public void actionPerformed(ActionEvent e){
                    card.show(mainPanel,"dashboard");
                }
            });
        }
    }

    class MoodPanel extends JPanel {
        ArrayList<String> moods;
        DefaultListModel<String> model;

        MoodPanel() {
            setLayout(new BorderLayout());

            moods = new ArrayList<>();
            model = new DefaultListModel<>();

            JList<String> list = new JList<>(model);

            JButton happy = new JButton("😀 Happy");
            JButton neutral = new JButton("😐 Neutral");
            JButton sad = new JButton("😔 Sad");
            JButton back = new JButton("Back");

            JPanel buttons = new JPanel();
            buttons.add(happy);
            buttons.add(neutral);
            buttons.add(sad);

            add(new JLabel("Mood Tracker",SwingConstants.CENTER),BorderLayout.NORTH);
            add(new JScrollPane(list),BorderLayout.CENTER);
            add(buttons,BorderLayout.SOUTH);
            add(back,BorderLayout.WEST);

            happy.addActionListener(new ActionListener(){
                public void actionPerformed(ActionEvent e){
                    model.addElement("Happy");
                }
            });

            neutral.addActionListener(new ActionListener(){
                public void actionPerformed(ActionEvent e){
                    model.addElement("Neutral");
                }
            });

            sad.addActionListener(new ActionListener(){
                public void actionPerformed(ActionEvent e){
                    model.addElement("Sad");
                }
            });

            back.addActionListener(new ActionListener(){
                public void actionPerformed(ActionEvent e){
                    card.show(mainPanel,"dashboard");
                }
            });
        }
    }

    public static void main(String[] args) {
        new PersonalLifeManager();
    }
}