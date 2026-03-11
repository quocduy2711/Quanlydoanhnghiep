package nhanSu;

public class NhanVienPartTime extends ConNguoi {
	private static final long serialVersionUID = 2L;
	//khai báo
	private int gioLamViec;
	private int luongTheoGio;
	//khởi dựng
	public NhanVienPartTime(String hoTen, int namSinh, String gioiTinh, String soDienThoai,
			String maNhanVien, double luong, int gioLamViec, int luongTheoGio ) {
		super(hoTen, namSinh, gioiTinh, soDienThoai, maNhanVien, luong);
		this.gioLamViec=gioLamViec;
		this.luongTheoGio=luongTheoGio;
	}
	//phương thức
	public int getGioLamViec() {
		return gioLamViec;
	}
	public void setGioLamViec(int gioLamViec) {
		this.gioLamViec = gioLamViec;
	}
	public int getLuongTheoGio() {
		return luongTheoGio;
	}
	public void setLuongTheoGio(int luongTheoGio) {
		this.luongTheoGio = luongTheoGio;
	}
	//@Override
	public String toString() {
	return "Người Làm Việc Bán Thời Gian: "+ hoTen +","+namSinh+","+gioiTinh+","+soDienThoai+","+maNhanVien+
			","+luong+","+gioLamViec+","+luongTheoGio;
	}
}


