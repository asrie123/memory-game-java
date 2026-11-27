package memory;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class diem_so extends ui {
    public void tangdiem(ui ui) {
        score += 100;
        ui.Score.setText("" + score);
        ui.Score.setForeground(Color.green);
        ui.Score.setFont(new Font("Arial", Font.BOLD, 25));

        Timer resetColor = new Timer(500, e -> {
            ui.Score.setForeground(Color.BLACK);
            ui.Score.setFont(new Font("Arial", Font.BOLD, 15));
            ((Timer)e.getSource()).stop();
        });
        resetColor.start();
    }
    public void truddiem(ui ui) {
        score -= 25;
        if (score < 0) score = 0;

        ui.Score.setText("" + score);
        ui.Score.setForeground(Color.red);
        ui.Score.setFont(new Font("Arial", Font.BOLD, 25));

        Timer resetColor = new Timer(500, e -> {
            ui.Score.setForeground(Color.BLACK);
            ui.Score.setFont(new Font("Arial", Font.BOLD, 15));
            ((Timer)e.getSource()).stop();
        });
        resetColor.start();
    }
    public int getScore(){
        return score;
    }
}

