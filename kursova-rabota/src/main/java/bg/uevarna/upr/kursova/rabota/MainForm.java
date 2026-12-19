/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package bg.uevarna.upr.kursova.rabota;

import com.formdev.flatlaf.FlatLightLaf;
import java.nio.file.Files;
import java.nio.file.Path;
import java.sql.SQLException;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author GRIGS
 */
public class MainForm extends javax.swing.JFrame {

    private static final String[] COLUMNS = {"Заглавие", "Автор", "Жанр", "Цена", "Количество", "Година"};
    private final Connect db;
    private final BookRepository repo;

    private final DefaultTableModel model = new DefaultTableModel(COLUMNS, 0) {
        @Override
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    };

    private List<Book> shown = new ArrayList<>();
    private Integer editingBookId = null;

    public MainForm(Connect db) {
        this.db = db;
        this.repo = new BookRepository(db);
        initComponents();
        setLocationRelativeTo(null);
        
        setSize(1050, 680);
        setMinimumSize(new java.awt.Dimension(950, 600));
        
        tblBooks.setModel(model);
        tblBooks.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        fillGenres();
        applyFilter();

    }

    private void fillGenres() {
        cmbFilter.removeAllItems();
        cmbFilter.addItem("Всички");
        try {
            for (String genre : repo.loadGenres()) {
                if (genre != null && !genre.isBlank()) {
                    cmbFilter.addItem(genre);
                }
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Грешка в базата", JOptionPane.ERROR_MESSAGE);
        }
    }

    private String selectedGenre() {
        if (cmbFilter.getSelectedIndex() <= 0) {
            return null;
        }
        return (String) cmbFilter.getSelectedItem();
    }

    private void show(List<Book> data) {
        shown = data;
        model.setRowCount(0);
        for (Book b : data) {
            model.addRow(new Object[]{
                b.getTitle(),
                b.getAuthor(),
                b.getGenre(),
                b.getPrice(),
                b.getQuantity(),
                b.getYear()
            });
            try {
                lblStatus.setText("Показани: " + model.getRowCount() + " от " + repo.count());
            } catch (SQLException ex) {
                lblStatus.setText("Показани: " + model.getRowCount());
            }
        }
    }

    private void applyFilter() {
        try {
            List<Book> fromDb = repo.loadByGenre(selectedGenre());
            show(fromDb);
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Грешка в базата", JOptionPane.ERROR_MESSAGE);
        }
    }

    private Book selectedBook() {
        int row = tblBooks.getSelectedRow();
        if (row < 0 || row >= shown.size()) {
            JOptionPane.showMessageDialog(this, "Маркирайте книга", "Грешка", JOptionPane.ERROR_MESSAGE);
            return null;
        }
        return shown.get(row);
    }

    private void clearFields() {
        txtTitle.setText("");
        txtAuthor.setText("");
        txtGenre.setText("");
        txtPrice.setText("");
        txtQuantity.setText("");
        txtYear.setText("");
        tblBooks.clearSelection();
        btnAdd.setText("Добави");
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        java.awt.GridBagConstraints gridBagConstraints;

        pnlTop = new javax.swing.JPanel();
        lblFilter = new javax.swing.JLabel();
        cmbFilter = new javax.swing.JComboBox<>();
        btnSearch = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblBooks = new javax.swing.JTable();
        pnlBottom = new javax.swing.JPanel();
        pnlForm = new javax.swing.JPanel();
        pnlLabels = new javax.swing.JPanel();
        lblAuthor = new javax.swing.JLabel();
        lblTitle = new javax.swing.JLabel();
        lblGenre = new javax.swing.JLabel();
        lblYear = new javax.swing.JLabel();
        lblPrice = new javax.swing.JLabel();
        lblQuantity = new javax.swing.JLabel();
        pnlFields = new javax.swing.JPanel();
        txtTitle = new javax.swing.JTextField();
        txtAuthor = new javax.swing.JTextField();
        txtGenre = new javax.swing.JTextField();
        txtYear = new javax.swing.JTextField();
        txtPrice = new javax.swing.JTextField();
        txtQuantity = new javax.swing.JTextField();
        pnlActions = new javax.swing.JPanel();
        btnAdd = new javax.swing.JButton();
        btnRedact = new javax.swing.JButton();
        jButton1 = new javax.swing.JButton();
        btnDelete = new javax.swing.JButton();
        pnlStatus = new javax.swing.JPanel();
        lblStatus = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Книжарница");
        setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
        setIconImages(null);
        setMinimumSize(new java.awt.Dimension(400, 260));
        setPreferredSize(new java.awt.Dimension(550, 550));
        setResizable(false);

        pnlTop.setBackground(new java.awt.Color(241, 245, 249));
        pnlTop.setBorder(javax.swing.BorderFactory.createEmptyBorder(16, 20, 12, 20));

        lblFilter.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblFilter.setText("Избери жанр:");
        pnlTop.add(lblFilter);

        cmbFilter.setPreferredSize(new java.awt.Dimension(250, 22));
        pnlTop.add(cmbFilter);

        btnSearch.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        btnSearch.setText("Търси");
        btnSearch.addActionListener(this::btnSearchActionPerformed);
        pnlTop.add(btnSearch);

        getContentPane().add(pnlTop, java.awt.BorderLayout.NORTH);

        jScrollPane1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(241, 245, 249), 20));
        jScrollPane1.setPreferredSize(new java.awt.Dimension(700, 280));
        jScrollPane1.setViewportView(tblBooks);

