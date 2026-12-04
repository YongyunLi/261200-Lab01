import java.awt.Color;
import java.util.Random;

public class Main {
    public static void main(String[] args) {
        Turtle.zoom(-300, -300, 300, 300);
        Turtle painter = new Turtle();
        painter.hide();
        painter.speed(0);
        painter.up();
        Random random = new Random(2026);
        int horizonY = -60;

        painter.width(4);
        for (int y = 300; y >= horizonY; y -= 3) {
            double fade = (300.0 - y) / (300 - horizonY);
            painter.penColor(new Color((int) (12 + 60 * fade), (int) (16 + 30 * fade), (int) (48 + 50 * fade)));
            painter.setPosition(-300, y);
            painter.down();
            painter.setPosition(300, y);
            painter.up();
        }

        for (int star = 0; star < 90; star++) {
            double starX = -300 + random.nextDouble() * 600;
            double starY = 20 + random.nextDouble() * 280;
            painter.setPosition(starX, starY);
            if (star % 7 == 0) {
                painter.dot(new Color(255, 250, 220), 4);
                painter.penColor(new Color(255, 250, 220, 150));
                painter.width(1);
                painter.setPosition(starX - 5, starY);
                painter.down();
                painter.setPosition(starX + 5, starY);
                painter.up();
                painter.setPosition(starX, starY - 5);
                painter.down();
                painter.setPosition(starX, starY + 5);
                painter.up();
            } else {
                painter.dot(new Color(220, 225, 255, 180), 1.5 + random.nextDouble() * 1.5);
            }
        }

        double moonX = 170;
        double moonY = 200;
        painter.setPosition(moonX, moonY);
        for (int ring = 6; ring >= 1; ring--) {
            painter.dot(new Color(255, 240, 180, 18), 90 + ring * 22);
        }
        painter.dot(new Color(252, 244, 205), 90);
        painter.setPosition(moonX - 15, moonY + 12);
        painter.dot(new Color(232, 222, 182), 18);
        painter.setPosition(moonX + 18, moonY - 8);
        painter.dot(new Color(234, 224, 186), 14);
        painter.setPosition(moonX - 5, moonY - 22);
        painter.dot(new Color(236, 226, 188), 10);

        painter.penColor(new Color(28, 22, 52));
        painter.width(4);
        double peakX = 0;
        double peakHeight = 0;
        for (int x = -300; x <= 300; x += 3) {
            double hillHeight = 70 + 45 * Math.cos((x + 120) / 95.0) + 12 * Math.sin(x / 23.0);
            if (hillHeight > peakHeight) {
                peakHeight = hillHeight;
                peakX = x;
            }
            painter.setPosition(x, horizonY);
            painter.down();
            painter.setPosition(x, horizonY + hillHeight);
            painter.up();
        }

        double chediBaseY = horizonY + peakHeight - 2;
        painter.setPosition(peakX, chediBaseY + 10);
        painter.dot(new Color(255, 200, 90, 50), 26);
        painter.penColor(new Color(235, 185, 70));
        painter.width(2);
        for (int level = 0; level < 12; level++) {
            double halfWidth = 7 - level * 0.55;
            painter.setPosition(peakX - halfWidth, chediBaseY + level * 2);
            painter.down();
            painter.setPosition(peakX + halfWidth, chediBaseY + level * 2);
            painter.up();
        }
        painter.width(1);
        painter.setPosition(peakX, chediBaseY + 22);
        painter.down();
        painter.setPosition(peakX, chediBaseY + 30);
        painter.up();

        painter.width(4);
        for (int y = horizonY; y >= -300; y -= 3) {
            double depth = (horizonY - y) / (double) (horizonY + 300);
            painter.penColor(new Color((int) (40 - 25 * depth), (int) (40 - 22 * depth), (int) (90 - 45 * depth)));
            painter.setPosition(-300, y);
            painter.down();
            painter.setPosition(300, y);
            painter.up();
        }

        painter.width(2);
        for (int wave = 0; wave < 30; wave++) {
            double waveY = horizonY - 6 - wave * 7;
            double halfWidth = 38 - wave * 0.7 + random.nextDouble() * 12;
            double shift = random.nextDouble() * 10 - 5;
            painter.penColor(new Color(250, 235, 170, 170 - wave * 5));
            painter.setPosition(moonX - halfWidth + shift, waveY);
            painter.down();
            painter.setPosition(moonX + halfWidth + shift, waveY);
            painter.up();
        }

        for (int i = 0; i < 45; i++) {
            double dotX = -290 + random.nextDouble() * 580;
            double dotY = 120 + random.nextDouble() * 170;
            if (Math.hypot(dotX - moonX, dotY - moonY) < 75) {
                continue;
            }
            painter.setPosition(dotX, dotY);
            painter.dot(new Color(255, 160, 60, 70), 9);
            painter.dot(new Color(255, 200, 110), 2.5 + random.nextDouble() * 1.5);
        }

        for (int i = 0; i < 16; i++) {
            double lanternX = -270 + random.nextDouble() * 540;
            double lanternY = -20 + random.nextDouble() * 260;
            if (Math.hypot(lanternX - moonX, lanternY - moonY) < 85) {
                continue;
            }
            double size = 1.15 - (lanternY + 20) / 260.0 * 0.6;
            double bodyHeight = 26 * size;
            double topWidth = 20 * size;
            double bottomWidth = 13 * size;
            painter.setPosition(lanternX, lanternY + bodyHeight / 2);
            painter.dot(new Color(255, 150, 50, 35), bodyHeight * 1.7);
            painter.width(2);
            for (double row = 0; row <= bodyHeight; row += 1.5) {
                double part = row / bodyHeight;
                double halfWidth = (bottomWidth + (topWidth - bottomWidth) * part) / 2;
                painter.penColor(new Color(255, (int) (215 - 95 * part), (int) (90 - 60 * part)));
                painter.setPosition(lanternX - halfWidth, lanternY + row);
                painter.down();
                painter.setPosition(lanternX + halfWidth, lanternY + row);
                painter.up();
            }
            painter.setPosition(lanternX, lanternY - 2 * size);
            painter.dot(new Color(255, 250, 200), 5 * size);
        }

        double[][] krathongs = {{-175, -215, 1.15}, {-20, -145, 0.75}, {120, -250, 1.3}};
        for (double[] krathong : krathongs) {
            double baseX = krathong[0];
            double baseY = krathong[1];
            double size = krathong[2];

            painter.width(3 * size);
            for (int glint = 1; glint <= 6; glint++) {
                painter.penColor(new Color(255, 210, 120, 130 - glint * 18));
                double glintY = baseY - 8 * size - glint * 7 * size;
                painter.setPosition(baseX - 6 * size, glintY);
                painter.down();
                painter.setPosition(baseX + 6 * size, glintY);
                painter.up();
            }

            double radiusX = 48 * size;
            double radiusY = 11 * size;
            painter.width(2);
            for (double dy = -radiusY; dy <= radiusY; dy += 1.5) {
                double halfWidth = radiusX * Math.sqrt(1 - (dy / radiusY) * (dy / radiusY));
                if (dy < 0) {
                    painter.penColor(new Color(70, 100, 45));
                } else {
                    painter.penColor(new Color(95, 135, 60));
                }
                painter.setPosition(baseX - halfWidth, baseY + dy);
                painter.down();
                painter.setPosition(baseX + halfWidth, baseY + dy);
                painter.up();
            }

            int petalCount = 7;
            double petalHeight = 24 * size;
            double petalHalfWidth = 7.5 * size;
            for (int petal = 0; petal < petalCount; petal++) {
                double petalX = baseX - 36 * size + petal * (72 * size / (petalCount - 1));
                double petalBottom = baseY + 4 * size;
                if (petal % 2 == 0) {
                    painter.penColor(new Color(120, 190, 90));
                } else {
                    painter.penColor(new Color(85, 155, 70));
                }
                for (double row = 0; row <= petalHeight; row += 1.5) {
                    double halfWidth = petalHalfWidth * (1 - row / petalHeight);
                    painter.setPosition(petalX - halfWidth, petalBottom + row);
                    painter.down();
                    painter.setPosition(petalX + halfWidth, petalBottom + row);
                    painter.up();
                }
            }

            for (int flower = 0; flower < 5; flower++) {
                double flowerX = baseX + (flower - 2) * 11 * size;
                double flowerY = baseY + 20 * size + (flower % 2) * 5 * size;
                painter.setPosition(flowerX, flowerY);
                if (flower % 2 == 0) {
                    painter.dot(new Color(255, 160, 30), 10 * size);
                    painter.dot(new Color(255, 205, 80), 4 * size);
                } else {
                    painter.dot(new Color(240, 110, 160), 9 * size);
                    painter.dot(new Color(255, 190, 215), 3.5 * size);
                }
            }

            painter.width(1.2);
            painter.penColor(new Color(150, 90, 50));
            for (int stick = -1; stick <= 1; stick += 2) {
                painter.setPosition(baseX + stick * 6 * size, baseY + 22 * size);
                painter.down();
                painter.setPosition(baseX + stick * 10 * size, baseY + 44 * size);
                painter.up();
                painter.dot(new Color(255, 80, 40), 3);
            }

            painter.width(4 * size);
            painter.penColor(new Color(250, 245, 230));
            painter.setPosition(baseX, baseY + 22 * size);
            painter.down();
            painter.setPosition(baseX, baseY + 40 * size);
            painter.up();
            painter.setPosition(baseX, baseY + 46 * size);
            painter.dot(new Color(255, 180, 60, 55), 22 * size);
            painter.dot(new Color(255, 170, 40), 9 * size);
            painter.dot(new Color(255, 245, 190), 4.5 * size);
        }
    }
}
