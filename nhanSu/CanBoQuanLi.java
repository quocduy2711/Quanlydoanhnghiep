package nhanSu;

public class CanBoQuanLi extends ConNguoi {
	private static final long serialVersionUID = 2L;
	//khai báo
	private String phongBan;
	private int mucThuong;
	//khởi dựng
	public CanBoQuanLi(String hoTen, int namSinh, String gioiTinh, String soDienThoai, String maNhanVien
			, double luong, String phongBan, int mucThuong) {
		super(hoTen, namSinh, gioiTinh, soDienThoai, maNhanVien, luong);
		this.phongBan=phongBan;
		this.mucThuong=mucThuong;
	}
	//phương thức
	public String getPhongBan() {
		return phongBan;
	}
	public void setPhongBan(String phongBan) {
		this.phongBan = phongBan;
	}
	public int getMucThuong() {
		return mucThuong;
	}
	public void setMucThuong(int mucThuong) {
		this.mucThuong = mucThuong;
	}
		public String toString() {
		return "Người Làm Việc Bán Thời Gian: "+ hoTen +","+namSinh+","+gioiTinh+","+soDienThoai+","
		+maNhanVien+","+luong+","+ phongBan+","+mucThuong;
		}
}
