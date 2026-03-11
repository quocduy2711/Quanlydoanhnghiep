package nhanSu;

public class NhanVien extends ConNguoi {
private static final long serialVersionUID = 2L;
	//khai báo
	private String congViecChinh;		
	//khởi dựng
	public NhanVien(String hoTen, int namSinh, String gioiTinh, String soDienThoai, String maNhanVien,
			double luong, String congViecChinh) {
		super(hoTen, namSinh, gioiTinh, soDienThoai, maNhanVien, luong);
		this.congViecChinh = congViecChinh;		
	}	
	//phương thức
	public String getCongViecChinh() {
		return congViecChinh;
	}
	public void setCongViecChinh(String congViecChinh) {
		this.congViecChinh = congViecChinh;
	}	
	//@Override
	public String toString() {
		return"Nhân viên: "+ hoTen +","+namSinh+","+gioiTinh+","+soDienThoai+","+maNhanVien+","+luong+","
	+congViecChinh;
	}
}
