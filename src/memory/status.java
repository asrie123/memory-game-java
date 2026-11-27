package memory;

import java.awt.*;

public class status {
    public void hienTrangThai(ui ui, String text) {
        ui.TrangThai.setText(text);
    }

    public void dangKiemTra(ui ui) {
        ui.TrangThai.setText("Đang kiểm tra...");
        ui.TrangThai.setFont(new Font("Arial",Font.BOLD,14));
        ui.TrangThai.setForeground(Color.ORANGE);
    }

    public void clearTrangThai(ui ui) {
        ui.TrangThai.setText("");
    }
}

