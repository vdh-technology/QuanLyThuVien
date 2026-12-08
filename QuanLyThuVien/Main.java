package QuanLyThuVien;

import java.util.List;
import java.util.Locale;
import java.util.Scanner;

public class Main {
    private static int nhapSoNguyen(Scanner sc, String prompt, Integer min, Integer max) {
        while (true) {
            System.out.print(prompt);
            String input = sc.nextLine().trim();
            try {
                int val = Integer.parseInt(input);
                if (min != null && val < min) {
                    System.out.println("[Loi] Gia tri phai >= " + min + ".");
                    continue;
                }
                if (max != null && val > max) {
                    System.out.println("[Loi] Gia tri phai <= " + max + ".");
                    continue;
                }
                return val;
            } catch (NumberFormatException e) {
                System.out.println("[Loi] Vui long nhap so nguyen hop le.");
            }
        }
    }

    private static double nhapSoThuc(Scanner sc, String prompt, Double min) {
        while (true) {
            System.out.print(prompt);
            String input = sc.nextLine().trim().replace(',', '.');
            try {
                double val = Double.parseDouble(input);
                if (Double.isNaN(val) || Double.isInfinite(val)) {
                    System.out.println("[Loi] So khong hop le.");
                    continue;
                }
                if (min != null && val < min) {
                    System.out.println("[Loi] Gia tri phai >= " + min + ".");
                    continue;
                }
                return val;
            } catch (NumberFormatException e) {
                System.out.println("[Loi] Vui long nhap so thuc hop le.");
            }
        }
    }

    private static String nhapChuoi(Scanner sc, String prompt) {
        while (true) {
            System.out.print(prompt);
            String s = sc.nextLine().trim();
            if (!s.isEmpty()) {
                return s;
            }
            System.out.println("[Loi] Khong duoc de trong.");
        }
    }

    private static void chucNang1NhapSach(Scanner sc, LibraryManager manager) {
        int n = nhapSoNguyen(sc, "Nhap so luong phieu muon: ", 1, 1000);
        for (int i = 0; i < n; i++) {
            System.out.println("\n--- Phieu thu " + (i + 1) + " ---");
            try {
                int loai = nhapSoNguyen(sc, "Loai sach (1: Trong nuoc, 2: Nuoc ngoai): ", 1, 2);
                String ma = nhapChuoi(sc, "Ma sach: ");
                String ten = nhapChuoi(sc, "Ten sach: ");
                String tacGia = nhapChuoi(sc, "Tac gia: ");
                String ngayMuon = nhapChuoi(sc, "Ngay muon: ");
                int sl = nhapSoNguyen(sc, "So luong muon: ", 1, null);
                double donGia = nhapSoThuc(sc, "Don gia: ", 0.0);
                int tre = nhapSoNguyen(sc, "So ngay tre: ", 0, null);

                Book book;
                if (loai == 1) {
                    int hanMuon = nhapSoNguyen(sc, "Han muon (ngay): ", 1, null);
                    book = new DomesticBook(ma, ten, tacGia, ngayMuon, sl, donGia, hanMuon, tre);
                } else {
                    String quocGia = nhapChuoi(sc, "Quoc gia: ");
                    book = new ForeignBook(ma, ten, tacGia, quocGia, ngayMuon, sl, donGia, tre);
                }
                manager.themBook(book);
                System.out.println("Da them thanh cong.");
            } catch (IllegalArgumentException e) {
                System.out.println("[Loi du lieu] " + e.getMessage());
            } catch (Exception e) {
                System.out.println("[Loi] " + e.getMessage());
            }
        }
    }

    private static void chucNang2TimTacGia(Scanner sc, LibraryManager manager) {
        try {
            if (manager.isEmpty()) {
                System.out.println("Danh sach rong.");
                return;
            }
            String key = nhapChuoi(sc, "Nhap ten tac gia can tim: ");
            List<Book> kq = manager.timTheoTacGia(key);
            if (kq.isEmpty()) {
                System.out.println("Khong tim thay sach phu hop.");
            } else {
                for (Book b : kq) {
                    System.out.println(" - " + b);
                }
            }
        } catch (IllegalArgumentException e) {
            System.out.println("[Loi] " + e.getMessage());
        }
    }

    private static void chucNang3TongTheoLoai(LibraryManager manager) {
        System.out.println("Tong so luong sach trong nuoc: " + manager.tongSoLuongSachTrongNuoc());
        System.out.println("Tong so luong sach nuoc ngoai: " + manager.tongSoLuongSachNuocNgoai());
    }

    private static void chucNang4HopDongPhiCaoNhat(LibraryManager manager) {
        try {
            System.out.println(manager.timHopDongPhiCaoNhat());
        } catch (IllegalStateException e) {
            System.out.println("[Thong bao] " + e.getMessage());
        }
    }

    private static void chucNang5TrungBinhPhiNuocNgoai(LibraryManager manager) {
        try {
            double tb = manager.trungBinhPhiSachNuocNgoai();
            System.out.printf(Locale.US, "Trung binh phi muon sach nuoc ngoai: %.2f VND%n", tb);
        } catch (IllegalStateException e) {
            System.out.println("[Thong bao] " + e.getMessage());
        }
    }

