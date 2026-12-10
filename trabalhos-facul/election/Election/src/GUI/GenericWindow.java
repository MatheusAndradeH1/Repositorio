/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package GUI;

import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JFrame;
import javax.swing.JOptionPane;

public class GenericWindow extends javax.swing.JFrame {
    private String helpText = "";
    private String creditsText = "";

    public GenericWindow() {
        initComponents();
        setCreditsTextFromFile("Election/src/GUI/CreditsText.txt");
    }
    
    public void switchTo(JFrame newWindow){
        JFrame mainFrame = this;
        mainFrame.setVisible(false);
        newWindow.setVisible(true);
        newWindow.addWindowListener(new WindowAdapter(){
            @Override
            public void windowClosed(WindowEvent e){
                mainFrame.setVisible(true);
            }
        });
    }
    
    private String getTextFromFile(String filePath){
        BufferedReader br = null;
        String string = "";
        
        try {
            File file = new File(filePath);
            br = new BufferedReader(new FileReader(file));
            
            String line;
            while((line = br.readLine()) != null){
                string += line;
                string += '\n';
            }
            
        } catch (FileNotFoundException ex) {
            Logger.getLogger(GenericWindow.class.getName()).log(Level.SEVERE, null, ex);
        } catch (IOException ex) {
            Logger.getLogger(GenericWindow.class.getName()).log(Level.SEVERE, null, ex);
        } finally {
            try {
                br.close();
            } catch (IOException ex) {
                Logger.getLogger(GenericWindow.class.getName()).log(Level.SEVERE, null, ex);
            }
            return string;
        }
    }
    
    public void setHelpTextFromFile(String filePath){
        this.helpText = getTextFromFile(filePath);
    }
    
    public void setCreditsTextFromFile(String filePath){
        this.creditsText = getTextFromFile(filePath);
    }

    private void initComponents() {

        jMenuBar1 = new javax.swing.JMenuBar();
        helpMenu = new javax.swing.JMenu();
        helpMenuItem = new javax.swing.JMenuItem();
        creditsMenu = new javax.swing.JMenu();
        creditsMenuItem = new javax.swing.JMenuItem();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        helpMenu.setText("Ajuda");

        helpMenuItem.setText("Ajuda");
        helpMenuItem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                helpMenuItemActionPerformed(evt);
            }
        });
        helpMenu.add(helpMenuItem);

        jMenuBar1.add(helpMenu);

        creditsMenu.setText("Créditos");

        creditsMenuItem.setText("Créditos");
        creditsMenuItem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                creditsMenuItemActionPerformed(evt);
            }
        });
        creditsMenu.add(creditsMenuItem);

        jMenuBar1.add(creditsMenu);

        setJMenuBar(jMenuBar1);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 400, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 277, Short.MAX_VALUE)
        );

        pack();
    }

    private void helpMenuItemActionPerformed(java.awt.event.ActionEvent evt) {
        JOptionPane.showMessageDialog(this, helpText);
    }

    private void creditsMenuItemActionPerformed(java.awt.event.ActionEvent evt) {
        JOptionPane.showMessageDialog(this, creditsText);
    }

    private javax.swing.JMenu creditsMenu;
    private javax.swing.JMenuItem creditsMenuItem;
    private javax.swing.JMenu helpMenu;
    private javax.swing.JMenuItem helpMenuItem;
    private javax.swing.JMenuBar jMenuBar1;
}
