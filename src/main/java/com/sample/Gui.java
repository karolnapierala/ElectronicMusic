package com.sample;

import java.awt.Font;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.ButtonGroup;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JRadioButton;

public class Gui {
    private final ResourceCatalog catalog;

    public Gui(ResourceCatalog catalog) {
        this.catalog = catalog;
    }

    public String ask(String albumKey, String promptKey, List<String> optionKeys) {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

        if (albumKey != null) {
            JLabel title = new JLabel(catalog.album(albumKey));
            title.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 15));
            panel.add(title);
            panel.add(Box.createVerticalStrut(10));
        }

        JLabel question = new JLabel(wrapHtml(catalog.prompt(promptKey)));
        panel.add(question);
        panel.add(Box.createVerticalStrut(8));

        ButtonGroup group = new ButtonGroup();
        Map<JRadioButton, String> buttons = new LinkedHashMap<>();

        for (String key : optionKeys) {
            JRadioButton rb = new JRadioButton(wrapHtml(catalog.option(key)));
            group.add(rb);
            buttons.put(rb, key);
            panel.add(rb);
        }

        if (!buttons.isEmpty()) {
            buttons.keySet().iterator().next().setSelected(true);
        }

        Object[] actions = {"Next", "Cancel"};
        int choice = JOptionPane.showOptionDialog(
                null,
                panel,
                "Electronic Music",
                JOptionPane.OK_CANCEL_OPTION,
                JOptionPane.PLAIN_MESSAGE,
                null,
                actions,
                actions[0]
        );

        if (choice != 0) {
            System.exit(0);
        }

        for (Map.Entry<JRadioButton, String> entry : buttons.entrySet()) {
            if (entry.getKey().isSelected()) {
                return entry.getValue();
            }
        }

        System.exit(0);
        return null;
    }

    public void showResult(String headerKey, String albumKey, List<String> visitedKeys) {
        StringBuilder sb = new StringBuilder();
        sb.append(catalog.prompt(headerKey)).append("\n\n");
        sb.append(catalog.album(albumKey)).append("\n\n");

        if (visitedKeys != null && !visitedKeys.isEmpty()) {
            sb.append("Path:\n");
            for (int i = 0; i < visitedKeys.size(); i++) {
                sb.append(i + 1).append(". ").append(catalog.album(visitedKeys.get(i))).append("\n");
            }
        }

        JOptionPane.showMessageDialog(null, sb.toString(), "Results", JOptionPane.INFORMATION_MESSAGE);
    }

    private String wrapHtml(String text) {
        String escaped = text.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;");
        return "<html><body style='width: 440px'>" + escaped + "</body></html>";
    }
}