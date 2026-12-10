package GUI;

import Controller.Controller;

import javax.swing.*;
import java.io.EOFException;
import java.io.IOException;

public class MainMenu extends GenericWindow {

    public MainMenu() {
        initComponents();
        setTitle("Aplicativo Votação");
        setHelpTextFromFile("Election/src/GUI/MainMenuHelpText.txt");
    }

    private void initComponents() {

        configServerBtn = new javax.swing.JButton();
        votingClientBtn = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        configServerBtn.setText("Servidor de Eleição");
        configServerBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                configServerBtnClicked(evt);
            }
        });

        votingClientBtn.setText("Cliente para Votação");
        votingClientBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                votingClientBtnClicked(evt);
            }
        });

        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setText("Selecione o que esta janela será:");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(configServerBtn, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(votingClientBtn, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, 388, Short.MAX_VALUE))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap(26, Short.MAX_VALUE)
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(configServerBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(votingClientBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        pack();
        setLocationRelativeTo(null);
    }

    private void configServerBtnClicked(java.awt.event.ActionEvent evt) {
        switchTo(new ServerConfigWindow());
    }

    private void votingClientBtnClicked(java.awt.event.ActionEvent evt) {
        try {
            Controller.setClient(55555);
            try {
                Controller.receiveElectionState();
                switchTo(new ClientWindow());
            } catch(EOFException e){
                JOptionPane.showMessageDialog(this, "Servidor de votação fechado.");
            } catch (IOException | ClassNotFoundException e) {
                throw new RuntimeException(e);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Erro ao conectar-se ao servidor.");
        }
    }

    private javax.swing.JButton configServerBtn;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JButton votingClientBtn;
}
