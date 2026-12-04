package com.unpri.charactermanager.view;

import com.unpri.charactermanager.model.Character;
import com.unpri.charactermanager.model.CharacterManager;
import com.unpri.charactermanager.model.CharacterType;

import javax.swing.*;
import javax.swing.border.Border;
import java.awt.*;
import java.text.ParseException;

public class CharacterFormPanel extends JPanel {

    private final CharacterManager manager;
    private final Runnable onCharacterAdded;

    private JTextField nameField;
    private JComboBox<CharacterType> roleCombo;
    private JSpinner levelSpinner;

    private JLabel errorLabel;
    private JLabel successLabel;

    private Border originalNameBorder;
    private Border originalRoleBorder;
    private Border originalLevelBorder;

    public CharacterFormPanel(
            CharacterManager manager,
            Runnable onCharacterAdded) {

        this.manager = manager;
        this.onCharacterAdded = onCharacterAdded;

        initializeComponents();
        buildLayout();
        registerEvents();
    }

    private void initializeComponents() {

        nameField = new JTextField(18);

        roleCombo = new JComboBox<>(CharacterType.values());

        levelSpinner = new JSpinner(
                new SpinnerNumberModel(1, 1, 99, 1)
        );

        errorLabel = new JLabel(" ");
        successLabel = new JLabel(" ");

        originalNameBorder = nameField.getBorder();
        originalRoleBorder = roleCombo.getBorder();
        originalLevelBorder = levelSpinner.getBorder();

        errorLabel.setForeground(AppTheme.ERROR);
        successLabel.setForeground(AppTheme.SUCCESS);

        errorLabel.setFont(AppTheme.SUBTITLE_FONT);
        successLabel.setFont(AppTheme.SUBTITLE_FONT);
    }

    private void buildLayout() {

        setLayout(new GridBagLayout());
        setBackground(AppTheme.SURFACE);

        setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(AppTheme.ACCENT),
                BorderFactory.createEmptyBorder(15, 15, 15, 15)
        ));

        GridBagConstraints gbc = new GridBagConstraints();

        gbc.insets = new Insets(6, 6, 6, 6);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel title = new JLabel("ADD NEW CHARACTER");
        title.setFont(AppTheme.BOLD_FONT);
        title.setForeground(AppTheme.TEXT);

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        add(title, gbc);

        gbc.gridwidth = 1;

        addField("Character Name", nameField, gbc, 1);

        addField("Character Role", roleCombo, gbc, 2);

        addField("Character Level", levelSpinner, gbc, 3);

        JButton addButton = new JButton("ADD CHARACTER");

        addButton.setBackground(AppTheme.ACCENT);
        addButton.setForeground(Color.WHITE);
        addButton.setFont(AppTheme.BOLD_FONT);
        addButton.setFocusPainted(false);

        gbc.gridx = 0;
        gbc.gridy = 4;
        gbc.gridwidth = 2;

        add(addButton, gbc);

        gbc.gridy = 5;
        add(errorLabel, gbc);

        gbc.gridy = 6;
        add(successLabel, gbc);

        addButton.addActionListener(e -> submitCharacter());
    }

    private void addField(
            String labelText,
            JComponent component,
            GridBagConstraints gbc,
            int row) {

        JLabel label = new JLabel(labelText);

        label.setForeground(AppTheme.TEXT);
        label.setFont(AppTheme.NORMAL_FONT);

        gbc.gridx = 0;
        gbc.gridy = row;
        gbc.weightx = 0.4;

        add(label, gbc);

        gbc.gridx = 1;
        gbc.weightx = 0.6;

        add(component, gbc);
    }

    private void registerEvents() {

        nameField.addActionListener(e -> submitCharacter());

        roleCombo.addActionListener(e -> clearMessages());
    }

    // Validasi nama hanya mengembalikan pesan.
    // Method ini tidak mengubah komponen Swing.

    private String validateName(String name) {

        // 1. Kelengkapan
        if (name.isEmpty()) {
            return "Nama karakter wajib diisi.";
        }

        // 2. Panjang
        if (name.length() > 20) {
            return "Nama maksimal 20 karakter.";
        }

        // 3. Format
        if (!name.matches("[\\p{L}]+(?:[ '-][\\p{L}]+)*")) {
            return "Nama hanya boleh berisi huruf, spasi tunggal, tanda hubung, atau apostrof.";
        }

        // Aturan tambahan pilihan: tidak boleh spasi ganda
        if (name.contains("  ")) {
            return "Nama tidak boleh mengandung spasi ganda.";
        }

        // 4. Keunikan
        if (manager.isNameTaken(name)) {
            return "Nama karakter sudah digunakan.";
        }

        return null;
    }

    private void submitCharacter() {

        clearMessages();

        // Membersihkan input
        String name = nameField.getText().trim();

        // Validasi nama
        String nameError = validateName(name);

        if (nameError != null) {
            showError(nameError, nameField);
            return;
        }

        // Membaca role
        CharacterType selectedType =
                (CharacterType) roleCombo.getSelectedItem();

        if (selectedType == null) {
            showError("Silakan pilih role karakter.", roleCombo);
            return;
        }

        // Membaca spinner setelah commitEdit()
        int level;

        try {

            levelSpinner.commitEdit();

            level = ((Number) levelSpinner.getValue()).intValue();

        } catch (ParseException | IllegalArgumentException ex) {

            showError(
                    "Level harus berupa angka antara 1 sampai 99.",
                    levelSpinner
            );

            return;
        }

        try {

            // Membuat karakter
            Character character =
                    new Character(name, selectedType, level);

            // Menambahkan ke manager
            manager.addCharacter(character);

            successLabel.setText(
                    "Karakter " + name + " berhasil ditambahkan!"
            );

            nameField.setText("");

            roleCombo.setSelectedIndex(0);

            levelSpinner.setValue(1);

            restoreBorders();

            nameField.requestFocusInWindow();

            // Memperbarui daftar karakter
            onCharacterAdded.run();

        } catch (IllegalArgumentException ex) {

            // Pesan langsung berasal dari Model
            showError(ex.getMessage(), nameField);
        }
    }

    private void showError(String message, JComponent component) {

        errorLabel.setText(message);
        errorLabel.setForeground(AppTheme.ERROR);

        restoreBorders();

        component.setBorder(
                BorderFactory.createLineBorder(AppTheme.ERROR, 2)
        );

        component.requestFocusInWindow();
    }

    private void restoreBorders() {

        nameField.setBorder(originalNameBorder);
        roleCombo.setBorder(originalRoleBorder);
        levelSpinner.setBorder(originalLevelBorder);
    }

    private void clearMessages() {

        errorLabel.setText(" ");
        successLabel.setText(" ");

        restoreBorders();
    }
}
