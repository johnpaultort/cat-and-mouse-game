/*
  Author: John Paul Adolph Tortoledo
  Email: johnpaultort@csu.fullerton.edu
  Professor: Prof. Holliday
  CWID: 884477127
  Class: CPSC 223J
  Assignment: 6/Final - Cat and Mouse
  Due Date: December 18, 2025 @ 11:59 PM

  File: CatMousePanel.java

  Statement of Purpose:
  This file contains the main panel for the Cat and Mouse program.
  It manages the GUI components, draws the cat and mouse, and handles game logic and animation.

  Program Description:
  The CatMousePanel implements the graphical user interface with the race track,
  displays and animates the cat and mouse balls, manages user input controls,
  and runs the game timers controlling movement and game flow.

  Optional Comments/TODOS:
  Initialize positions and velocities based on user input.
  Move cat with mouse movement logic, make sure it tracks with timers.
  Update coordinates and respond to user input dynamically.

*/

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class CatMousePanel extends JPanel {
    // Panel Dimensions that fit my screen
    // Spoke to prof about this he was okay with it
    public static final int WIDTH = 1000;
    public static final int HEIGHT = 850;

    // Field where cat and mouse move
    private static final int FIELD_HEIGHT = 600;

    // Button panel height
    private static final int CONTROL_HEIGHT = 300;
    // Diameters
    private static final int CAT_DIAM = 40;
    private static final int MOUSE_DIAM = 12;

    // Positions and Velocities
    private double catX, catY, mouseX, mouseY;
    private double catDX, catDY, mouseDX, mouseDY;
    // Speeds
    private double catSpeed = 2.0;
    private double mouseSpeed = 3.0;

    private boolean running = false;

    // Initlialize mouse bounce count
    private int mouseBounceCount = 0;

    // Buttons and Text Fields
    private JButton initBtn = new JButton("Initialize");
    private JButton goBtn = new JButton("Go");
    private JButton exitBtn = new JButton("Exit");
    
    // Creates text fields for user input
    private JTextField catDirBox = new JTextField(6);
    private JTextField mouseDirBox = new JTextField(6);
    private JTextField catSpeedBox = new JTextField(6);
    private JTextField mouseSpeedBox = new JTextField(6);

    // Uneditable text fields for coordinates
    // Updates as the cat and mouse move
    private JTextField catCoordBox = new JTextField(10);
    private JTextField mouseCoordBox = new JTextField(10);

    // Timers for animation and instructions
    // Clocks:  In this program you will have one refresh clock, one mouse motion clock, and one cat motion clock.
    private Timer refreshTimer;
    private Timer mouseTimer;
    private Timer catTimer;

    // Constructor for CatMousePanel
    public CatMousePanel() {
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setLayout(null);

        // Setup UI timers, and listeners
        setupUI();
        setupTimers();
        setupListeners();
    }

    // Sets up the UI components
    private void setupUI() {
        JLabel title = new JLabel("Cat and Mouse by John Paul Tortoledo", JLabel.CENTER);
        title.setOpaque(true);
        title.setBackground(new Color(190, 210, 230));
        title.setBounds(0, 0, WIDTH, 40);
        add(title);

        // Control panel
        JPanel control = new JPanel(null);
        control.setBackground(new Color(255, 182, 193));
        control.setBounds(0, FIELD_HEIGHT, WIDTH, CONTROL_HEIGHT);
        add(control);

        initBtn.setBounds(30, 20, 120, 40);
        control.add(initBtn);

        //labels and text boxes for user input
        control.add(label("Cat initial direction", 30, 70));
        control.add(catDirBox).setBounds(30, 95, 70, 30);

        control.add(label("Mouse initial direction", 30, 130));
        control.add(mouseDirBox).setBounds(30, 155, 70, 30);

        control.add(label("Cat Variable Speed", 250, 70));
        control.add(catSpeedBox).setBounds(250, 95, 90, 30);

        control.add(label("Mouse Variable Speed", 250, 130));
        control.add(mouseSpeedBox).setBounds(250, 155, 90, 30);
    
        goBtn.setBounds(550, 20, 120, 50);
        control.add(goBtn);

        control.add(label("Cat Coordinates", 540, 90));
        catCoordBox.setEditable(false);
        control.add(catCoordBox).setBounds(540, 115, 120, 30);

        control.add(label("Mouse Coordinates", 540, 140));
        mouseCoordBox.setEditable(false);
        control.add(mouseCoordBox).setBounds(540, 165, 120, 30);

        int rightSectionX = 750;
        int rightSectionWidth = 250;
        int exitBtnWidth = 120;
        int exitBtnHeight = 50;
        int exitBtnX = rightSectionX + (rightSectionWidth - exitBtnWidth) / 2;
        int exitBtnY = (CONTROL_HEIGHT - exitBtnHeight) / 2;

        exitBtn.setBounds(exitBtnX, exitBtnY, exitBtnWidth, exitBtnHeight);
        control.add(exitBtn);
    }

    // Helper method to create labels
    private JLabel label(String txt, int x, int y) {
        JLabel l = new JLabel(txt);
        l.setBounds(x, y, 160, 20);
        return l;
    }

    // Gathers timers for animation
    private void setupTimers() {
        refreshTimer = new Timer(30, e -> repaint());
        mouseTimer = new Timer(30, e -> moveMouse());
        catTimer = new Timer(30, e -> moveCat());
    }

    // Sets up the button listeners
    private void setupListeners() {
        initBtn.addActionListener(e -> initializeGame());

        // Toggles between starting and pausing
        goBtn.addActionListener(e -> {
            if (!running) {
                running = true;
                goBtn.setText("Pause");
                refreshTimer.start();
                mouseTimer.start();
                catTimer.start();
            } else {
                running = false;
                goBtn.setText("Go");
                refreshTimer.stop();
                mouseTimer.stop();
                catTimer.stop();
            }
        });

        exitBtn.addActionListener(e -> System.exit(0));

        // Updates cat speed
        // If paused the cat speed will update
        catSpeedBox.addActionListener(e -> {
            try {
                double newSpeed = Double.parseDouble(catSpeedBox.getText());
                if (newSpeed >= 0)
                    catSpeed = newSpeed;
            } catch (NumberFormatException ignored) {}
        });

        // Updates mouse speed and recalculates delta
        mouseSpeedBox.addActionListener(e -> {
            try {
                double newSpeed = Double.parseDouble(mouseSpeedBox.getText());
                if (newSpeed >= 0)
                    mouseSpeed = newSpeed;
                updateMouseDelta();
            } catch (NumberFormatException ignored) {}
        });
    }

    private void initializeGame() {
        try {
            double catAngle = Math.toRadians(Double.parseDouble(catDirBox.getText()));
            double mouseAngle = Math.toRadians(Double.parseDouble(mouseDirBox.getText()));

            // Parse speeds
            catSpeed = Double.parseDouble(catSpeedBox.getText());
            mouseSpeed = Double.parseDouble(mouseSpeedBox.getText());

            // Calculate initial deltas
            catDX = Math.cos(catAngle) * catSpeed;
            catDY = Math.sin(catAngle) * catSpeed;

            mouseDX = Math.cos(mouseAngle) * mouseSpeed;
            mouseDY = Math.sin(mouseAngle) * mouseSpeed;

            catX = WIDTH * 0.65;
            catY = FIELD_HEIGHT * 0.5;

            mouseX = WIDTH * 0.25;
            mouseY = FIELD_HEIGHT * 0.5;

            mouseBounceCount = 0;

            catDirBox.setEnabled(false);
            mouseDirBox.setEnabled(false);
            
            updateCoords();

            running = false;
            goBtn.setText("Go");
            
            // Stops timers if they were running
            refreshTimer.stop();
            mouseTimer.stop();
            catTimer.stop();
            
            // Shows initalized positions
            repaint();

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Please enter valid numbers in all boxes before initializing.", "Input Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    // Moves the mouse and handles bouncing logic
    private void moveMouse() {
        mouseX += mouseDX;
        mouseY += mouseDY;

        boolean bounced = false;

        // Check for wall collisions
        if (mouseX <= 0) {
            mouseX = 0;
            mouseDX = -mouseDX;
            bounced = true;
        } else if (mouseX + MOUSE_DIAM >= WIDTH) {
            mouseX = WIDTH - MOUSE_DIAM;
            mouseDX = -mouseDX;
            bounced = true;
        }
        if (mouseY <= 40) {
            mouseY = 40;
            mouseDY = -mouseDY;
            bounced = true;
        } else if (mouseY + MOUSE_DIAM >= FIELD_HEIGHT) {
            mouseY = FIELD_HEIGHT - MOUSE_DIAM;
            mouseDY = -mouseDY;
            bounced = true;
        }

        if (bounced) {
            mouseBounceCount++;
            if (mouseBounceCount >= 7) {
                gameOver("Mouse has bounced off walls 7 times.\nMouse wins! Cat is tired.");
            }
        }

        updateCoords();
    }

    // Moves the cat towards the mouse position
    // Cat always moves directly towards the mouse not around it
    private void moveCat() {
        double dx = mouseX - catX;
        double dy = mouseY - catY;
        double dist = Math.sqrt(dx * dx + dy * dy);

        if (dist > 0) {
            catX += (dx / dist) * catSpeed;
            catY += (dy / dist) * catSpeed;
        }
        // If the cat catches the mouse return game over
        if (dist <= (CAT_DIAM + MOUSE_DIAM) / 2.0) {
            gameOver("Cat has captured the mouse!\nCat wins!");
        }

        updateCoords();
    }

    // Handles game over case
    private void gameOver(String message) {
        running = false;
        goBtn.setText("Go");
        refreshTimer.stop();
        mouseTimer.stop();
        catTimer.stop();

        JOptionPane.showMessageDialog(this, message, "Game Over", JOptionPane.INFORMATION_MESSAGE);

        catDirBox.setEnabled(true);
        mouseDirBox.setEnabled(true);
    }

    // Updates the coordinate text boxes
    // This is occurs as the animations run
    private void updateCoords() {
        catCoordBox.setText(String.format("%.1f , %.1f", catX, catY));
        mouseCoordBox.setText(String.format("%.1f , %.1f", mouseX, mouseY));
    }

    // Updates mouse delta based on current speed and direction
    private void updateMouseDelta() {
        double angle = Math.atan2(mouseDY, mouseDX);
        mouseDX = Math.cos(angle) * mouseSpeed;
        mouseDY = Math.sin(angle) * mouseSpeed;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        // Field background colors
        g.setColor(new Color(70, 180, 70));
        g.fillRect(0, 40, WIDTH, FIELD_HEIGHT - 40);

        // Draw mouse
        g.setColor(Color.BLUE);
        g.fillOval((int) mouseX, (int) mouseY, MOUSE_DIAM, MOUSE_DIAM);

        // Draw cat
        g.setColor(Color.RED);
        g.fillOval((int) catX, (int) catY, CAT_DIAM, CAT_DIAM);
    }
}