package memory;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class animation {
    int dem;
    int tang, ngua_width,up_width;
    Timer baiup;
    Timer baingua;
    ImageIcon anh;

    public animation() {
    }

    public ImageIcon resizeIcon(ImageIcon icon, int width, int height) {

        if (width <= 0) {
            width = 1;
        }
        if (height <= 0) {
            height = 1;
        }
        Image img = icon.getImage();
        Image newImg = img.getScaledInstance(width, height, Image.SCALE_SMOOTH);
        return new ImageIcon(newImg);
    }

    void animation_latbai(JButton thebai,ImageIcon icon,int width, int height) {
        dem = 0;
        baiup = new Timer(20, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                up_width = width - (width/4 * dem);
                anh = resizeIcon(new ImageIcon(xaobai.resolveAsset("mat_sau_ver2.jpg")),up_width, height);
                dem = dem + 1;
                thebai.setIcon(anh);
                if (up_width <= 0) {
                    baiup.stop();
                    ngua_width = 0;
                    tang = 1;
                    baingua.start();
                }
            }
        });
        baingua = new Timer(25, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                ngua_width = ngua_width + (tang * (width/5));
                if (ngua_width >= width) {
                    ngua_width = width;
                    baingua.stop();
                }
                anh = resizeIcon(icon, ngua_width, height);
                thebai.setIcon(anh);

            }
        });
    }
    void up_bai(JButton thebai,ImageIcon icon,int width, int height)
    {
        dem = 0;
        baingua = new Timer(25, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                ngua_width = width - (width/4 * dem);
                anh = resizeIcon(icon,ngua_width, height);
                dem = dem + 1;
                thebai.setIcon(anh);
                if (ngua_width <= 0) {
                    baingua.stop();
                    up_width = 0;
                    tang = 1;
                    baiup.start();
                }
            }
        });
        baiup = new Timer(20, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                up_width = up_width + tang * width/5;
                if (up_width >= width) {
                    up_width = width;
                    baiup.stop();
                }
                anh = resizeIcon(new ImageIcon(xaobai.resolveAsset("mat_sau_ver2.jpg")), up_width, height);
                thebai.setIcon(anh);
            }
        });
    }
}
