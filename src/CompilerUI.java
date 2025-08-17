import javax.swing.*;
import javax.swing.text.*;
import java.awt.*;
import java.awt.event.*;

public class CompilerUI extends JFrame {
    private JTextArea inputArea;
    private JTextPane outputArea;
    private JComboBox<String> optionBox;
    private JButton runButton;
    private JPanel controlPanel;

    private Timer slideTimer;
    private int controlPanelTargetX;

    private float outputAlpha = 1f;
    private Timer fadeTimer;
    private boolean fadingOut = true;

    public CompilerUI() {
        setTitle("🎯 Compiler Design Tool");
        setSize(800, 600);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null);
        getContentPane().setBackground(new Color(245, 245, 255));

        // Input Area
        inputArea = new JTextArea(10, 50);
        inputArea.setFont(new Font("Consolas", Font.PLAIN, 16));
        inputArea.setLineWrap(true);
        inputArea.setWrapStyleWord(true);
        JScrollPane inputScroll = new JScrollPane(inputArea);
        inputScroll.setBorder(BorderFactory.createTitledBorder("🔤 Input Area"));
        inputScroll.setBounds(10, 10, 760, 180);

        // Output Area with fade effect
        outputArea = new JTextPane() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2d = (Graphics2D) g.create();
                g2d.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, outputAlpha));
                super.paintComponent(g2d);
                g2d.dispose();
            }
        };
        outputArea.setFont(new Font("Consolas", Font.BOLD, 16));
        outputArea.setEditable(false);
        JScrollPane outputScroll = new JScrollPane(outputArea);
        outputScroll.setBorder(BorderFactory.createTitledBorder("📤 Output Area"));
        outputScroll.setBounds(10, 370, 760, 180);

        // Options array
        String[] options = {
                "1. Length of String",
                "2. Check C Keyword",
                "3. Count Identifiers",
                "4. Vowels, Consonants, Digits, etc.",
                "5. Tokenization & Character Classification",
                "6. Identify Comments",
                "7. Validate Expression (CFG)",
                "8. Identify Articles",
                "9. Match Words by Length",
                "10. Match Alphanumeric Strings",
                "11. Count Whitespaces",
                "12. Remove Whitespaces",
                "13. Char Classifier",
                "14. Expression Structure Validation",
                "15. Count Lines",
                "16. Remove Comments",
                "17. Check Balanced Parentheses",
                "18. Count Digits",
                "19. Email Validator"
        };
        optionBox = new JComboBox<>(options);
        optionBox.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        optionBox.setMaximumRowCount(10);
        optionBox.setToolTipText("🧠 Choose the task to perform");

        // Set custom colorful renderer for JComboBox
        optionBox.setRenderer(new ColorfulOptionRenderer());

        // Run Button with hover animation
        runButton = new JButton("🚀 Run");
        runButton.setFont(new Font("Segoe UI", Font.BOLD, 16));
        runButton.setBackground(new Color(0, 153, 255));
        runButton.setForeground(Color.WHITE);
        runButton.setFocusPainted(false);
        runButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        addRunButtonHoverAnimation();

        runButton.addActionListener(e -> fadeOutThenUpdateOutput());

        // Control panel with colored background
        controlPanel = new ColorfulPanel();
        controlPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 20, 20));
        controlPanel.add(optionBox);
        controlPanel.add(runButton);
        controlPanel.setBounds(-400, 210, 760, 140);

        add(inputScroll);
        add(controlPanel);
        add(outputScroll);

        addComponentListener(new ComponentAdapter() {
            public void componentResized(ComponentEvent e) {
                inputScroll.setBounds(10, 10, getWidth() - 40, 180);
                controlPanel.setBounds(controlPanel.getX(), 210, getWidth() - 40, 140);
                outputScroll.setBounds(10, 370, getWidth() - 40, 180);
            }
        });

        setVisible(true);
        startSlideInAnimation();
    }

    private void addRunButtonHoverAnimation() {
        runButton.addMouseListener(new MouseAdapter() {
            private final float scaleFactor = 1.1f;
            private Timer animTimer;
            private float scale = 1.0f;
            private boolean scalingUp = false;

            @Override
            public void mouseEntered(MouseEvent e) {
                scalingUp = true;
                startScaleAnimation();
            }

            @Override
            public void mouseExited(MouseEvent e) {
                scalingUp = false;
                startScaleAnimation();
            }

            private void startScaleAnimation() {
                if (animTimer != null && animTimer.isRunning()) animTimer.stop();

                animTimer = new Timer(10, ev -> {
                    if (scalingUp) {
                        scale += 0.015f; // slower increments for smoothness
                        if (scale >= scaleFactor) {
                            scale = scaleFactor;
                            animTimer.stop();
                        }
                    } else {
                        scale -= 0.015f;
                        if (scale <= 1.0f) {
                            scale = 1.0f;
                            animTimer.stop();
                        }
                    }
                    runButton.setFont(runButton.getFont().deriveFont(16f * scale));
                    runButton.revalidate();
                    runButton.repaint();
                });
                animTimer.start();
            }
        });
    }

    private void startSlideInAnimation() {
        controlPanelTargetX = 20;
        slideTimer = new Timer(10, null);
        slideTimer.addActionListener(e -> {
            int x = controlPanel.getX();
            if (x < controlPanelTargetX) {
                controlPanel.setLocation(Math.min(x + 10, controlPanelTargetX), controlPanel.getY());
            } else {
                slideTimer.stop();
            }
        });
        slideTimer.start();
    }

    private void fadeOutThenUpdateOutput() {
        if (fadeTimer != null && fadeTimer.isRunning()) return;

        // Disable controls during animation
        optionBox.setEnabled(false);
        runButton.setEnabled(false);

        // Hide combo popup if visible
        if (optionBox.isPopupVisible()) {
            optionBox.hidePopup();
        }

        // Move focus away to avoid UI glitches
        this.requestFocusInWindow();

        fadingOut = true;
        fadeTimer = new Timer(25, null);
        fadeTimer.addActionListener(e -> {
            if (fadingOut) {
                outputAlpha -= 0.05f;
                if (outputAlpha <= 0f) {
                    outputAlpha = 0f;
                    fadingOut = false;

                    // Update output text immediately
                    String input = inputArea.getText();
                    int selected = optionBox.getSelectedIndex();
                    String result = Handler.handleOption(selected, input);
                    setColoredOutput(result);
                }
            } else {
                outputAlpha += 0.05f;
                if (outputAlpha >= 1f) {
                    outputAlpha = 1f;
                    fadeTimer.stop();

                    // Re-enable controls after fade-in complete
                    optionBox.setEnabled(true);
                    runButton.setEnabled(true);
                }
            }
            outputArea.repaint();
        });
        fadeTimer.start();
    }


    private void setColoredOutput(String text) {
        StyledDocument doc = outputArea.getStyledDocument();

        // Clear content once outside EDT repaint for smoothness
        try {
            doc.remove(0, doc.getLength());
        } catch (BadLocationException e) {
            e.printStackTrace();
        }

        SimpleAttributeSet normal = new SimpleAttributeSet();
        StyleConstants.setForeground(normal, new Color(0, 102, 51));
        StyleConstants.setFontFamily(normal, "Consolas");
        StyleConstants.setFontSize(normal, 16);

        SimpleAttributeSet keyword = new SimpleAttributeSet();
        StyleConstants.setForeground(keyword, new Color(0, 102, 204));
        StyleConstants.setBold(keyword, true);

        SimpleAttributeSet number = new SimpleAttributeSet();
        StyleConstants.setForeground(number, new Color(204, 0, 102));
        StyleConstants.setBold(number, true);

        // Insert all lines at once for smoothness
        SwingUtilities.invokeLater(() -> {
            try {
                String[] lines = text.split("\n");
                for (String line : lines) {
                    if (line.trim().matches("^\\d.*")) {
                        doc.insertString(doc.getLength(), line + "\n", number);
                    } else if (line.contains("Length") || line.contains("Option")) {
                        doc.insertString(doc.getLength(), line + "\n", keyword);
                    } else {
                        doc.insertString(doc.getLength(), line + "\n", normal);
                    }
                }
            } catch (BadLocationException e) {
                e.printStackTrace();
                outputArea.setText(text);
            }
        });
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(CompilerUI::new);
    }

    // Custom colorful renderer for JComboBox options
    private static class ColorfulOptionRenderer extends DefaultListCellRenderer {
        private static final Color[] COLORS = {
                new Color(0, 102, 204),
                new Color(204, 0, 102),
                new Color(0, 153, 51),
                new Color(255, 140, 0),
                new Color(153, 0, 153),
                new Color(0, 102, 102),
                new Color(204, 102, 0),
                new Color(102, 0, 204),
                new Color(0, 153, 204),
                new Color(204, 0, 0),
                new Color(0, 51, 102),
                new Color(102, 102, 0),
                new Color(153, 0, 0),
                new Color(0, 102, 51),
                new Color(255, 69, 0),
                new Color(102, 0, 51),
                new Color(0, 153, 102),
                new Color(102, 51, 0),
                new Color(51, 51, 153)
        };

        @Override
        public Component getListCellRendererComponent(JList<?> list, Object value, int index,
                                                      boolean isSelected, boolean cellHasFocus) {
            JLabel label = (JLabel) super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);

            if (index >= 0 && index < COLORS.length) {
                label.setForeground(COLORS[index]);
            } else {
                label.setForeground(Color.BLACK);
            }

            if (isSelected) {
                label.setBackground(new Color(200, 220, 255));
                label.setOpaque(true);
            } else {
                label.setOpaque(false);
            }
            return label;
        }
    }

    // Custom JPanel with gradient background for the control panel
    private static class ColorfulPanel extends JPanel {
        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2d = (Graphics2D) g.create();
            int w = getWidth();
            int h = getHeight();

            GradientPaint gp = new GradientPaint(0, 0, new Color(200, 220, 255),
                    0, h, new Color(150, 180, 255));
            g2d.setPaint(gp);
            g2d.fillRoundRect(0, 0, w, h, 20, 20);

            g2d.setColor(new Color(100, 120, 200));
            g2d.setStroke(new BasicStroke(3));
            g2d.drawRoundRect(1, 1, w - 2, h - 2, 20, 20);

            g2d.dispose();
        }
    }
}
