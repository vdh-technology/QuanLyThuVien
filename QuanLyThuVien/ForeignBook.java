package QuanLyThuVien;

public class ForeignBook extends Book {
    private String quocGia;
    private static final BookType FOREIGN_TYPE = new BookType("Sach nuoc ngoai", 5000.0);

    public ForeignBook(String maSach, String tenSach, String tacGia, String quocGia,
                       String ngayMuon, int soLuongMuon, double donGia, int soNgayTre) {
        super(maSach, tenSach, tacGia, ngayMuon, soLuongMuon, donGia, soNgayTre);
        if (quocGia == null || quocGia.trim().isEmpty()) {
            throw new IllegalArgumentException("Quoc gia khong duoc de trong.");
        }
        this.quocGia = quocGia.trim();
    }

    public String getQuocGia() {
        return quocGia;
    }

    @Override
    public BookType getBookType() {
        return FOREIGN_TYPE;
    }

    @Override
    public double tinhPhiMuon() {
        return tinhPhiQuaHelper();
    }

    @Override
    public String toString() {
        return super.toString() + String.format(" | Quoc gia: %s", quocGia);
    }
}