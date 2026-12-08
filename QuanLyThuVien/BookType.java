package QuanLyThuVien;

public class BookType {
    private String tenLoai;
    private double tienPhatMoiNgay;

    public BookType(String tenLoai, double tienPhatMoiNgay) {
        if (tenLoai == null || tenLoai.trim().isEmpty()) {
            throw new IllegalArgumentException("Ten loai sach khong duoc de trong.");
        }
        if (tienPhatMoiNgay < 0) {
            throw new IllegalArgumentException("Tien phat moi ngay khong duoc am.");
        }
        this.tenLoai = tenLoai.trim();
        this.tienPhatMoiNgay = tienPhatMoiNgay;
    }

    public String getTenLoai() {
        return tenLoai;
    }

    public double getTienPhatMoiNgay() {
        return tienPhatMoiNgay;
    }

    @Override
    public String toString() {
        return tenLoai;
    }
}