        getContentPane().add(jScrollPane1, java.awt.BorderLayout.CENTER);

        pnlBottom.setBackground(new java.awt.Color(241, 245, 249));
        pnlBottom.setBorder(javax.swing.BorderFactory.createEmptyBorder(16, 20, 12, 20));
        pnlBottom.setLayout(new java.awt.BorderLayout());

        pnlForm.setBackground(new java.awt.Color(241, 245, 249));
        pnlForm.setLayout(new java.awt.BorderLayout());

        pnlLabels.setBackground(new java.awt.Color(241, 245, 249));
        pnlLabels.setLayout(new java.awt.GridLayout(6, 6, 1, 6));

        lblAuthor.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblAuthor.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblAuthor.setText("Автор:");
        pnlLabels.add(lblAuthor);

        lblTitle.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblTitle.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblTitle.setText("Заглавие:");
        pnlLabels.add(lblTitle);

        lblGenre.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblGenre.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblGenre.setText("Жанр");
        pnlLabels.add(lblGenre);

        lblYear.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblYear.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblYear.setText("Година");
        pnlLabels.add(lblYear);

        lblPrice.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblPrice.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblPrice.setText("Цена:");
        pnlLabels.add(lblPrice);

        lblQuantity.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblQuantity.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblQuantity.setText("Наличност: ");
        pnlLabels.add(lblQuantity);

        pnlForm.add(pnlLabels, java.awt.BorderLayout.LINE_START);

        pnlFields.setBackground(new java.awt.Color(241, 245, 249));
        pnlFields.setLayout(new java.awt.GridBagLayout());

        txtTitle.setHorizontalAlignment(javax.swing.JTextField.LEFT);
        txtTitle.setPreferredSize(new java.awt.Dimension(250, 30));
        txtTitle.addActionListener(this::txtTitleActionPerformed);
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridy = 1;
        gridBagConstraints.insets = new java.awt.Insets(5, 5, 0, 0);
        pnlFields.add(txtTitle, gridBagConstraints);
        txtTitle.getAccessibleContext().setAccessibleName("");

        txtAuthor.setHorizontalAlignment(javax.swing.JTextField.LEFT);
        txtAuthor.setPreferredSize(new java.awt.Dimension(250, 30));
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.insets = new java.awt.Insets(5, 5, 0, 0);
        pnlFields.add(txtAuthor, gridBagConstraints);
        txtAuthor.getAccessibleContext().setAccessibleName("");

        txtGenre.setHorizontalAlignment(javax.swing.JTextField.LEFT);
        txtGenre.setPreferredSize(new java.awt.Dimension(250, 30));
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridy = 2;
        gridBagConstraints.insets = new java.awt.Insets(5, 5, 0, 0);
        pnlFields.add(txtGenre, gridBagConstraints);
        txtGenre.getAccessibleContext().setAccessibleName("");

        txtYear.setHorizontalAlignment(javax.swing.JTextField.LEFT);
        txtYear.setPreferredSize(new java.awt.Dimension(250, 30));
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridy = 3;
        gridBagConstraints.insets = new java.awt.Insets(5, 5, 0, 0);
        pnlFields.add(txtYear, gridBagConstraints);
        txtYear.getAccessibleContext().setAccessibleName("");

        txtPrice.setHorizontalAlignment(javax.swing.JTextField.LEFT);
        txtPrice.setPreferredSize(new java.awt.Dimension(250, 30));
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridy = 4;
        gridBagConstraints.insets = new java.awt.Insets(5, 5, 0, 0);
        pnlFields.add(txtPrice, gridBagConstraints);
        txtPrice.getAccessibleContext().setAccessibleName("");

