package memory;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class dong_ho {
    Timer timer;
    int time = 0;

    public void start(ui ui) {
        time = 0;

        timer = new Timer(100, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                time++;

                ui.thoigian.setText("Time: " + (time/10.0) + " s");

            }
        });
        timer.start();
    }
    public void stop() {
        if (timer != null) {
            timer.stop();
        }
    }
    public double getTime() {
        return time/10.0;
    }
}
