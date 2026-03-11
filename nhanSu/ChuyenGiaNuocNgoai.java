package nhanSu;

public class ChuyenGiaNuocNgoai extends ConNguoi {
	private static final long serialVersionUID = 2L;
	//khai báo
	private String quocTich;
	private int kinhNghiem;
	private String linhVucChuyenMon;	
	//khởi dựng
	public ChuyenGiaNuocNgoai(String hoTen, int namSinh, String gioiTinh, String soDienThoai,
			String maNhanVien, double luong, String quocTich, int kinhNGhiem, String linhVucChuyenMon) {
		super(hoTen, namSinh, gioiTinh, soDienThoai, maNhanVien, luong);
		this.quocTich=quocTich;
		this.kinhNghiem=kinhNGhiem;
		this.linhVucChuyenMon=linhVucChuyenMon;			
	}
	//phương thức
	public String getQuocTich() {
		return quocTich;
	}
	public void setQuocTich(String quocTich) {
		this.quocTich = quocTich;
	}
	public int getKinhNghiem() {
		return kinhNghiem;
	}
	public void setKinhNghiem(int kinhNghiem) {
		this.kinhNghiem = kinhNghiem;
	}
	public String getLinhVucChuyenMon() {
	return linhVucChuyenMon;
	}
	public void setLinhVucChuyenMon(String linhVucChuyenMon) {
	this.linhVucChuyenMon = linhVucChuyenMon;
	}	
	//@Override
	public String toString() {
		return "Chuyên gia nước ngoài: "+hoTen +","+namSinh+","+gioiTinh+","+soDienThoai+
				","+maNhanVien+","+luong+","+quocTich+","+kinhNghiem+","+linhVucChuyenMon;
	}	
}
