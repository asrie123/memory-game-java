package memory;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;

public class hethong extends ui implements ActionListener {
    boolean[] opened = new boolean[16];
    int[] failcount=new int[16];
    boolean mothe = false;
    xaobai xaobai = new xaobai();
    diem_so diem_so = new diem_so();
    int so;
    int first = -1;
    int second = -1;
    int record_move;
    int record_score;
    double record_time;
    Timer event_mo;
    dong_ho dongho = new dong_ho();
    dong_mo dongmo = new dong_mo();
    amthang amThang = new amthang();
    di_chuyen di_chuyen = new di_chuyen();
    status status=new status();
    public hethong()
    {
        for (int i=0;i<16;i++)
        {
            thebai[i] = new JButton();
            sanchoi.add(thebai[i]);
            add(sanchoi, BorderLayout.CENTER);
        }
        choi.addActionListener(this);

        for(int i=0;i<16;i++)
        {
            opened[i]=false;
            thebai[i].addActionListener(this);
        }
        xuli_time(this);
        addComponentListener(new ComponentAdapter() {
            @Override
            public void componentResized(ComponentEvent e) {
                int w = (getHeight() - 140) / 4;
                int h = (getHeight() - 160) / 4;

                for (int i = 0; i < 16; i++) {

                    if (opened[i]) {
                        ImageIcon icon = new ImageIcon(xaobai.dsAnh.get(i));
                        thebai[i].setIcon(xaobai.resizeIcon(icon, w, h));
                    } else {
                        ImageIcon icon = new ImageIcon(xaobai.resolveAsset("mat_sau_ver2.jpg"));
                        thebai[i].setIcon(xaobai.resizeIcon(icon, w, h));
                    }
                }
            }
        });
    }
    public void resetGame() {
        amThang.stopWin();
        amThang.playMain();
        xaobai = new xaobai();

        diem_so.score = 0;
        di_chuyen.reset(this);
        Score.setText("" + score);
        mothe = false;
        first = -1;
        second = -1;

        dongmo.moKhoa();

        for (int i = 0; i < 16; i++) {
            opened[i] = false;
            xaobai.edit[i] = true;
            failcount[i]=0;
            ImageIcon back = new ImageIcon(xaobai.resolveAsset("mat_sau_ver2.jpg"));
            thebai[i].setIcon(
                    xaobai.resizeIcon(back, (getHeight()-140)/4, (getHeight()-160)/4)
            );
        }

        dongho.stop();
        dongho.start(this);
    }
    public void xuli_time (ui ui)
    {
        event_mo= new Timer(800, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {

                    if (opened[first] == false && opened[second] == false) {
                        xaobai.donganh1(ui,first);
                        xaobai.donganh2(ui,second);
                        xaobai.edit[first] = true;
                        xaobai.edit[second] = true;
                        first = -1;
                        second = -1;

                    }
                    dongmo.moKhoa();
                    status.clearTrangThai(ui);
                    event_mo.stop();

                }
                catch (Exception ex)
                {
                }
            }
        });
    }
    public boolean ss(int first,int second){
        return xaobai.dsAnh.get(first).equals(xaobai.dsAnh.get(second));
    }
    public boolean win() {
        for(int i=0;i<16;i++) {
            if(!opened[i]) return false;
        }
        return true;
    }
    @Override
    public void actionPerformed(ActionEvent e) {
        if (!dongmo.coTheClick()) return;
        if (e.getSource() == choi) {
            if (!choigame) {
                choigame = true;
                resetGame();
            } else {
                resetGame();
            }
        }
        for (int i = 0; i < 16; i++)
        {
            if (e.getSource() == thebai[i] && choigame == true && mothe == false && xaobai.edit[i] == true)
            {
                opened[i] = true;
                first = i;
                mothe = true;
                xaobai.latanh1(this, first);
                event_mo.stop();
            } else if (e.getSource() == thebai[i] && choigame == true && mothe == true && xaobai.edit[i] == true) {
                second = i;
                dongmo.khoa();
                event_mo.start();
                mothe = false;
                xaobai.latanh2(this, second);
                status.dangKiemTra(this);
                di_chuyen.tangLuot(this);
                if (ss(first, second)) {
                    opened[first] = true;
                    opened[second] = true;
                    diem_so.tangdiem(this);
                    amThang.playTrue();
                } else {
                    opened[first] = false;
                    opened[second] = false;
                    failcount[first]++;
                    failcount[second]++;
                    if (failcount[first]>=3)
                    {
                        diem_so.truddiem(this);
                    }
                    if (failcount[second]>=3)
                    {
                        diem_so.truddiem(this);
                    }
                }
            }
        }

        if (win()) {
            choi.setText("choi lai");
            dongho.stop();
            amThang.stopMain();
            amThang.playWin();

            JOptionPane.showMessageDialog(this,
                    "Bạn thắng!"
                            +"\nTime: " + String.format("%.1f", dongho.getTime())
                            + " s\n"+"Điểm:" +diem_so.getScore()
                            +"\nLượt:" + di_chuyen.getMoves());

        }
    }

}
