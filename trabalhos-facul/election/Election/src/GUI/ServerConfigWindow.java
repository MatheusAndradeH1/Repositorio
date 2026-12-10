package GUI;


import java.awt.Component;
import java.util.ArrayList;
import java.util.List;
import java.util.Vector;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import Controller.Controller;

public class ServerConfigWindow extends GenericWindow {
    public ServerConfigWindow() {
        initComponents();
        setTitle("Configuração de Servidor de Votação");
        questionTextField.setText("");
        maxVotesTextField.setText("");
        setHelpTextFromFile("Election/src/GUI/ServerConfigWindowHelpText.txt");
        DefaultTableModel model = new DefaultTableModel();
        model.addColumn("Opção");
        jTable1.setModel(model);
    }

    private void initComponents() {

        questionTextField = new javax.swing.JTextField();
        jLabel1 = new javax.swing.JLabel();
        addOptionBtn = new javax.swing.JButton();
        startServerBtn = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        removeOptionBtn = new javax.swing.JButton();
        jLabel2 = new javax.swing.JLabel();
        maxVotesTextField = new javax.swing.JTextField();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        questionTextField.setText("jTextField1");

        jLabel1.setText("Pergunta:");

        addOptionBtn.setText("Adicionar Opção");
        addOptionBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                addOptionBtnClicked(evt);
            }
        });

        startServerBtn.setText("Iniciar Servidor de Votação");
        startServerBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                startServerBtnClicked(evt);
            }
        });

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
                new Object [][] {
                        {null, null, null, null},
                        {null, null, null, null},
                        {null, null, null, null},
                        {null, null, null, null}
                },
                new String [] {
                        "Title 1", "Title 2", "Title 3", "Title 4"
                }
        ));
        jScrollPane1.setViewportView(jTable1);

        removeOptionBtn.setText("Remover Opção");
        removeOptionBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                removeOptionBtnClicked(evt);
            }
        });

        jLabel2.setText("Máximo de Votos:");

        maxVotesTextField.setText("jTextField1");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
                layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(layout.createSequentialGroup()
                                .addContainerGap()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(startServerBtn, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                        .addGroup(layout.createSequentialGroup()
                                                .addComponent(jLabel1)
                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                                .addComponent(questionTextField))
                                        .addComponent(addOptionBtn, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                        .addComponent(jScrollPane1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 388, Short.MAX_VALUE)
                                        .addComponent(removeOptionBtn, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                        .addGroup(layout.createSequentialGroup()
                                                .addComponent(jLabel2)
                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                                .addComponent(maxVotesTextField)))
                                .addContainerGap())
        );
        layout.setVerticalGroup(
                layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(layout.createSequentialGroup()
                                .addContainerGap()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                        .addComponent(jLabel1)
                                        .addComponent(questionTextField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                        .addComponent(jLabel2)
                                        .addComponent(maxVotesTextField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(addOptionBtn)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(removeOptionBtn)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(startServerBtn, javax.swing.GroupLayout.DEFAULT_SIZE, 62, Short.MAX_VALUE)
                                .addContainerGap())
        );

        pack();
        setLocationRelativeTo(null);
    }

    private void addOptionBtnClicked(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_addOptionBtnClicked
        DefaultTableModel tableModel = ((DefaultTableModel) jTable1.getModel());
        tableModel.addRow(new Object[]{""});
        
        int newRow = tableModel.getRowCount() - 1;
        jTable1.editCellAt(newRow, 0);
        
        Component editorComponent = jTable1.getEditorComponent();
        JTextField optionTextField = (JTextField) editorComponent;
        optionTextField.requestFocus();
    }

    private void removeOptionBtnClicked(java.awt.event.ActionEvent evt) {
        int selectedRow = jTable1.getSelectedRow();
        if(selectedRow > -1){
            ((DefaultTableModel) jTable1.getModel()).removeRow(selectedRow);
        }else{
            JOptionPane.showMessageDialog(this, "Selecione uma opção!");
        }
    }

    private void startServerBtnClicked(java.awt.event.ActionEvent evt) {
        String question = questionTextField.getText();
        List optionsVector = ((DefaultTableModel) jTable1.getModel()).getDataVector();
        List<String> options = new ArrayList<>();
        optionsVector.forEach((o)->options.add((String) ((Vector)o).get(0)));
        String maxVotesString = maxVotesTextField.getText();

        if(question.isBlank()){
            JOptionPane.showMessageDialog(this, "Digite a pergunta!");
        }else if(options.isEmpty()){
            JOptionPane.showMessageDialog(this, "Digite opções!");
        }else if(options.size() < 2){
            JOptionPane.showMessageDialog(this, "Não é possível criar uma votação com apenas 1 opção!");
        }else if(maxVotesString.isBlank()){
            JOptionPane.showMessageDialog(this, "Insira um número máximo de votos!");
        }else{
            try{
                int maxVotes = Integer.parseInt(maxVotesString);
                Controller.setServer(55555);
                Controller.setServerElectionData(question, options, maxVotes);
                Controller.startServer();
                switchTo(new ServerWindow());
            }catch (NumberFormatException e){
                JOptionPane.showMessageDialog(this, "Insira um número válido!");
            }
        }
    }

    private javax.swing.JButton removeOptionBtn;
    private javax.swing.JButton addOptionBtn;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jTable1;
    private javax.swing.JTextField questionTextField;
    private javax.swing.JTextField maxVotesTextField;
    private javax.swing.JButton startServerBtn;
}
