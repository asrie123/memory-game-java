package memory;

import javax.swing.*;
import java.awt.*;

public class ui extends JFrame{
    JButton []thebai = new JButton[16];
    JPanel sanchoi;
    JPanel o_chua_score = new JPanel(new FlowLayout(FlowLayout.LEFT));
    JButton choi;
    int dai,rong;
    int score=0;
    JLabel Score;
    JLabel thoigian;
    JLabel Move;
    Boolean choigame= false;
    JLabel TrangThai = new JLabel();


    public ui()
    {
        setTitle("Memory Game");
        setLayout(new BorderLayout(10,10));
        setSize(700,600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        dai=getWidth();
        rong=getHeight();

        JLabel memorygame = new JLabel("Memory Game",SwingConstants.CENTER);
        memorygame.setFont(new Font("Arial",Font.BOLD,25));





        JPanel play = new JPanel(new GridLayout(1,5,10,10));
        choi = new JButton("Chơi");
        choi.setFont(new Font("Arial",Font.BOLD,15));
        play.add(new JLabel(""));
        play.add(new JLabel(""));
        play.add(choi);
        play.add(new JLabel(""));
        play.add(new JLabel(""));
        add(play,BorderLayout.SOUTH);




        sanchoi=new JPanel(new GridLayout(4,4,10,10));

        JLabel Score_bang = new JLabel("Score: ");
        Score_bang.setFont(new Font("Arial",Font.BOLD,15));
        Score = new JLabel(""+score);
        Score.setFont(new Font("Arial",Font.BOLD,15));
        o_chua_score.add(Score_bang);
        o_chua_score.add(Score);




        JPanel thoigian_score = new JPanel(new GridLayout(10,1,10,10));
        thoigian = new JLabel("   Time: ");
        thoigian.setFont(new Font("Arial",Font.BOLD,15));
        Move = new JLabel("  Lượt: ");
        Move.setFont(new Font("Arial",Font.BOLD,15));
        thoigian_score.add(new JLabel("                                   "));
        thoigian_score.add(TrangThai);
        thoigian_score.add(o_chua_score);
        thoigian_score.add(new JLabel(""));
        thoigian_score.add(Move);
        thoigian_score.add(new JLabel(""));
        thoigian_score.add(thoigian);
        thoigian_score.add(new JLabel(""));
        thoigian_score.add(new JLabel(""));
        thoigian_score.add(new JLabel(""));




        add(thoigian_score, BorderLayout.EAST);

        add(new JLabel("     "),BorderLayout.WEST);

        add(memorygame,BorderLayout.NORTH);

    }


}