package memory;

public class dong_mo {
    public boolean dangXuLy = false;

    public void khoa() {
        dangXuLy = true;
    }

    public void moKhoa() {
        dangXuLy = false;
    }

    public boolean coTheClick() {
        return !dangXuLy;
    }
}