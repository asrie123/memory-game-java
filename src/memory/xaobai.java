package memory;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;

public class xaobai {
    ArrayList<String> dsAnh = new ArrayList<String>();
    Boolean []edit = new Boolean[16];
    animation animation1= new animation();
    animation animation2= new animation();
    animation animation3= new animation();
    animation animation4= new animation();

    public static String resolveAsset(String relativePath) {
        File dir = new File(System.getProperty("user.dir"));
        for (int i = 0; i < 4 && dir != null; i++) {
            File candidate = new File(dir, relativePath);
            if (candidate.exists()) {
                return candidate.getAbsolutePath();
            }
            dir = dir.getParentFile();
        }
        try {
            File codeDir = new File(xaobai.class.getProtectionDomain().getCodeSource().getLocation().toURI());
            for (int i = 0; i < 6 && codeDir != null; i++) {
                File candidate = new File(codeDir, relativePath);
                if (candidate.exists()) {
                    return candidate.getAbsolutePath();
                }
                codeDir = codeDir.getParentFile();
            }
        } catch (Exception ignored) {
        }
        return relativePath;
    }

    xaobai()
    {
        for (int i=0;i<16;i++)
        {
            edit[i]=true;
        }
        dsAnh.add(resolveAsset("blue_eyes.jpg"));
        dsAnh.add(resolveAsset("blue_eyes.jpg"));
        dsAnh.add(resolveAsset("dark magician.jpg"));
        dsAnh.add(resolveAsset("dark magician.jpg"));
        dsAnh.add(resolveAsset("holality.jpg"));
        dsAnh.add(resolveAsset("holality.jpg"));
        dsAnh.add(resolveAsset("magiciain_girl.jpg"));
        dsAnh.add(resolveAsset("magiciain_girl.jpg"));
        dsAnh.add(resolveAsset("obelisk.jpg"));
        dsAnh.add(resolveAsset("obelisk.jpg"));
        dsAnh.add(resolveAsset("osiris.jpg"));
        dsAnh.add(resolveAsset("osiris.jpg"));
        dsAnh.add(resolveAsset("red-eyes.jpg"));
        dsAnh.add(resolveAsset("red-eyes.jpg"));
        dsAnh.add(resolveAsset("wind_dragon_of_ra.jpg"));
        dsAnh.add(resolveAsset("wind_dragon_of_ra.jpg"));
        Collections.shuffle(dsAnh);

    }
    public void latanh1(ui ui,int i)
    {
        edit[i]=false;
        ImageIcon the = new ImageIcon(dsAnh.get(i));
        animation1.animation_latbai(ui.thebai[i],the,(ui.getHeight()-140)/4,(ui.getHeight()-160)/4);
        animation1.baiup.start();
    }
    public void latanh2(ui ui,int i)
    {
        edit[i]=false;
        ImageIcon the = new ImageIcon(dsAnh.get(i));
        animation2.animation_latbai(ui.thebai[i],the,(ui.getHeight()-140)/4,(ui.getHeight()-160)/4);
        animation2.baiup.start();

    }
    public void donganh1(ui ui,int i)
    {
        ImageIcon the = new ImageIcon(dsAnh.get(i));
        animation3.up_bai(ui.thebai[i],the,(ui.getHeight()-140)/4,(ui.getHeight()-160)/4);
        animation3.baingua.start();
    }
    public void donganh2(ui ui,int i)
    {
        ImageIcon the = new ImageIcon(dsAnh.get(i));
        animation4.up_bai(ui.thebai[i],the,(ui.getHeight()-140)/4,(ui.getHeight()-160)/4);
        animation4.baingua.start();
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


}