        txtQuantity.setHorizontalAlignment(javax.swing.JTextField.LEFT);
        txtQuantity.setPreferredSize(new java.awt.Dimension(250, 30));
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridy = 5;
        gridBagConstraints.insets = new java.awt.Insets(5, 5, 0, 0);
        pnlFields.add(txtQuantity, gridBagConstraints);
        txtQuantity.getAccessibleContext().setAccessibleName("");

        pnlForm.add(pnlFields, java.awt.BorderLayout.CENTER);

        pnlBottom.add(pnlForm, java.awt.BorderLayout.CENTER);

        pnlActions.setBackground(new java.awt.Color(241, 245, 249));
        pnlActions.setLayout(new java.awt.GridLayout(3, 1, 0, 6));

        btnAdd.setBackground(new java.awt.Color(37, 99, 235));
        btnAdd.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnAdd.setForeground(new java.awt.Color(255, 255, 255));
        btnAdd.setIcon(new javax.swing.ImageIcon(getClass().getResource("/addIcon.png"))); // NOI18N
        btnAdd.setText("Добави");
        btnAdd.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        btnAdd.setBorderPainted(false);
        btnAdd.setDoubleBuffered(true);
        btnAdd.setFocusPainted(false);
        btnAdd.setMinimumSize(new java.awt.Dimension(132, 20));
        btnAdd.setOpaque(true);
        btnAdd.setPreferredSize(new java.awt.Dimension(150, 20));
        btnAdd.addActionListener(this::btnAddActionPerformed);
        pnlActions.add(btnAdd);

        btnRedact.setBackground(new java.awt.Color(100, 116, 139));
        btnRedact.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnRedact.setForeground(new java.awt.Color(255, 255, 255));
        btnRedact.setIcon(new javax.swing.ImageIcon(getClass().getResource("/editIcon.png"))); // NOI18N
        btnRedact.setText("Редактирай");
        btnRedact.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        btnRedact.setBorderPainted(false);
        btnRedact.setDoubleBuffered(true);
        btnRedact.setFocusPainted(false);
        btnRedact.setMinimumSize(new java.awt.Dimension(132, 20));
        btnRedact.setOpaque(true);
        btnRedact.setPreferredSize(new java.awt.Dimension(150, 20));
        btnRedact.addActionListener(this::btnRedactActionPerformed);
        pnlActions.add(btnRedact);

        jButton1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jButton1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/clearicon.png"))); // NOI18N
        jButton1.setText("Изчисти");
        jButton1.addActionListener(this::jButton1ActionPerformed);
        pnlActions.add(jButton1);

        btnDelete.setBackground(new java.awt.Color(220, 85, 85));
        btnDelete.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnDelete.setForeground(new java.awt.Color(255, 255, 255));
        btnDelete.setIcon(new javax.swing.ImageIcon(getClass().getResource("/binIcon.png"))); // NOI18N
        btnDelete.setText("Изтрий");
        btnDelete.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        btnDelete.setBorderPainted(false);
        btnDelete.setDoubleBuffered(true);
        btnDelete.setFocusPainted(false);
        btnDelete.setMinimumSize(new java.awt.Dimension(132, 20));
        btnDelete.setOpaque(true);
        btnDelete.setPreferredSize(new java.awt.Dimension(150, 20));
        btnDelete.addActionListener(this::btnDeleteActionPerformed);
        pnlActions.add(btnDelete);

        pnlBottom.add(pnlActions, java.awt.BorderLayout.EAST);

