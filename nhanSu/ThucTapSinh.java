package nhanSu;

public class ThucTapSinh extends ConNguoi {
	private static final long serialVersionUID = 2L;	
	//khai báo
	private String truongHoc;
	private int thoiGianThucTap;
	private String chuyenNganhHoc;
	//khởi dựng
	public ThucTapSinh(String hoTen, int namSinh, String gioiTinh, String soDienThoai, String maNhanVien,
			double luong, String truongHoc, int thoiGianThucTap, String chuyenNganhHoc) {
		super(hoTen, namSinh, gioiTinh, soDienThoai, maNhanVien, luong);
		this.chuyenNganhHoc=chuyenNganhHoc;
		this.truongHoc=truongHoc;
		this.thoiGianThucTap=thoiGianThucTap;
	}
	//phương thức
	public String getTruongHoc() {
		return truongHoc;
	}
	public void setTruongHoc(String truongHoc) {
		this.truongHoc=truongHoc;
	}
	public int getThoiGianThucTap() {
		return thoiGianThucTap;
	}
	public void setThoiGianThucTap(int thoiGianThucTap) {
		this.thoiGianThucTap=thoiGianThucTap;
	}
	public String getChuyenNganhHoc() {
		return chuyenNganhHoc;
	}
	public void setChuyenNganh(String chuyenNganhHoc) {
		this.chuyenNganhHoc = chuyenNganhHoc;
	}
	//@Override
	public String toString() {
		return "Thực tập sinh: "+ hoTen +","+namSinh+","+gioiTinh+","+soDienThoai+","
	+maNhanVien+","+luong+","+truongHoc+","+thoiGianThucTap+","+chuyenNganhHoc;
	}	
}
