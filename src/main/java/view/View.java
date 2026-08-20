package view;

import javax.swing.*;
import java.awt.event.ActionListener;

public class View extends JFrame {

    private JPanel panel;
    private JButton addSimpleTask;
    private JButton addComplexTask;
    private JButton hire;
    private JButton viewEmployees;



    public View(){

        this.panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.PAGE_AXIS));
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setSize(900, 900);
        this.setLocationRelativeTo(null);



        this.addSimpleTask = new JButton("Add simple task");
        this.addComplexTask = new JButton("Add complex task");
        this.hire = new JButton("Hire employee");

        this.viewEmployees = new JButton("View employees");


        panel.add(addSimpleTask);
        panel.add(addComplexTask);
        panel.add(hire);

        panel.add(viewEmployees);

        this.add(panel);

        this.setVisible(true);
    }

    public void addSimpleTaskListener(ActionListener actionListener){

        addSimpleTask.addActionListener(actionListener);
    }

    public void addComplexTaskListener(ActionListener actionListener){
        addComplexTask.addActionListener(actionListener);
    }


    public void addHireListener(ActionListener actionListener){

        hire.addActionListener(actionListener);
    }

    public void addViewEmployeesListener(ActionListener actionListener){

        viewEmployees.addActionListener(actionListener);
    }





}
