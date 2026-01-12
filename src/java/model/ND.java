package model;
import java.sql.Date;
public class ND {
    private int maND;
    private String taiKhoan;
    private String matKhau;
    private int role;
    private Date ngaySinh;
    private String tenND;

    public ND() {
    }

    public ND(int maND, String taiKhoan, String matKhau, int role, Date ngaySinh, String tenND) {
        this.maND = maND;
        this.taiKhoan = taiKhoan;
        this.matKhau = matKhau;
        this.role = role;
        this.ngaySinh = ngaySinh;
        this.tenND = tenND;
    }

    public int getMaND() {
        return maND;
    }

    public void setMaND(int maND) {
        this.maND = maND;
    }

    public String getTaiKhoan() {
        return taiKhoan;
    }

    public void setTaiKhoan(String taiKhoan) {
        this.taiKhoan = taiKhoan;
    }

    public String getMatKhau() {
        return matKhau;
    }

    public void setMatKhau(String matKhau) {
        this.matKhau = matKhau;
    }

    public int getRole() {
        return role;
    }

    public void setRole(int role) {
        this.role = role;
    }

    public Date getNgaySinh() {
        return ngaySinh;
    }

    public void setNgaySinh(Date ngaySinh) {
        this.ngaySinh = ngaySinh;
    }

    public String getTenND() {
        return tenND;
    }

    public void setTenND(String tenND) {
        this.tenND = tenND;
    }
    
    
}
