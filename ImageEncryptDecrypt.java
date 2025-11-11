
import java.awt.image.BufferedImage;
import java.io.File;
import javax.imageio.ImageIO;

public class ImageEncryptDecrypt {

    public static BufferedImage encryptImage(BufferedImage image, int key) {
        int width = image.getWidth();
        int height = image.getHeight();
        BufferedImage encrypted = new BufferedImage(width, height, image.getType());

        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                int pixel = image.getRGB(x, y);
                int a = (pixel >> 24) & 0xff;
                int r = (pixel >> 16) & 0xff;
                int g = (pixel >> 8) & 0xff;
                int b = pixel & 0xff;

                r = (r + key) % 256;
                g = (g + key) % 256;
                b = (b + key) % 256;

                int newPixel = (a << 24) | (r << 16) | (g << 8) | b;
                encrypted.setRGB(x, y, newPixel);
            }
        }
        return encrypted;
    }

    public static BufferedImage decryptImage(BufferedImage image, int key) {
        int width = image.getWidth();
        int height = image.getHeight();
        BufferedImage decrypted = new BufferedImage(width, height, image.getType());

        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                int pixel = image.getRGB(x, y);
                int a = (pixel >> 24) & 0xff;
                int r = (pixel >> 16) & 0xff;
                int g = (pixel >> 8) & 0xff;
                int b = pixel & 0xff;

                r = (r - key + 256) % 256;
                g = (g - key + 256) % 256;
                b = (b - key + 256) % 256;

                int newPixel = (a << 24) | (r << 16) | (g << 8) | b;
                decrypted.setRGB(x, y, newPixel);
            }
        }
        return decrypted;
    }

    public static void main(String[] args) throws Exception {
        int key = 75;

        
        BufferedImage original = ImageIO.read(new File("original.png"));

        
        BufferedImage encrypted = encryptImage(original, key);
        ImageIO.write(encrypted, "png", new File("encrypted.png"));
        System.out.println("Image Encrypted → encrypted.png");

      
        BufferedImage decrypted = decryptImage(encrypted, key);
        ImageIO.write(decrypted, "png", new File("decrypted.png"));
        System.out.println("Image Decrypted → decrypted.png");
    }
}
