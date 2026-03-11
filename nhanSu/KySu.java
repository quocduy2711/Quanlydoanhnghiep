package nhanSu;

public class KySu extends ConNguoi {
	private static final long serialVersionUID = 2L;
	//khai báo
	private String chuyenNganh;
	//khởi dựng
	public KySu(String hoTen, int namSinh, String gioiTinh, String soDienThoai, String maNhanVien,
			double luong, String chuyenNganh) {
		super(hoTen, namSinh, gioiTinh, soDienThoai,maNhanVien, luong);
		this.chuyenNganh = chuyenNganh;
	}
	//phương thức
	public String getChuyenNganh() {
		return chuyenNganh;
	}
	public void setChuyenNganh(String chuyenNganh) {
		this.chuyenNganh = chuyenNganh;
	}
	//@Override
	public String toString() {
	return "Kỹ sư: "+ hoTen +","+namSinh+","+gioiTinh+","+soDienThoai+","+maNhanVien+","+luong+","
	+chuyenNganh;
	}	
}