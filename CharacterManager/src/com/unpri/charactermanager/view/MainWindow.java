package com.unpri.charactermanager.view;

import com.unpri.charactermanager.model.Character;
import com.unpri.charactermanager.model.CharacterManager;
import com.unpri.charactermanager.model.CharacterType;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class MainWindow extends JFrame {

    private final CharacterManager manager;

    private JPanel characterListPanel;
    private JLabel characterCountLabel;
    private JLabel averageLevelLabel;

    public MainWindow() {

        manager = new CharacterManager();

        initializeWindow();
        initializeComponents();
        addSampleCharacters();

        refreshList();
    }

    private void initializeWindow() {

        setTitle("Character Manager v0.6");

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setMinimumSize(new Dimension(750, 600));

        setSize(950, 700);

        setLocationRelativeTo(null);

        getContentPane().setBackground(AppTheme.BACKGROUND);
    }

    private void initializeComponents() {

        setLayout(new BorderLayout(15, 15));

        JPanel mainPanel = new JPanel(new BorderLayout(15, 15));

        mainPanel.setBackground(AppTheme.BACKGROUND);

        mainPanel.setBorder(
                new EmptyBorder(20, 20, 20, 20)
        );

        // NORTH: Header
        JPanel header = createHeader();

        mainPanel.add(header, BorderLayout.NORTH);

        // WEST: Form
        CharacterFormPanel formPanel =
                new CharacterFormPanel(manager, this::refreshList);

        mainPanel.add(formPanel, BorderLayout.WEST);

        // CENTER: Character list
        characterListPanel = new JPanel();

        characterListPanel.setLayout(
                new BoxLayout(characterListPanel, BoxLayout.Y_AXIS)
        );

        characterListPanel.setBackground(AppTheme.BACKGROUND);

        JScrollPane scrollPane =
                new JScrollPane(characterListPanel);

        scrollPane.setPreferredSize(new Dimension(480, 400));

        scrollPane.setBorder(null);

        scrollPane.getViewport().setBackground(AppTheme.BACKGROUND);

        mainPanel.add(scrollPane, BorderLayout.CENTER);

        // SOUTH: Status
        JPanel status = createStatusPanel();

        mainPanel.add(status, BorderLayout.SOUTH);

        add(mainPanel, BorderLayout.CENTER);
    }

    private JPanel createHeader() {

        JPanel panel = new JPanel(new BorderLayout());

        panel.setBackground(AppTheme.BACKGROUND);

        JLabel title = new JLabel("CHARACTER MANAGER");

        title.setFont(AppTheme.TITLE_FONT);

        title.setForeground(AppTheme.TEXT);

        characterCountLabel = new JLabel("0 karakter");

        characterCountLabel.setFont(AppTheme.BOLD_FONT);

        characterCountLabel.setForeground(AppTheme.MAGE);

        panel.add(title, BorderLayout.WEST);

        panel.add(characterCountLabel, BorderLayout.EAST);

        return panel;
    }

    private JPanel createStatusPanel() {

        JPanel panel = new JPanel(new FlowLayout(FlowLayout.LEFT));

        panel.setBackground(AppTheme.BG_STATUS);

        averageLevelLabel = new JLabel("Average Level: 0.00");

        averageLevelLabel.setFont(AppTheme.NORMAL_FONT);

        averageLevelLabel.setForeground(AppTheme.TEXT_MUTED);

        JLabel version = new JLabel("TP14 - v0.6");

        version.setForeground(AppTheme.TEXT_MUTED);

        version.setFont(AppTheme.NORMAL_FONT);

        panel.add(averageLevelLabel);

        panel.add(new JLabel("     "));

        panel.add(version);

        return panel;
    }

    private void addSampleCharacters() {

        manager.addCharacter(
                new Character("Arjuna", CharacterType.WARRIOR, 5)
        );

        manager.addCharacter(
                new Character("Merlin", CharacterType.MAGE, 3)
        );

        manager.addCharacter(
                new Character("Athena", CharacterType.ARCHER, 4)
        );

        manager.addCharacter(
                new Character("Aurora", CharacterType.HEALER, 2)
        );
    }

    public void refreshList() {

        characterListPanel.removeAll();

        for (Character character : manager.getAllCharacters()) {

            JPanel card = createCharacterCard(character);

            characterListPanel.add(card);

            characterListPanel.add(Box.createVerticalStrut(10));
        }

        characterCountLabel.setText(
                manager.getTotalCharacters() + " karakter"
        );

        averageLevelLabel.setText(
                String.format(
                        "Average Level: %.2f",
                        manager.getAverageLevel()
                )
        );

        characterListPanel.revalidate();

        characterListPanel.repaint();
    }

    private JPanel createCharacterCard(Character character) {

        JPanel card = new JPanel(new BorderLayout(10, 5));

        card.setBackground(AppTheme.SURFACE);

        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(
                        0, 4, 0, 0,
                        AppTheme.colorFor(character.getType())
                ),
                new EmptyBorder(12, 12, 12, 12)
        ));

        card.setMaximumSize(new Dimension(Integer.MAX_VALUE, 110));

        JPanel information = new JPanel();

        information.setLayout(
                new BoxLayout(information, BoxLayout.Y_AXIS)
        );

        information.setBackground(AppTheme.SURFACE);

        JLabel name = new JLabel(character.getName());

        name.setForeground(AppTheme.TEXT);

        name.setFont(
                character.getLevel() >= 5
                        ? AppTheme.BOLD_FONT
                        : AppTheme.NORMAL_FONT
        );

        JLabel role = new JLabel(
                character.getType().toString()
        );

        role.setForeground(
                AppTheme.colorFor(character.getType())
        );

        role.setFont(AppTheme.SUBTITLE_FONT);

        JLabel level = new JLabel(
                "Level: " + character.getLevel()
        );

        level.setForeground(AppTheme.TEXT_MUTED);

        level.setFont(AppTheme.NORMAL_FONT);

        information.add(name);

        information.add(role);

        information.add(level);

        JPanel stats = new JPanel();

        stats.setLayout(
                new BoxLayout(stats, BoxLayout.Y_AXIS)
        );

        stats.setBackground(AppTheme.SURFACE);

        JLabel hp = new JLabel(
                "HP: " + character.getHitPoints()
        );

        JLabel attack = new JLabel(
                "ATK: " + character.getAttack()
        );

        JLabel mana = new JLabel(
                "MANA: " + character.getMana()
        );

        hp.setForeground(AppTheme.TEXT);

        attack.setForeground(AppTheme.TEXT);

        mana.setForeground(AppTheme.TEXT);

        stats.add(hp);

        stats.add(attack);

        stats.add(mana);

        card.add(information, BorderLayout.CENTER);

        card.add(stats, BorderLayout.EAST);

        return card;
    }
}