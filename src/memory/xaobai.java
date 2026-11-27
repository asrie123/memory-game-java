package memory;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.Collections;

public class xaobai {
    ArrayList<String> dsAnh = new ArrayList<String>();
    Boolean []edit = new Boolean[16];
    animation animation1= new animation();
    animation animation2= new animation();
    animation animation3= new animation();
    animation animation4= new animation();
    xaobai()
    {
        for (int i=0;i<16;i++)
        {
            edit[i]=true;
        }
        dsAnh.add("D:\\anh_yugioh\\blue_eyes.jpg");
        dsAnh.add("D:\\anh_yugioh\\blue_eyes.jpg");
        dsAnh.add("D:\\anh_yugioh\\dark magician.jpg");
        dsAnh.add("D:\\anh_yugioh\\dark magician.jpg");
        dsAnh.add("D:\\anh_yugioh\\holality.jpg");
        dsAnh.add("D:\\anh_yugioh\\holality.jpg");
        dsAnh.add("D:\\anh_yugioh\\magiciain_girl.jpg");
        dsAnh.add("D:\\anh_yugioh\\magiciain_girl.jpg");
        dsAnh.add("D:\\anh_yugioh\\obelisk.jpg");
        dsAnh.add("D:\\anh_yugioh\\obelisk.jpg");
        dsAnh.add("D:\\anh_yugioh\\osiris.jpg");
        dsAnh.add("D:\\anh_yugioh\\osiris.jpg");
        dsAnh.add("D:\\anh_yugioh\\red-eyes.jpg");
        dsAnh.add("D:\\anh_yugioh\\red-eyes.jpg");
        dsAnh.add("D:\\anh_yugioh\\wind_dragon_of_ra.jpg");
        dsAnh.add("D:\\anh_yugioh\\wind_dragon_of_ra.jpg");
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
        Image img = icon.getImage();
        Image newImg = img.getScaledInstance(width, height, Image.SCALE_SMOOTH);
        return new ImageIcon(newImg);
    }


}
