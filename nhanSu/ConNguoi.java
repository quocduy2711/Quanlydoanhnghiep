package nhanSu;

import java.io.Serializable;

public class ConNguoi implements Serializable {
	private static final long serialVersionUID = 2L;	
	//khai báo thuộc tính lớp
	protected String hoTen;
	protected int namSinh;
	protected String gioiTinh;
	protected String soDienThoai;
	protected String maNhanVien;
	protected double luong;
	//khởi dựng lớp đầy đủ thuộc tính
	public ConNguoi(String hoTen, int namSinh, String gioiTinh, String soDienThoai, String maNhanVien, double luong) {
		this.hoTen = hoTen;
		this.namSinh = namSinh;
		this.gioiTinh = gioiTinh;
		this.soDienThoai = soDienThoai;
		this.maNhanVien=maNhanVien;
		this.luong=luong;
	}		
	//xây dựng các phương thức
	public String getHoTen() {
		return hoTen;
	}
	public void setHoTen(String hoTen) {
		this.hoTen = hoTen;
	}
	public int getNamSinh() {
		return namSinh;
	}
	public void setNamSinh(int namSinh) {
		this.namSinh = namSinh;
	}
	public String getGioiTinh() {
		return gioiTinh;
	}
	public void setGioiTinh(String gioiTinh) {
		this.gioiTinh = gioiTinh;
	}
	public String getSoDienThoai() {
		return soDienThoai;
	}
	public void setSoDienThoai(String soDienThoai) {
		this.soDienThoai = soDienThoai;
	}	
	public String getMaNhanVien() {
		return maNhanVien;
	}
	public void setMaNhanVien(String maNhanVien) {
		this.maNhanVien=maNhanVien;
	}
	public double getLuong() {
		return luong;
	}
	public void setLuong(double luong) {
		this.luong = luong;
	}
}
