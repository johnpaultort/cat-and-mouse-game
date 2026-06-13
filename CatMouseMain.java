/*
  Author: John Paul Adolph Tortoledo
  Email: johnpaultort@csu.fullerton.edu
  Professor: Prof. Holliday
  CWID: 884477127
  Class: CPSC 223J
  Assignment: 6/Final - Cat and Mouse
  Due Date: December 18, 2025 @ 11:59 PM

  File: CatMouseMain.java

  Statement of Purpose:
  This file contains the main entry point of the Cat and Mouse program.
  It initializes the graphical user interface by creating the main application window.

  Program Description:
  The program simulates a Cat and Mouse game with a GUI where the cat chases the mouse.
  This file invokes the JFrame which contains the main panels and game logic.
*/

// Main entry point for Cat and Mouse program
// It initializes the GUI by creating the CatMouseFrame
// which contains the main game panels
public class CatMouseMain {
    public static void main(String[] args) {
        javax.swing.SwingUtilities.invokeLater(() -> {
            new CatMouseFrame();
        });
    }
}