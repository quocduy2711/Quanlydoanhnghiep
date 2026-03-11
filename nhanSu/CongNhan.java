package nhanSu;

public class CongNhan extends ConNguoi{
	private static final long serialVersionUID =2L;
	private int bacNghe;

	public CongNhan(String ten, int namSinh, String gioiTinh, String soDienThoai, int bacNghe,String maNhanVien,
			double luong) {
		super(ten, namSinh, gioiTinh, soDienThoai, maNhanVien, luong);
		this.bacNghe = bacNghe;
	}

	public int getBacNghe() {
		return bacNghe;
	}

	public void setBacNghe(int bacNghe) {
		this.bacNghe = bacNghe;
	}

	@Override
	public String toString() {
		return ("Công Nhân" + bacNghe + "," + hoTen + "," + namSinh + "," + gioiTinh
				+ "," + soDienThoai + "");
	}

	
	

}
