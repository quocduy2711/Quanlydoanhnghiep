package nhanSu;

public class NhanSuThuViec extends ConNguoi{
	private static final long serialVersionUID = 2L;
	//khai báo
	private int thoiGianThuViec;
	private int luongThuViec;
	//khởi dựng
	public NhanSuThuViec(String hoTen, int namSinh, String gioiTinh, String soDienThoai,String maNhanVien,
			double luong, int thoiGianThuViec, int luongThuViec) {
		super(hoTen, namSinh, gioiTinh, soDienThoai, maNhanVien, luong);
		this.thoiGianThuViec=thoiGianThuViec;
		this.luongThuViec=luongThuViec;
	}
	//phương thức
	public int getThoiGianThuViec() {
		return thoiGianThuViec;
	}
	public void setThoiGianThuViec(int thoiGianThuViec) {
		this.thoiGianThuViec = thoiGianThuViec;
	}
	public int getLuongThuViec() {
		return luongThuViec;
	}
	public void setLuongThuViec(int luongThuViec) {
		this.luongThuViec = luongThuViec;
	}
	//@Override
	public String toString() {
	return "Nhân sự thử việc: "+ hoTen +","+namSinh+","+gioiTinh+","+soDienThoai+","
				+maNhanVien+","+luong+","+thoiGianThuViec+","+luongThuViec;
	}

}
