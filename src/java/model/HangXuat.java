package model;
import java.sql.Date;
public class HangXuat {
    private int maHX;
    private Date ngayXuat;
    private int soLuong;
    private double gia;
    private int trangThai;
    private int maND;
    private int maSP;
    private String tenSP;

    public HangXuat(int maHX, Date ngayXuat, int soLuong, double gia, int trangThai, int maND, int maSP) {
        this.maHX = maHX;
        this.ngayXuat = ngayXuat;
        this.soLuong = soLuong;
        this.gia = gia;
        this.trangThai = trangThai;
        this.maND = maND;
        this.maSP = maSP;
    }

    public HangXuat(int maHX, Date ngayXuat, int soLuong, double gia, int trangThai, int maND, int maSP, String tenSP) {
        this.maHX = maHX;
        this.ngayXuat = ngayXuat;
        this.soLuong = soLuong;
        this.gia = gia;
        this.trangThai = trangThai;
        this.maND = maND;
        this.maSP = maSP;
        this.tenSP = tenSP;
    }
    
    public HangXuat() {
    }

    public HangXuat(Date ngayXuat, int soLuong, double gia, int trangThai, int maND, int maSP) {
        this.ngayXuat = ngayXuat;
        this.soLuong = soLuong;
        this.gia = gia;
        this.trangThai = trangThai;
        this.maND = maND;
        this.maSP = maSP;
    }

    public Date getNgayXuat() {
        return ngayXuat;
    }

    public void setNgayXuat(Date ngayXuat) {
        this.ngayXuat = ngayXuat;
    }

    public int getSoLuong() {
        return soLuong;
    }

    public void setSoLuong(int soLuong) {
        this.soLuong = soLuong;
    }

    public double getGia() {
        return gia;
    }

    public void setGia(double gia) {
        this.gia = gia;
    }

    public int getTrangThai() {
        return trangThai;
    }

    public void setTrangThai(int trangThai) {
        this.trangThai = trangThai;
    }

    public int getMaND() {
        return maND;
    }

    public void setMaND(int maND) {
        this.maND = maND;
    }

    public int getMaSP() {
        return maSP;
    }

    public void setMaSP(int maSP) {
        this.maSP = maSP;
    }

    public String getTenSP() {
        return tenSP;
    }

    public void setTenSP(String tenSP) {
        this.tenSP = tenSP;
    }

    public int getMaHX() {
        return maHX;
    }

    public void setMaHX(int maHX) {
        this.maHX = maHX;
    }

}
