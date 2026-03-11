package nhanSu;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class XuLy {
	//khai báo thuộc tính lớp
	private ArrayList<ConNguoi>danhSachConNguoi;
	private String tenTapTin;
	//khởi dựng lớp
	public XuLy(String tenTapTin) {
		this.tenTapTin = tenTapTin;
		DocTapTin doc = new DocTapTin(tenTapTin);// Đọc data lưu trữ sẵn vào ArrayList danhSachConNguoi
		danhSachConNguoi = doc.docDSConNguoi();
		if(danhSachConNguoi == null)//Nếu chưa tồn tại data thì khởi tạo ArrayList danhSachConNguoi
			danhSachConNguoi = new ArrayList<ConNguoi>();
	}
	//triển khai phương thức
	
		//(1)thêm nhân sự mới, thành công trả về "true", thất bại trả về "false"
			public boolean themMoiNhanSu(ConNguoi cn) {
				danhSachConNguoi.add(cn);
				GhiVaoTapTin ghi=new GhiVaoTapTin(tenTapTin, danhSachConNguoi);
				return ghi.ghiDSConNguoi();
			}
		
		
		//(2)Liệt kê thông tin nhân sự của toàn công ty
			public void lietKeThongTinNhanSu() {
				if(danhSachConNguoi.size()==0)
					System.out.println("Không có nhân sự nào");
				else
					for(ConNguoi cn:danhSachConNguoi)
						System.out.println(cn.toString());
				
			}		
		//(2)Liệt kê thông tin nhân sự trong danhSach
			public void lietKeThongTinNhanSu(ArrayList<ConNguoi>danhSach) {
				if(danhSach.size()==0)
					System.out.println("Không có nhân sự nào");
				else
					for(ConNguoi cn:danhSach)
						System.out.println(cn.toString());
			}
			
		
		//(3)Liệt kê theo đối tượng( công nhân, nhân viên...)
			public ArrayList<ConNguoi> lietKeTheoDoiTuong( String keyword) {
			    ArrayList<ConNguoi> dsTheoDoiTuong = new ArrayList<>();
			    
			    // Duyệt qua danh sách nhân sự và kiểm tra nếu thông tin có chứa từ khóa
			    for (ConNguoi cn : danhSachConNguoi) {
			        // Giả sử bạn muốn lọc theo tên hoặc bất kỳ thuộc tính nào khác
			        if (cn.toString().toLowerCase().contains(keyword.toLowerCase())) {
			            dsTheoDoiTuong.add(cn);
			        }
			    }
			    return dsTheoDoiTuong;
			}	
		
		
		//(4)Tìm thông tin nhân sự theo họ tên, kết quả trả về là arraylist chứa nhân sự
			public ArrayList<ConNguoi> timTheoHoTen(String hoTen){
				ArrayList<ConNguoi> ketQua = new ArrayList<ConNguoi>();
				if(danhSachConNguoi.size()!=0)
					for(ConNguoi cn:danhSachConNguoi)
						if(cn.getHoTen ().contains(hoTen))
							ketQua.add(cn);
				return ketQua;
			}
		
		
		//(5)Tìm thông tin nhân sự theo tên, kết quả trả về là arraylist chứa nhân sự
			public ArrayList<ConNguoi> timTheoTen(String hoTen){
				 ArrayList<ConNguoi> ketQua = new ArrayList<ConNguoi>();
				 if(danhSachConNguoi.size() != 0) {
				    for(ConNguoi cn : danhSachConNguoi) {
				    	// Kiểm tra nếu tên chứa chuỗi tìm kiếm (không phân biệt chữ hoa/thường)
				         if(cn.getHoTen().toLowerCase().contains(hoTen.toLowerCase())) {
				             ketQua.add(cn);
				         }
				     }
				 }
				 return ketQua;
			}
		
		
		//(6)Tìm thông tin nhân sự theo mã nhân viên, kết quả trả về là arraylist chứa nhân sự		
			public ArrayList<ConNguoi> timTheoMaNhanVien(String maNhanVien) {
			    ArrayList<ConNguoi> ketQua = new ArrayList<ConNguoi>();
			    // Kiểm tra maNhanVien không phải là null để tránh NullPointerException
			    if (maNhanVien != null) {
			        for (ConNguoi cn : danhSachConNguoi) {
			            // Kiểm tra cn.getMaNhanVien() không phải là null trước khi so sánh
			            if (cn.getMaNhanVien() != null && cn.getMaNhanVien().equals(maNhanVien)) {
			                ketQua.add(cn);
			            }
			        }
			    }	    
			   return ketQua;
			}
		
		
		//(7)Sửa thông tin nhân sự do nhập sai theo số điện thoại, kết quả trả về là arraylist chứa nhân sự
			public boolean suaTheoSoDienThoai(String soDienThoai) {
			    boolean ketQuaSua = false; // chưa sửa được hồ sơ nhân sự	    
			    // Duyệt qua danh sách nhân sự
			    for (ConNguoi cn : danhSachConNguoi) {
			        // Kiểm tra nếu số điện thoại khớp
			        if (cn.getSoDienThoai().equals(soDienThoai)) {	
			        	 // Nhân viên tìm thấy, bắt đầu sửa thông tin
			        	Scanner scanner =  new Scanner(System.in);
			            System.out.print("Nhập tên mới: ");
			            String tenMoi = scanner.nextLine(); 
			            cn.setHoTen(tenMoi); 
			            System.out.print("Nhập năm sinh mới: ");
						int namSinhMoi = scanner.nextInt();
						cn.setNamSinh(namSinhMoi); 
						scanner.nextLine();
						System.out.print("Nhập giới tính mới: ");
						String gioiTinhMoi = scanner.nextLine();					
						cn.setGioiTinh(gioiTinhMoi); 
			            
			            // Ghi lại thông tin vào tập tin sau khi sửa đổi
			            GhiVaoTapTin ghi = new GhiVaoTapTin(tenTapTin, danhSachConNguoi);
			            ketQuaSua = ghi.ghiDSConNguoi();  // Ghi lại danh sách sau khi thay đổi
			            break; // Dừng vòng lặp sau khi sửa thành công
			        }
			    }		    
			    return ketQuaSua;
			}
		
		
		//(8)Xoá hồ sơ nhân sự đã thôi việc theo số điện thoại, xoá thành công trả về "true", thất bại trả về "false"
			public boolean xoaTheoSoDienThoai(String soDienThoai){
				boolean ketQuaXoa = false; //chưa xoá được nhân sự
				for(ConNguoi cn:danhSachConNguoi)
					if(cn.getSoDienThoai ().equals(soDienThoai)) {
						danhSachConNguoi.remove(cn);
						GhiVaoTapTin ghi=new GhiVaoTapTin(tenTapTin, danhSachConNguoi);
						ketQuaXoa=ghi.ghiDSConNguoi();
						break;
					}
				return ketQuaXoa;
			}
		
		
		//(9)Liệt kê tất cả nhân sự theo tên(sắp xếp theo thứ tự alphabet)		
			public void lietKeThongTinNhanSuTheoTen() {
			    // Kiểm tra nếu danh sách nhân sự rỗng
			    if (danhSachConNguoi.size() == 0) {
			        System.out.println("Không có nhân sự nào.");
			    } else {
			        // Sắp xếp danh sách nhân sự theo tên
			        Collections.sort(danhSachConNguoi, (cn1, cn2) -> {
			            String ten1 = cn1.getHoTen();
			            String ten2 = cn2.getHoTen();
			            
			            // Kiểm tra nếu tên có dấu cách, nếu không thì so sánh cả tên đầy đủ
			            String tenSau1 = ten1.contains(" ") ? ten1.substring(ten1.indexOf(" ") + 2) : ten1;
			            String tenSau2 = ten2.contains(" ") ? ten2.substring(ten2.indexOf(" ") + 2) : ten2;
			            
			            // So sánh tên theo thứ tự alphabet
			            return tenSau1.compareToIgnoreCase(tenSau2);
			        });

			        // In thông tin của tất cả nhân sự đã sắp xếp
			        System.out.println("Danh sách nhân sự đã sắp xếp theo tên:");
			        for (ConNguoi cn : danhSachConNguoi) {
			            System.out.println(cn);
			        }
			    }
			}
											
			
		//(10)Liệt kê theo năm sinh
			public void lietKeThongTinNhanSuTheoNamSinh(Byte tangDanTheoNamSinh){
				//Sắp xếp theo năm sinh
				if(tangDanTheoNamSinh ==0) {//tăng dần
					danhSachConNguoi.sort((cn1, cn2) -> Integer.compare(cn1.getNamSinh(), cn2.getNamSinh()));
				}else if(tangDanTheoNamSinh ==1) {//tăng dần
					danhSachConNguoi.sort((cn1, cn2) -> Integer.compare(cn2.getNamSinh(), cn1.getNamSinh()));
				}
				//Hiển thị ra màn hình dsTheoGioiTinh vừa tìm được
				lietKeThongTinNhanSu(danhSachConNguoi);
			}
			
			
		//(11)Tính tổng lương tháng của từng loại đối tượng
			public void lietKeTheoDoiTuongVoiTongLuong( String keyword) {
			    ArrayList<ConNguoi> dsTheoDoiTuong = new ArrayList<>();
			    double tongLuong = 0;

			    // Duyệt qua danh sách nhân sự và kiểm tra nếu thông tin có chứa từ khóa
			    for (ConNguoi cn : danhSachConNguoi) {
			        // Giả sử bạn lọc theo loại đối tượng, ví dụ: công nhân, nhân viên, v.v...
			        if (cn.toString().toLowerCase().contains(keyword.toLowerCase())) {
			            dsTheoDoiTuong.add(cn);
			            tongLuong += cn.getLuong(); // Cộng thêm lương của nhân sự vào tổng
			        }
			    }
			   
			    // In thông tin của các nhân sự lọc được
			    if (dsTheoDoiTuong.size() > 0) {
			        System.out.println("Danh sách " + keyword + ":");
			        for (ConNguoi cn : dsTheoDoiTuong) {
			            System.out.println(cn.toString());
			        }
			        // In tổng lương của các nhân sự đã lọc
			        System.out.println("Tổng lương tháng của " + keyword + ": " + tongLuong);
			    } else {
			        System.out.println("Không có nhân sự nào thuộc loại đối tượng '" + keyword + "'.");
			    }
			}
			
		//(12)Tính lương trung bình của cả công ty
			public void lietKeTheoDoiTuongVoiLuongTrungBinhCaCongTy() {
			    // Tính lương trung bình của toàn công ty
			    double tongLuongToanCongTy = 0;
			    
			    // Duyệt qua tất cả nhân sự trong danh sách
			    for (ConNguoi cn : danhSachConNguoi) {
			        tongLuongToanCongTy += cn.getLuong(); // Cộng lương của tất cả nhân sự trong công ty
			    }
			    
			    // Tính lương trung bình của toàn công ty
			    double luongTrungBinhCaCongTy = 0;
			    if (danhSachConNguoi.size() > 0) {
			        luongTrungBinhCaCongTy = tongLuongToanCongTy / danhSachConNguoi.size(); // Lương trung bình toàn công ty
			    }

			    // In lương trung bình của toàn công ty
			    System.out.println("Lương trung bình của toàn công ty: " + luongTrungBinhCaCongTy);
			}
			
			
		//(13)Tính lương trung bình của từng loại đối tượng
			public void lietKeTheoDoiTuongVoiLuongTrungBinh( String keyword) {
			    ArrayList<ConNguoi> dsTheoDoiTuong = new ArrayList<>();
			    double tongLuong = 0;

			    // Duyệt qua danh sách nhân sự và kiểm tra nếu thông tin có chứa từ khóa
			    for (ConNguoi cn : danhSachConNguoi) {
			        // Giả sử bạn lọc theo loại đối tượng, ví dụ: công nhân, nhân viên, v.v...
			        if (cn.toString().toLowerCase().contains(keyword.toLowerCase())) {
			            dsTheoDoiTuong.add(cn);
			            tongLuong += cn.getLuong(); // Cộng thêm lương của nhân sự vào tổng
			        }
			    }
			 // Tính lương trung bình của các nhân sự lọc được
			    double luongTrungBinh = 0;
			    if (dsTheoDoiTuong.size() > 0) {
			        luongTrungBinh = tongLuong / dsTheoDoiTuong.size(); // Lương trung bình của nhóm đối tượng
			    }
			    // In thông tin của các nhân sự lọc được
			    if (dsTheoDoiTuong.size() > 0) {
			        System.out.println("Danh sách " + keyword + ":");
			        for (ConNguoi cn : dsTheoDoiTuong) {
			            System.out.println(cn.toString());
			        }
			        // In tổng lương của các nhân sự đã lọc
			        System.out.println("Tổng lương tháng của " + keyword + ": " + luongTrungBinh);
			    } else {
			        System.out.println("Không có nhân sự nào thuộc loại đối tượng '" + keyword + "'.");
			    }
			}
			
		//(14)Cho biết độ tuổi trung bình của toàn công ty
			public void lietKeDoTuoiTrungBinh() {
			    // Kiểm tra nếu danh sách nhân sự không trống
			    if (danhSachConNguoi.size() == 0) {
			        System.out.println("Danh sách nhân sự trống.");
			        return;
			    }

			    // Tính tổng tuổi của tất cả nhân viên
			    int tongTuoi = 0;
			    for (ConNguoi cn : danhSachConNguoi) {
			        // Giả sử bạn có phương thức getNamSinh để lấy năm sinh
			        int tuoi = 2024 - cn.getNamSinh(); // Giả sử năm hiện tại là 2024
			        tongTuoi += tuoi;
			    }

			    // Tính độ tuổi trung bình
			    double doTuoiTrungBinh = (double) tongTuoi / danhSachConNguoi.size();

			    // Hiển thị độ tuổi trung bình
			    System.out.println("Độ tuổi trung bình của toàn công ty: " + doTuoiTrungBinh);
			}
			
			
		//(15)Cho biết người trẻ nhất, lớn tuổi nhất
			public void lietKeThongTinNhanSuTheoTuoi() {
			    // Kiểm tra nếu danh sách nhân sự không trống
			    if (danhSachConNguoi.size() == 0) {
			        System.out.println("Danh sách nhân sự trống.");
			        return;
			    }
			    // Khởi tạo người nhỏ tuổi nhất và người lớn tuổi nhất ban đầu
			    ConNguoi nguoiTreNhat = danhSachConNguoi.get(0);
			    ConNguoi nguoiLonTuoiNhat = danhSachConNguoi.get(0);

			    // Duyệt qua danh sách nhân sự để tìm người nhỏ tuổi nhất và người lớn tuổi nhất
			    for (ConNguoi cn : danhSachConNguoi) {
			        // Kiểm tra người nhỏ tuổi nhất (tuổi nhỏ nhất)
			        if (cn.getNamSinh() > nguoiTreNhat.getNamSinh()) {
			            nguoiTreNhat = cn;
			        }
			        // Kiểm tra người lớn tuổi nhất (tuổi lớn nhất)
			        if (cn.getNamSinh() < nguoiLonTuoiNhat.getNamSinh()) {
			            nguoiLonTuoiNhat = cn;
			        }
			    }
			    // Hiển thị kết quả
			    System.out.println("Người nhỏ tuổi nhất: " + nguoiTreNhat);
			    System.out.println("Người lớn tuổi nhất: " + nguoiLonTuoiNhat);
			}
}		

