package nhanSu;

public class LaoDongPhoThong extends ConNguoi {
	private static final long serialVersionUID = 2L;
	//khai báo
	private String loaiCongViec;
	private int mucLuong;
	//khởi dựng
	public LaoDongPhoThong(String hoTen, int namSinh, String gioiTinh, String soDienThoai,
			String maNhanVien, double luong, String loaiCongViec, int mucLuong) {
		super(hoTen, namSinh, gioiTinh, soDienThoai, maNhanVien, luong);
		this.loaiCongViec=loaiCongViec;
		this.mucLuong=mucLuong;
	}
	//phương thức
	public String getLoaiCongViec() {
		return loaiCongViec;
	}
	public void setLoaiCongViec(String loaiCongViec) {
		this.loaiCongViec = loaiCongViec;
	}
	public int getMucLuong() {
		return mucLuong;
	}
	public void setMucLuong(int mucLuong) {
		this.mucLuong = mucLuong;
	}
	//@Override
	public String toString() {
	return "Người Làm Việc Bán Thời Gian: "+ hoTen +","+namSinh+","+gioiTinh+","+soDienThoai+","
								+maNhanVien+ ","+luong+","+loaiCongViec+","+mucLuong;
	}		
}


