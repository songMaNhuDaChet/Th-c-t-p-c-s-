package dal;

import java.sql.*;
import java.util.*;
import java.sql.Date;
import model.HangXuat;
import model.ND;

public class DAO extends DBContext {

    public void kdy(ND nd) {
        String sql = """
                     insert into ND 
                     (Tai_khoan,Mat_khau,Role,Ngay_sinh,
                     Ten_ND)
                     values(?,?,?,?,?)
                     """;

        try {
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, nd.getTaiKhoan());
            ps.setString(2, nd.getMatKhau());
            ps.setInt(3, nd.getRole());
            ps.setDate(4, nd.getNgaySinh());
            ps.setString(5, nd.getTenND());
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public ND login(String taiKhoan, String matKhau) {
        String sql = """
                     select * from ND where 
                     Tai_khoan = ? and Mat_khau = ?
                     """;
        try {
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, taiKhoan);
            ps.setString(2, matKhau);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                ND nd = new ND();
                nd.setMaND(rs.getInt("Ma_ND"));
                nd.setTaiKhoan(rs.getString("Tai_khoan"));
                nd.setMatKhau(rs.getString("Mat_khau"));
                nd.setRole(rs.getInt("Role"));
                nd.setNgaySinh(rs.getDate("Ngay_sinh"));
                nd.setTenND(rs.getString("Ten_ND"));
                return nd;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    public List<HangXuat> getDonHang(int maND) {
        String sql = """
                     select x.*, s.Ten_SP
                     from hangxuat x
                     join SP s on x.Ma_SP = s.Ma_SP
                     where x.Ma_ND = ?
                     """;
        List<HangXuat> l = new ArrayList<>();

        try {
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, maND);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                HangXuat hx = new HangXuat();
                hx.setMaHX(rs.getInt("Ma_HX"));
                hx.setNgayXuat(rs.getDate("Ngay_xuat"));
                hx.setSoLuong(rs.getInt("So_luong"));
                hx.setGia(rs.getDouble("Gia"));
                hx.setTrangThai(rs.getInt("Trang_thai"));
                hx.setMaND(rs.getInt("Ma_ND"));
                hx.setMaSP(rs.getInt("Ma_SP"));
                hx.setTenSP(rs.getString("Ten_SP"));
                l.add(hx);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return l;
    }

    public List<HangXuat> timKiem(int maND, String tenSP) {
        String sql = """
                     select x.*, s.Ten_SP
                     from hangxuat x
                     join SP s on x.Ma_SP = s.Ma_SP
                     where x.Ma_ND = ? and s.Ten_SP like ?
                     """;
        List<HangXuat> l = new ArrayList<>();

        try {
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, maND);
            ps.setString(2, "%" + tenSP + "%");
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                HangXuat hx = new HangXuat();
                hx.setMaHX(rs.getInt("Ma_HX"));
                hx.setNgayXuat(rs.getDate("Ngay_xuat"));
                hx.setSoLuong(rs.getInt("So_luong"));
                hx.setGia(rs.getDouble("Gia"));
                hx.setTrangThai(rs.getInt("Trang_thai"));
                hx.setMaND(rs.getInt("Ma_ND"));
                hx.setMaSP(rs.getInt("Ma_SP"));
                hx.setTenSP(rs.getString("Ten_SP"));
                l.add(hx);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return l;
    }

    public List<HangXuat> getAllHangXuat() {
        String sql = """
                     select x.*, s.Ten_SP
                     from hangxuat x
                     join SP s on x.Ma_SP = s.Ma_SP
                     """;
        List<HangXuat> l = new ArrayList<>();

        try {
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                HangXuat hx = new HangXuat();
                hx.setMaHX(rs.getInt("Ma_HX"));
                hx.setNgayXuat(rs.getDate("Ngay_xuat"));
                hx.setSoLuong(rs.getInt("So_luong"));
                hx.setGia(rs.getDouble("Gia"));
                hx.setTrangThai(rs.getInt("Trang_thai"));
                hx.setMaND(rs.getInt("Ma_ND"));
                hx.setMaSP(rs.getInt("Ma_SP"));
                hx.setTenSP(rs.getString("Ten_SP"));
                l.add(hx);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return l;
    }

    public HangXuat getHangXuatById(int maHX) {
        String sql = """
                     select x.*, s.Ten_SP
                     from hangxuat x
                     join SP s on x.Ma_SP = s.Ma_SP
                     where x.Ma_HX = ?
                     """;

        try {
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, maHX);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                HangXuat hx = new HangXuat();
                hx.setMaHX(rs.getInt("Ma_HX"));
                hx.setNgayXuat(rs.getDate("Ngay_xuat"));
                hx.setSoLuong(rs.getInt("So_luong"));
                hx.setGia(rs.getDouble("Gia"));
                hx.setTrangThai(rs.getInt("Trang_thai"));
                hx.setMaND(rs.getInt("Ma_ND"));
                hx.setMaSP(rs.getInt("Ma_SP"));
                hx.setTenSP(rs.getString("Ten_SP"));
                return hx;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }
    
    public void themHangXuat(HangXuat hx){
        String sql = """
                     insert into hangxuat
                     (Ngay_xuat,So_luong,Gia,Trang_thai,
                     Ma_ND,Ma_SP)
                     values(?,?,?,?,?,?)
                     """;
        
        try{
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setDate(1,hx.getNgayXuat());
            ps.setInt(2, hx.getSoLuong());
            ps.setDouble(3, hx.getGia());
            ps.setInt(4, hx.getTrangThai());
            ps.setInt(5, hx.getMaND());
            ps.setInt(6, hx.getMaSP());
            ps.executeUpdate();
        }catch(Exception e){
            e.printStackTrace();
        }
    }
    
    public void xoa(int maHX){
        String sql = """
                     delete from hangxuat where 
                     Ma_HX = ?
                     """;
        try{
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1,maHX);
            ps.executeUpdate();
        }catch(Exception e){
            e.printStackTrace();
        }
    }
    
    public void sua(int maHX, int soLuong, double gia, Date ngayXuat){
        String sql = """
                     update hangxuat set 
                     So_luong = ?, Gia = ?, 
                     Ngay_xuat = ? where
                     Ma_HX = ?
                     """;
        try{
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1,soLuong);
            ps.setDouble(2,gia);
            ps.setDate(3,ngayXuat);
            ps.setInt(4,maHX);
            ps.executeUpdate();
        }catch(Exception e){
            e.printStackTrace();
        }
    }
}
