package com.wallet.ui;

import javax.swing.*;
import java.awt.*;

/**
 * Factory pour créer des icônes simples compatibles avec tous les systèmes
 */
public final class IconFactory {
    private IconFactory() {}
    
    /**
     * Crée une icône de carte de crédit
     */
    public static Icon createCardIcon(int size, Color color) {
        return new Icon() {
            @Override
            public void paintIcon(Component c, Graphics g, int x, int y) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                // Rectangle de la carte
                g2.setColor(color);
                g2.fillRoundRect(x, y + 2, size - 2, size - 6, 3, 3);
                
                // Bande magnétique
                g2.setColor(color.darker());
                g2.fillRect(x, y + 4, size - 2, 3);
                
                g2.dispose();
            }
            
            @Override
            public int getIconWidth() { return size; }
            
            @Override
            public int getIconHeight() { return size; }
        };
    }
    
    /**
     * Crée une icône de rafraîchissement (flèche circulaire)
     */
    public static Icon createRefreshIcon(int size, Color color) {
        return new Icon() {
            @Override
            public void paintIcon(Component c, Graphics g, int x, int y) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(color);
                g2.setStroke(new BasicStroke(2f));
                
                int center = size / 2;
                int radius = size / 3;
                
                // Arc circulaire
                g2.drawArc(x + center - radius, y + center - radius, 
                          radius * 2, radius * 2, 45, 270);
                
                // Flèche
                int arrowX = x + center + radius - 2;
                int arrowY = y + center - radius + 2;
                g2.fillPolygon(
                    new int[]{arrowX, arrowX + 4, arrowX},
                    new int[]{arrowY - 3, arrowY, arrowY + 3},
                    3
                );
                
                g2.dispose();
            }
            
            @Override
            public int getIconWidth() { return size; }
            
            @Override
            public int getIconHeight() { return size; }
        };
    }
    
    /**
     * Crée une icône de pièces/argent
     */
    public static Icon createMoneyIcon(int size, Color color) {
        return new Icon() {
            @Override
            public void paintIcon(Component c, Graphics g, int x, int y) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                // Première pièce
                g2.setColor(color);
                g2.fillOval(x + 2, y + 4, size / 2, size / 2);
                g2.setColor(color.darker());
                g2.setStroke(new BasicStroke(1.5f));
                g2.drawOval(x + 2, y + 4, size / 2, size / 2);
                
                // Deuxième pièce décalée
                g2.setColor(color.brighter());
                g2.fillOval(x + size / 3, y + 2, size / 2, size / 2);
                g2.setColor(color.darker());
                g2.drawOval(x + size / 3, y + 2, size / 2, size / 2);
                
                g2.dispose();
            }
            
            @Override
            public int getIconWidth() { return size; }
            
            @Override
            public int getIconHeight() { return size; }
        };
    }
    
    /**
     * Crée une icône de plus (+) pour crédit
     */
    public static Icon createPlusIcon(int size, Color color) {
        return new Icon() {
            @Override
            public void paintIcon(Component c, Graphics g, int x, int y) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(color);
                g2.setStroke(new BasicStroke(2.5f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
                
                int center = size / 2;
                int length = size / 2;
                
                // Ligne verticale
                g2.drawLine(x + center, y + center - length, x + center, y + center + length);
                // Ligne horizontale
                g2.drawLine(x + center - length, y + center, x + center + length, y + center);
                
                g2.dispose();
            }
            
            @Override
            public int getIconWidth() { return size; }
            
            @Override
            public int getIconHeight() { return size; }
        };
    }
    
    /**
     * Crée une icône de moins (-) pour débit
     */
    public static Icon createMinusIcon(int size, Color color) {
        return new Icon() {
            @Override
            public void paintIcon(Component c, Graphics g, int x, int y) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(color);
                g2.setStroke(new BasicStroke(2.5f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
                
                int center = size / 2;
                int length = size / 2;
                
                // Ligne horizontale
                g2.drawLine(x + center - length, y + center, x + center + length, y + center);
                
                g2.dispose();
            }
            
            @Override
            public int getIconWidth() { return size; }
            
            @Override
            public int getIconHeight() { return size; }
        };
    }
}