package QuanLyThuVien;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class LibraryManager {
    private final List<Book> danhSach = new ArrayList<>();

    public void themBook(Book book) {
        if (book == null) {
            throw new IllegalArgumentException("Khong the them sach null.");
        }
        danhSach.add(book);
    }

    public boolean isEmpty() {
        return danhSach.isEmpty();
    }

    public List<Book> getDanhSach() {
        return Collections.unmodifiableList(danhSach);
    }

    public List<Book> timTheoTacGia(String tenTacGia) {
        if (tenTacGia == null || tenTacGia.trim().isEmpty()) {
            throw new IllegalArgumentException("Ten tac gia khong duoc de trong.");
        }
        List<Book> ketQua = new ArrayList<>();
        String key = tenTacGia.trim().toLowerCase();
        for (Book b : danhSach) {
            if (b.getTacGia().toLowerCase().contains(key)) {
                ketQua.add(b);
            }
        }
        return ketQua;
    }

    public int tongSoLuongSachTrongNuoc() {
        int tong = 0;
        for (Book b : danhSach) {
            if (b instanceof DomesticBook) {
                tong += b.getSoLuongMuon();
            }
        }
        return tong;
    }

    public int tongSoLuongSachNuocNgoai() {
        int tong = 0;
        for (Book b : danhSach) {
            if (b instanceof ForeignBook) {
                tong += b.getSoLuongMuon();
            }
        }
        return tong;
    }

    public Book timHopDongPhiCaoNhat() {
        if (danhSach.isEmpty()) {
            throw new IllegalStateException("Danh sach dang rong.");
        }
        Book max = danhSach.get(0);
        for (Book b : danhSach) {
            if (b.tinhPhiMuon() > max.tinhPhiMuon()) {
                max = b;
            }
        }
        return max;
    }

    public double trungBinhPhiSachNuocNgoai() {
        double tongPhi = 0.0;
        int soHopDong = 0;
        for (Book b : danhSach) {
            if (b instanceof ForeignBook) {
                tongPhi += b.tinhPhiMuon();
                soHopDong++;
            }
        }
        if (soHopDong == 0) {
            throw new IllegalStateException("Khong co sach nuoc ngoai nao trong danh sach.");
        }
        return tongPhi / soHopDong;
    }

    public void hienThiTatCa() {
        if (danhSach.isEmpty()) {
            System.out.println("Danh sach dang rong.");
            return;
        }
        for (int i = 0; i < danhSach.size(); i++) {
            System.out.println((i + 1) + ". " + danhSach.get(i));
        }
    }
}