        pnlStatus.setBackground(new java.awt.Color(241, 245, 249));
        pnlStatus.setBorder(javax.swing.BorderFactory.createEmptyBorder(6, 20, 14, 20));
        pnlStatus.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.CENTER, 10, 4));

        lblStatus.setFont(new java.awt.Font("Segoe UI", 2, 12)); // NOI18N
        lblStatus.setText("Няма съобщения.");
        pnlStatus.add(lblStatus);

        pnlBottom.add(pnlStatus, java.awt.BorderLayout.SOUTH);

        getContentPane().add(pnlBottom, java.awt.BorderLayout.SOUTH);

        getAccessibleContext().setAccessibleDescription("");

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnDeleteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDeleteActionPerformed
        Book b = selectedBook();
        if (b == null) {
            return;
        }
        int answer = JOptionPane.showConfirmDialog(this, "Сигурне ли сте, че искате да изтриете?", "Потвърждение", JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);
        if (answer != JOptionPane.YES_OPTION) {
            return;
        }
        try {
            repo.delete(b.getId());
            clearFields();
            fillGenres();
            applyFilter();
            lblStatus.setText("Изтрито.");
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Грешка в базата", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btnDeleteActionPerformed

    private void btnRedactActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRedactActionPerformed
        int row = tblBooks.getSelectedRow();
        Book book = selectedBook();
        if (book == null) {
            return;
        }
        txtTitle.setText(book.getTitle());
        txtAuthor.setText(book.getAuthor());
        txtGenre.setText(book.getGenre());
        txtPrice.setText(String.valueOf(book.getPrice()));
        txtQuantity.setText(String.valueOf(book.getQuantity()));
        txtYear.setText(String.valueOf(book.getYear()));

        editingBookId = book.getId();
        btnAdd.setText("Запази");
        lblStatus.setText("Редактиране на ред " + (row + 1) + ".");
    }//GEN-LAST:event_btnRedactActionPerformed

    private void btnAddActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAddActionPerformed
        String title = txtTitle.getText().trim();
        String author = txtAuthor.getText().trim();
        String genre = txtGenre.getText().trim();
        String priceText = txtPrice.getText().trim().replace(',', '.');
        String qtyText = txtQuantity.getText().trim();
        String yearText = txtYear.getText().trim();

        if (title.isEmpty() || author.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Въведете заглавие и автор", "Невъведени данни", JOptionPane.WARNING_MESSAGE);
            return;
        }

        double price;
        int quantity;
        int year;
        try {
            price = priceText.isEmpty() ? 0.0 : Double.parseDouble(priceText);
            quantity = qtyText.isEmpty() ? 0 : Integer.parseInt(qtyText);
            year = yearText.isEmpty() ? 0 : Integer.parseInt(yearText);
        } catch (NumberFormatException ex) {
            lblStatus.setText("Невалидни стойности за цена, брой или година.");
            return;
        }

        try {
            if (editingBookId == null) {
                repo.insert(new Book(0, title, author, genre, price, quantity, year));
                lblStatus.setText("Добавено.");
            } else {
                repo.update(new Book(editingBookId, title, author, genre, price, quantity, year));
                lblStatus.setText("Редактирано.");
            }
            String previousGenre = selectedGenre();
            clearFields();
            fillGenres();
            if (previousGenre != null) {
                cmbFilter.setSelectedItem(previousGenre);
            }
            applyFilter();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Грешка в базата", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btnAddActionPerformed

    private void btnSearchActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSearchActionPerformed
        applyFilter();
    }//GEN-LAST:event_btnSearchActionPerformed

    private void txtTitleActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtTitleActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtTitleActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        clearFields();
        lblStatus.setText("Полетата са изчистени.");
    }//GEN-LAST:event_jButton1ActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {

        FlatLightLaf.setup();
        Path file = Path.of("database.db");
        if (!Files.exists(file)) {
            JOptionPane.showMessageDialog(null,
                    "Няма файл с база:\n" + file.toAbsolutePath(),
                    "Грешка при стартиране", JOptionPane.ERROR_MESSAGE);
            return;
        }
        Connect db;
        try {
            db = new Connect();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null,
                    "Няма връзка с базата.\n" + ex.getMessage(),
                    "Грешка при стартиране", JOptionPane.ERROR_MESSAGE);
            return;
        }
        Runtime.getRuntime().addShutdownHook(new Thread(() -> db.close()));
        new MainForm(db).setVisible(true);
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAdd;
    private javax.swing.JButton btnDelete;
    private javax.swing.JButton btnRedact;
    private javax.swing.JButton btnSearch;
    private javax.swing.JComboBox<String> cmbFilter;
    private javax.swing.JButton jButton1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblAuthor;
    private javax.swing.JLabel lblFilter;
    private javax.swing.JLabel lblGenre;
    private javax.swing.JLabel lblPrice;
    private javax.swing.JLabel lblQuantity;
    private javax.swing.JLabel lblStatus;
    private javax.swing.JLabel lblTitle;
    private javax.swing.JLabel lblYear;
    private javax.swing.JPanel pnlActions;
    private javax.swing.JPanel pnlBottom;
    private javax.swing.JPanel pnlFields;
    private javax.swing.JPanel pnlForm;
    private javax.swing.JPanel pnlLabels;
    private javax.swing.JPanel pnlStatus;
    private javax.swing.JPanel pnlTop;
    private javax.swing.JTable tblBooks;
    private javax.swing.JTextField txtAuthor;
    private javax.swing.JTextField txtGenre;
    private javax.swing.JTextField txtPrice;
    private javax.swing.JTextField txtQuantity;
    private javax.swing.JTextField txtTitle;
    private javax.swing.JTextField txtYear;
    // End of variables declaration//GEN-END:variables
}
