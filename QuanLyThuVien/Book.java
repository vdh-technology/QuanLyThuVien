package QuanLyThuVien;

import java.util.Locale;

public abstract class Book {
    private String maSach;
    private String tenSach;
    private String tacGia;
    private String ngayMuon;
    private int soLuongMuon;
    private double donGia;
    private int soNgayTre;
    private final TinhPhiMuon tinhPhiMuonHelper = new TinhPhiMuon();

    public Book(String maSach, String tenSach, String tacGia, String ngayMuon,
                int soLuongMuon, double donGia, int soNgayTre) {
        if (maSach == null || maSach.trim().isEmpty()) {
            throw new IllegalArgumentException("Ma sach khong duoc de trong.");
        }
        if (tenSach == null || tenSach.trim().isEmpty()) {
            throw new IllegalArgumentException("Ten sach khong duoc de trong.");
        }
        if (tacGia == null || tacGia.trim().isEmpty()) {
            throw new IllegalArgumentException("Tac gia khong duoc de trong.");
        }
        if (ngayMuon == null || ngayMuon.trim().isEmpty()) {
            throw new IllegalArgumentException("Ngay muon khong duoc de trong.");
        }
        if (soLuongMuon <= 0) {
            throw new IllegalArgumentException("So luong muon phai lon hon 0.");
        }
        if (donGia < 0) {
            throw new IllegalArgumentException("Don gia khong duoc am.");
        }
        if (soNgayTre < 0) {
            throw new IllegalArgumentException("So ngay tre khong duoc am.");
        }

        this.maSach = maSach.trim();
        this.tenSach = tenSach.trim();
        this.tacGia = tacGia.trim();
        this.ngayMuon = ngayMuon.trim();
        this.soLuongMuon = soLuongMuon;
        this.donGia = donGia;
        this.soNgayTre = soNgayTre;
    }

    public String getMaSach() {
        return maSach;
    }

    public String getTenSach() {
        return tenSach;
    }

    public String getTacGia() {
        return tacGia;
    }

    public String getNgayMuon() {
        return ngayMuon;
    }

    public int getSoLuongMuon() {
        return soLuongMuon;
    }

    public double getDonGia() {
        return donGia;
    }

    public int getSoNgayTre() {
        return soNgayTre;
    }

    protected double tinhPhiQuaHelper() {
        return tinhPhiMuonHelper.tinhPhi(this);
    }

    public abstract BookType getBookType();

    public abstract double tinhPhiMuon();

    @Override
    public String toString() {
        return String.format(Locale.US,
                "[%s] Ma: %s | Ten: %s | Tac gia: %s | Ngay muon: %s | SL: %d | Don gia: %.0f | Tre: %d ngay | Phi: %.0f VND",
                getBookType().getTenLoai(), maSach, tenSach, tacGia, ngayMuon,
                soLuongMuon, donGia, soNgayTre, tinhPhiMuon());
    }
}