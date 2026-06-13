/*
  Author: John Paul Adolph Tortoledo
  Email: johnpaultort@csu.fullerton.edu
  Professor: Prof. Holliday
  CWID: 884477127
  Class: CPSC 223J
  Assignment: 6/Final - Cat and Mouse
  Due Date: December 18, 2025 @ 11:59 PM

  File: CatMouseFrame.java

  Statement of Purpose:
  This file creates the main application window (JFrame) for the Cat and Mouse program.
  It organizes the layout by adding the primary game panel.

  Program Description:
  The JFrame window contains the CatMousePanel which draws the race track, animates
  the cat and mouse, and contains the control interface for the game.
*/

import javax.swing.*;

// Main application window for Cat and Mouse game
// It sets up the JFrame and adds the CatMousePanel
public class CatMouseFrame extends JFrame {

    public CatMouseFrame() {
        // Title and default close operation
        setTitle("Cat and Mouse");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Add the main game panel
        CatMousePanel panel = new CatMousePanel();
        add(panel);

        pack();
        setLocationRelativeTo(null);
        setVisible(true);
    }
}