    private static void chucNang6NapDuLieuMau(LibraryManager manager) {
        try {
            manager.themBook(new DomesticBook("TN01", "OOP Java", "Nguyen Van A", "01/11/2026", 2, 15000, 14, 0));
            manager.themBook(new DomesticBook("TN02", "Cau truc du lieu", "Tran Thi B", "02/11/2026", 3, 20000, 14, 2));
            manager.themBook(new ForeignBook("NN01", "Clean Code", "Robert C. Martin", "My", "03/11/2026", 1, 90000, 1));
            manager.themBook(new ForeignBook("NN02", "Effective Java", "Joshua Bloch", "My", "04/11/2026", 2, 85000, 0));
            System.out.println("Da nap du lieu mau.");
        } catch (Exception e) {
            System.out.println("[Loi] " + e.getMessage());
        }
    }

    private static void chucNang8XemSachTrongNuoc(LibraryManager manager) {
        if (manager.isEmpty()) {
            System.out.println("Danh sach rong.");
            return;
        }
        System.out.println("=== DANH SACH SACH TRONG NUOC ===");
        int stt = 0;
        for (Book b : manager.getDanhSach()) {
            if (b instanceof DomesticBook) {
                stt++;
                System.out.println(stt + ". " + b);
            }
        }
        if (stt == 0) {
            System.out.println("Khong co sach trong nuoc nao.");
        }
    }

    private static void chucNang9XemSachNuocNgoai(LibraryManager manager) {
        if (manager.isEmpty()) {
            System.out.println("Danh sach rong.");
            return;
        }
        System.out.println("=== DANH SACH SACH NUOC NGOAI ===");
        int stt = 0;
        for (Book b : manager.getDanhSach()) {
            if (b instanceof ForeignBook) {
                stt++;
                System.out.println(stt + ". " + b);
            }
        }
        if (stt == 0) {
            System.out.println("Khong co sach nuoc ngoai nao.");
        }
    }

    private static void chucNang10XemTongQuanPhiVaSoLuong(LibraryManager manager) {
        if (manager.isEmpty()) {
            System.out.println("Danh sach rong.");
            return;
        }
        System.out.println("=== TONG QUAN DANH SACH & PHI MUON ===");
        double tongTatCaPhi = 0.0;
        int idx = 0;
        for (Book b : manager.getDanhSach()) {
            idx++;
            double phi = b.tinhPhiMuon();
            tongTatCaPhi += phi;
            System.out.printf(Locale.US, "%d. [%s] %s - Phi: %.0f VND%n",
                    idx, b.getBookType().getTenLoai(), b.getTenSach(), phi);
        }
        System.out.println("----------------------------------------");
        System.out.println("Tong SL sach trong nuoc : " + manager.tongSoLuongSachTrongNuoc());
        System.out.println("Tong SL sach nuoc ngoai : " + manager.tongSoLuongSachNuocNgoai());
        System.out.printf(Locale.US, "Tong phi tat ca phieu   : %.0f VND%n", tongTatCaPhi);
    }

    private static void inMenu() {
        System.out.println("\n===== MENU QUAN LY THU VIEN =====");
        System.out.println("1. Nhap phieu muon sach");
        System.out.println("2. Tim kiem theo ten tac gia");
        System.out.println("3. Tinh tong so luong sach muon theo tung loai");
        System.out.println("4. Tim hop dong co phi muon cao nhat");
        System.out.println("5. Tinh trung binh phi muon sach nuoc ngoai");
        System.out.println("6. Nap du lieu mau");
        System.out.println("7. Xem tat ca phieu muon");
        System.out.println("8. Xem danh sach sach trong nuoc");
        System.out.println("9. Xem danh sach sach nuoc ngoai");
        System.out.println("10. Xem tong quan phi & so luong");
        System.out.println("0. Thoat");
        System.out.println("=================================");
    }

    public static void main(String[] args) {
        LibraryManager manager = new LibraryManager();
        try (Scanner sc = new Scanner(System.in)) {
            boolean tiepTuc = true;
            while (tiepTuc) {
                inMenu();
                int chon = nhapSoNguyen(sc, "Chon chuc nang (0-10): ", 0, 10);
                try {
                    switch (chon) {
                        case 1 -> chucNang1NhapSach(sc, manager);
                        case 2 -> chucNang2TimTacGia(sc, manager);
                        case 3 -> chucNang3TongTheoLoai(manager);
                        case 4 -> chucNang4HopDongPhiCaoNhat(manager);
                        case 5 -> chucNang5TrungBinhPhiNuocNgoai(manager);
                        case 6 -> chucNang6NapDuLieuMau(manager);
                        case 7 -> manager.hienThiTatCa();
                        case 8 -> chucNang8XemSachTrongNuoc(manager);
                        case 9 -> chucNang9XemSachNuocNgoai(manager);
                        case 10 -> chucNang10XemTongQuanPhiVaSoLuong(manager);
                        case 0 -> {
                            tiepTuc = false;
                            System.out.println("Tam biet.");
                        }
                        default -> System.out.println("[Loi] Lua chon khong hop le.");
                    }
                } catch (Exception e) {
                    System.out.println("[Loi ngoai le] " + e.getMessage());
                }
            }
        }
    }
}