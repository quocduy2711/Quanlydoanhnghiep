package nhanSu;

import java.util.ArrayList;
import java.util.Scanner;

public class KiemThu {

public static void main(String[] args) {
		Scanner scanner =  new Scanner(System.in);
		XuLy xuLy = new XuLy("danhSachNV.dat");
		do {
			System.out.println("\nCÔNG TY ĐA QUỐC GIA");
			System.out.println("   Chọn 1 - Thêm mới nhân sự ");
			System.out.println("   Chọn 2 - Liệt kê tất cả nhân sự trong công ty ");
			System.out.println("   Chọn 3 - Liệt kê theo đối tượng ");
			System.out.println("   Chọn 4 - Tìm kiếm theo họ và tên ");
			System.out.println("   Chọn 5 - Tìm kiếm theo tên ");
			System.out.println("   Chọn 6 - Tìm kiếm theo mã nhân viên ");
			System.out.println("   Chọn 7 - Sửa thông tin nhân sự ");
			System.out.println("   Chọn 8 - Xoá hồ sơ nhân sự đã thôi việc ");
			System.out.println("   Chọn 9 - Liệt kê tất cả nhân sự theo tên(sắp xếp theo thứ tự alphabet)");
			System.out.println("   Chọn 10 - Liệt kê theo năm sinh ");
			System.out.println("   Chọn 11 - Tính tổng lương tháng của từng loại đối tượng ");
			System.out.println("   Chọn 12 - Tính lương trung bình của cả công ty ");
			System.out.println("   Chọn 13 - Tính lương trung bình của từng loại đối tượng ");
			System.out.println("   Chọn 14 - Cho biết độ tuổi trung bình của toàn công ty ");
			System.out.println("   Chọn 15 - Cho biết người trẻ nhất người lớn tuổi nhất ");
			System.out.println("   Chọn 16 - Thoát khỏi chương trình ");
				

			System.out.print("Bạn chọn mục số: ");
			String chon = scanner.nextLine();
			switch (chon.trim()) {
			case "1":{
				System.out.println("Thêm mới nhân sư ");
				System.out.println("   1. Thêm mới Kỹ sư");
				System.out.println("   2. Thêm mới Công nhân");
				System.out.println("   3. Thêm mới Nhân viên");
				System.out.println("   4. Thêm mới Chuyên gia nước ngoài");
				System.out.println("   5. Thêm mới Thực tập sinh");
				System.out.println("   6. Thêm mới Cán bộ quản lý");
				System.out.println("   7. Thêm mới Lao động phổ thông");
				System.out.println("   8. Thêm mới Người làm việc bán thời gian");
				System.out.println("   9. Thêm mới Nhân sự thử việc");

				System.out.print("Bạn chọn mục số: ");
				String themMoi = scanner.nextLine();
				switch (themMoi) {
				case "1": {
					System.out.println("Thêm mới Kỹ sư");
					System.out.print("Nhâp tên: ");
					String hoTen = scanner.nextLine();
						
					System.out.print("Nhập năm sinh: ");
					int namSinh = scanner.nextInt();
					scanner.nextLine();
						
					System.out.print("Nhập giới tính: ");
					String gioiTinh = scanner.nextLine();
						
					System.out.print("Số điện thoại: ");
					String soDienThoai = scanner.nextLine();
					
					System.out.print("Mã nhân viên: ");
					String maNhanVien = scanner.nextLine();
						
					System.out.print("Chuyên ngành: ");
					String chuyenNganh = scanner.nextLine();
						
					System.out.print("Nhập lương: ");
					double luong = scanner.nextInt();
					scanner.nextLine();
						
					ConNguoi kySu = new KySu(hoTen, namSinh, gioiTinh, soDienThoai,maNhanVien,luong,chuyenNganh);
					System.out.println(kySu.toString());
					if(xuLy.themMoiNhanSu(kySu))
						System.out.println("Thêm mói thành công và đã lưu vào tập tin. ");
					else
						System.out.print("Không thể thêm mới. mã lỗi [02]. " + " Hãy khởi động và chạy lại phần mềm, " + "nếu lỗi vẫn còn sảy ra hãy liên hệ ... ");
					break;
						
						
				}
				case "2":{
					System.out.println("Thêm mới Công nhân");
					System.out.print("Nhâp tên: ");
					String hoTen = scanner.nextLine();
						
					System.out.print("Nhập năm sinh: ");
					int namSinh = scanner.nextInt();
					scanner.nextLine();
						
					System.out.print("Nhập giới tính: ");
					String gioiTinh = scanner.nextLine();
						
					System.out.print("Số điện thoại: ");
					String soDienThoai = scanner.nextLine();
						
					System.out.print("Mã nhân viên: ");
					String maNhanVien = scanner.nextLine();
						
					System.out.print("Bậc nghề: ");
					int bacNghe = scanner.nextInt();
					scanner.nextLine();
						
					System.out.print("Nhập lương: ");
					double luong = scanner.nextInt();
					scanner.nextLine();
						
					ConNguoi congNhan = new CongNhan(hoTen, namSinh, gioiTinh, soDienThoai, bacNghe, maNhanVien, luong);
					System.out.print(congNhan.toString());
					if(xuLy.themMoiNhanSu(congNhan))
						System.out.println("Thêm mói thành công và đã lưu vào tập tin. ");
					else
						System.out.println("Không thể thêm mới. mã lỗi [03]. " + " Hãy khởi động và chạy lại phần mềm, " + "nếu lỗi vẫn còn sảy ra hãy liên hệ ... ");
					break;
				}
				case "3": {
					System.out.print("Thêm mới nhân viên ");
					System.out.print("Nhập tên: ");
					String hoTen = scanner.nextLine();
					
					System.out.print("Nhập năm sinh: ");
					int namSinh = scanner.nextInt();
					scanner.nextLine();
					
					System.out.print("Nhâp giới tính: ");
					String gioiTinh = scanner.nextLine();
					
					System.out.print("Số điện thoại: ");
					String soDienThoai = scanner.nextLine();
						
					System.out.print("Mã nhân viên: ");
					String maNhanVien = scanner.nextLine();
						
					System.out.print("Công việc: ");
					String congViecChinh = scanner.nextLine();
						
					System.out.print("Nhập lương: ");
					double luong = scanner.nextInt();
					scanner.nextLine();
						
					ConNguoi nhanVien =  new NhanVien(hoTen, namSinh, gioiTinh, soDienThoai, maNhanVien, luong, congViecChinh);
					System.out.print(nhanVien.toString());
					if(xuLy.themMoiNhanSu(nhanVien))
						System.out.println("Thêm mói thành công và đã lưu vào tập tin. ");
					else
						System.out.println("Không thể thêm mới. mã lỗi [04]. " + " Hãy khởi động và chạy lại phần mềm, " + "nếu lỗi vẫn còn sảy ra hãy liên hệ ... ");
					break;
				}
				case "4": {
					System.out.print("Thêm mới chuyên gia nước ngoài ");
					System.out.print("Nhập tên: ");
					String hoTen = scanner.nextLine();
						
					System.out.print("Nhập năm sinh: ");
					int namSinh = scanner.nextInt();
					scanner.nextLine();
						
					System.out.print("Nhâp giới tính: ");
					String gioiTinh = scanner.nextLine();
						
					System.out.print("Số điện thoại: ");
					String soDienThoai = scanner.nextLine();
						
					System.out.print("Mã nhân viên: ");
					String maNhanVien = scanner.nextLine();
						
					System.out.print("Quốc tịch: ");
					String quocTich = scanner.nextLine();
						
					System.out.print("Kinh nghiệm: ");
					int kinhNghiem = scanner.nextInt();
					scanner.nextLine();
						
					System.out.print("Lĩnh vực chuyên môn: ");
					String linhVucChuyenMon = scanner.nextLine();
						
					System.out.print("Nhập lương: ");
					double luong = scanner.nextInt();
					scanner.nextLine();
						
					ConNguoi chuyenGiaNuocNgoai = new ChuyenGiaNuocNgoai(hoTen, namSinh, gioiTinh, soDienThoai, maNhanVien, luong, quocTich, kinhNghiem, linhVucChuyenMon);
					System.out.print(chuyenGiaNuocNgoai.toString());
					if(xuLy.themMoiNhanSu(chuyenGiaNuocNgoai))
						System.out.println("Thêm mói thành công và đã lưu vào tập tin. ");
					else
						System.out.println("Không thể thêm mới. mã lỗi [04]. " + " Hãy khởi động và chạy lại phần mềm, " + "nếu lỗi vẫn còn sảy ra hãy liên hệ ... ");
					break;
				}
				case "5": {
					System.out.print("Thêm mới thực tập sinh ");
					System.out.print("Nhập tên: ");
					String ten = scanner.nextLine();
						
					System.out.print("Nhập năm sinh: ");
					int namSinh = scanner.nextInt();
					scanner.nextLine();
						
					System.out.print("Nhâp giới tính: ");
					String gioiTinh = scanner.nextLine();
						
					System.out.print("Số điện thoại: ");
					String soDienThoai = scanner.nextLine();
						
					System.out.print("Mã nhân viên: ");
					String maNhanVien = scanner.nextLine();
						
					System.out.print("Trường học: ");
					String truongHoc = scanner.nextLine();
						
					System.out.print("Thời gian thực tập: ");
					int thoiGianThucTap = scanner.nextInt();
					scanner.nextLine();
						
					System.out.print("Chuyên ngành học: ");
					String chuyenNganhHoc = scanner.nextLine();
						
					System.out.print("Nhập lương: ");
					double luong = scanner.nextInt();
					scanner.nextLine();
						
					ConNguoi thucTapSinh = new ThucTapSinh(ten, namSinh, gioiTinh, soDienThoai, maNhanVien, luong, truongHoc, thoiGianThucTap, chuyenNganhHoc);
					System.out.print(thucTapSinh.toString());
					if(xuLy.themMoiNhanSu(thucTapSinh))
						System.out.println("Thêm mói thành công và đã lưu vào tập tin. ");
					else
						System.out.println("Không thể thêm mới. mã lỗi [04]. " + " Hãy khởi động và chạy lại phần mềm, " + "nếu lỗi vẫn còn sảy ra hãy liên hệ ... ");
					break;
				}
				case "6": {
					System.out.print("Thêm mới cán bộ quản lý ");
					System.out.print("Nhập tên: ");
					String ten = scanner.nextLine();
						
					System.out.print("Nhập năm sinh: ");
					int namSinh = scanner.nextInt();
					scanner.nextLine();
						
					System.out.print("Nhâp giới tính: ");
					String gioiTinh = scanner.nextLine();
						
					System.out.print("Số điện thoại: ");
					String soDienThoai = scanner.nextLine();
						
					System.out.print("Mã nhân viên: ");
					String maNhanVien = scanner.nextLine();
						
					System.out.print("Phòng ban: ");
					String phongBan = scanner.nextLine();
						
					System.out.print("Mức thưởng: ");
					int mucThuong = scanner.nextInt();
					scanner.nextLine();
						
					System.out.print("Nhập lương: ");
					double luong = scanner.nextInt();
					scanner.nextLine();
						
					ConNguoi canBoQuanLy = new CanBoQuanLi(ten, namSinh, gioiTinh, soDienThoai, maNhanVien, luong, phongBan, mucThuong);
					System.out.print(canBoQuanLy.toString());
					if(xuLy.themMoiNhanSu(canBoQuanLy))
						System.out.println("Thêm mói thành công và đã lưu vào tập tin. ");
					else
						System.out.println("Không thể thêm mới. mã lỗi [04]. " + " Hãy khởi động và chạy lại phần mềm, " + "nếu lỗi vẫn còn sảy ra hãy liên hệ ... ");
					break;
				}
				case "7": {
					System.out.print("Thêm mới lao động phổ thông ");
					System.out.print("Nhập tên: ");
					String ten = scanner.nextLine();
						
					System.out.print("Nhập năm sinh: ");
					int namSinh = scanner.nextInt();
					scanner.nextLine();
						
					System.out.print("Nhâp giới tính: ");
					String gioiTinh = scanner.nextLine();
						
					System.out.print("Số điện thoại: ");
					String soDienThoai = scanner.nextLine();
						
					System.out.print("Mã nhân viên: ");
					String maNhanVien = scanner.nextLine();
						
					System.out.print("Loại công việc: ");
					String loaiCongViec = scanner.nextLine();
						
					System.out.print("Mức lương: ");
					int mucLuong = scanner.nextInt();
					scanner.nextLine();
						
					System.out.print("Nhập lương: ");
					double luong = scanner.nextInt();
					scanner.nextLine();
						
					ConNguoi laoDongPhoThong = new LaoDongPhoThong(ten, namSinh, gioiTinh, soDienThoai, maNhanVien, luong, loaiCongViec, mucLuong);
					System.out.print(laoDongPhoThong.toString());
					if(xuLy.themMoiNhanSu(laoDongPhoThong))
						System.out.println("Thêm mói thành công và đã lưu vào tập tin. ");
					else
						System.out.println("Không thể thêm mới. mã lỗi [04]. " + " Hãy khởi động và chạy lại phần mềm, " + "nếu lỗi vẫn còn sảy ra hãy liên hệ ... ");
					break;
				}
				case "8": {
					System.out.print("Thêm mới người làm việc bán thời gian ");
					System.out.print("Nhập tên: ");
					String ten = scanner.nextLine();
						
					System.out.print("Nhập năm sinh: ");
					int namSinh = scanner.nextInt();
					scanner.nextLine();
						
					System.out.print("Nhâp giới tính: ");
					String gioiTinh = scanner.nextLine();
					
					System.out.print("Số điện thoại: ");
					String soDienThoai = scanner.nextLine();
						
					System.out.print("Mã nhân viên: ");
					String maNhanVien = scanner.nextLine();
						
					System.out.print("Giờ làm việc: ");
					int gioLamViec = scanner.nextInt();
					scanner.nextLine();
						
					System.out.print("Lương theo giờ: ");
					int luongTheoGio = scanner.nextInt();
					scanner.nextLine();
						
					System.out.print("Nhập lương: ");
					double luong = scanner.nextInt();
					scanner.nextLine();
						
					ConNguoi NhanVienPartTime = new NhanVienPartTime(ten, namSinh, gioiTinh, soDienThoai, maNhanVien, luong, gioLamViec, luongTheoGio);
					System.out.print(NhanVienPartTime.toString());
					if(xuLy.themMoiNhanSu(NhanVienPartTime))
						System.out.println("Thêm mói thành công và đã lưu vào tập tin. ");
					else
						System.out.println("Không thể thêm mới. mã lỗi [04]. " + " Hãy khởi động và chạy lại phần mềm, " + "nếu lỗi vẫn còn sảy ra hãy liên hệ ... ");
					break;
				}
				case "9": {
					System.out.print("Thêm mới nhân sự thử việc ");
					System.out.print("Nhập tên: ");
					String ten = scanner.nextLine();
						
					System.out.print("Nhập năm sinh: ");
					int namSinh = scanner.nextInt();
					scanner.nextLine();
						
					System.out.print("Nhâp giới tính: ");
					String gioiTinh = scanner.nextLine();
						
					System.out.print("Số điện thoại: ");
					String soDienThoai = scanner.nextLine();
						
					System.out.print("Mã nhân viên: ");
					String maNhanVien = scanner.nextLine();
						
					System.out.print("Thời gian thử việc: ");
					int thoiGianThuViec = scanner.nextInt();
					scanner.nextLine();
						
					System.out.print("Lương thử việc: ");
					int luongThuViec = scanner.nextInt();
					scanner.nextLine();
						
					System.out.print("Nhập lương: ");
					double luong = scanner.nextInt();
					scanner.nextLine();
						
					ConNguoi nhanSuThuViec = new NhanSuThuViec(ten, namSinh, gioiTinh, soDienThoai, maNhanVien, luong, thoiGianThuViec, luongThuViec);
					System.out.print(nhanSuThuViec.toString());
					if(xuLy.themMoiNhanSu(nhanSuThuViec))
						System.out.println("Thêm mói thành công và đã lưu vào tập tin. ");
					else
						System.out.println("Không thể thêm mới. mã lỗi [04]. " + " Hãy khởi động và chạy lại phần mềm, " + "nếu lỗi vẫn còn sảy ra hãy liên hệ ... ");
					break;
				}
				default:
					System.out.println("Bạn chọn sai. ");
					break;
				}
				break;
			}
			case "2": {
				System.out.println("Liệt kê thông tin nhân sư ");
				xuLy.lietKeThongTinNhanSu();
				break;
			}
			case "3": {
				System.out.println("Liệt kê thông tin nhân sự");            
			    System.out.println("Nhập vào đối tượng cần tìm: ");
				    
			    // Nhập vào từ khóa để tìm kiếm
			    String keyword = scanner.nextLine();
			    keyword = keyword.trim(); // Loại bỏ khoảng trắng thừa

				// Gọi phương thức lietKeTheoDoiTuong và truyền từ khóa vào
			    xuLy.lietKeThongTinNhanSu(xuLy.lietKeTheoDoiTuong(keyword));
			    break;
			}
			case "4": {
				System.out.println("Tìm theo họ và tên ");
				System.out.print("Nhập vào họ và tên cần tìm: ");
				String hoTen = scanner.nextLine();
				hoTen = hoTen.trim();
					
				xuLy.lietKeThongTinNhanSu(xuLy.timTheoHoTen(hoTen));
				break;
			}
			case "5": {
				System.out.println("Tìm theo tên ");
				System.out.print("Nhập vào tên cần tìm: ");
				String hoTen = scanner.nextLine();
				hoTen = hoTen.trim();
					
				xuLy.lietKeThongTinNhanSu(xuLy.timTheoTen(hoTen));
				break;
			}
			case "6": {
				System.out.println("Tìm theo mã nhân viên ");
				System.out.print("Nhập vào mã nhân viên cần tìm: ");
				String maNhanVien = scanner.nextLine();
				maNhanVien = maNhanVien.trim();
					
				xuLy.lietKeThongTinNhanSu(xuLy.timTheoMaNhanVien(maNhanVien));
				break;
			}
			case"7": {
				System.out.println("Sửa thông tin nhân sự theo số điện thoại");
				System.out.print("Nhập Số Điện Thoại cần tìm: ");
				String soDienThoai = scanner.nextLine();
				soDienThoai = soDienThoai.trim(); // Loại bỏ khoảng trắng thừa

				
				if (xuLy.suaTheoSoDienThoai(soDienThoai)) 
			    System.out.println("Sửa thông tin nhân sự thành công");
			 	else 
			    System.out.println("Sửa thông tin nhân sự không thành công"
			            + "(do không tồn tại số điện thoại này hoặc lỗi khi lưu lại)");
				
				break;
			}
			case "8": {
				System.out.println("Xoá nhân sự theo số Diện Thoại ");
				System.out.print("Nhập Số Điện Thoại cần tìm: ");
				String soDienThoai = scanner.nextLine();
				soDienThoai = soDienThoai.trim();
					
					
				if(xuLy.xoaTheoSoDienThoai(soDienThoai))
				System.out.println("Xoá nhân  sự thành công");
				else
					System.out.println("Xoá nhân sự không thành công"
							+"(do không tồn tại số điện thoại này hoặc lỗi khi lưu lại)");
				break;
			}
			case "9": {
				System.out.println("Liệt kê thông tin nhân sự:");
			  
				
				xuLy.lietKeThongTinNhanSuTheoTen(); // Gọi phương thức liệt kê nhân sự theo tên
			    break;
			}
			case "10": {
				System.out.println("Liệt kê thông tin nhân sự theo năm sinh:");
			    xuLy.lietKeThongTinNhanSuTheoNamSinh((byte) 0);  
			    break;
			}
			case "11": {
				System.out.println("Liệt kê thông tin nhân sự");            
			    System.out.println("Nhập vào đối tượng cần tìm: ");
				    
			    // Nhập vào từ khóa để tìm kiếm
			    String keyword = scanner.nextLine();
			    keyword = keyword.trim(); // Loại bỏ khoảng trắng thừa

				// Gọi phương thức lietKeTheoDoiTuong và truyền từ khóa vào
			    xuLy.lietKeTheoDoiTuongVoiTongLuong(keyword);
			    break;
			}
			case "12": {
				System.out.println("Liệt kê thông tin nhân sự");

			   

			    // Gọi phương thức lietKeTheoDoiTuongVoiLuongTrungBinhCaCongTy và truyền từ khóa vào
			    xuLy.lietKeTheoDoiTuongVoiLuongTrungBinhCaCongTy();
			    break;	
			}
			case "13": {
				System.out.println("Liệt kê thông tin nhân sự");            
			    System.out.println("Nhập vào đối tượng cần tìm: ");
				    
			    // Nhập vào từ khóa để tìm kiếm
			    String keyword = scanner.nextLine();
			    keyword = keyword.trim(); // Loại bỏ khoảng trắng thừa

				// Gọi phương thức lietKeTheoDoiTuong và truyền từ khóa vào
			    xuLy.lietKeTheoDoiTuongVoiLuongTrungBinh(keyword);
			    break;
			}
			case "14": {
				System.out.println("Cho biết độ tuổi trung bình của toàn công ty:");
				xuLy.lietKeDoTuoiTrungBinh();  
			    break;
			}
			case "15": {
				System.out.println("Cho biết người trẻ nhất người lớn tuổi nhất:");
				xuLy.lietKeThongTinNhanSuTheoTuoi();  
			    break;
			}
			case "16": {
				System.out.println("Đã Thoát Khỏi chương trình. ");
				scanner.close();
				return;
			}
				
			default:
				System.out.print("Bạn chọn sai. Chỉ được chọn cấc số như trên menu. Mời chọn lại...");
				continue;
			}	
		}while (true);
	}
}




