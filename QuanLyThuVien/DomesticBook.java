package QuanLyThuVien;

public class DomesticBook extends Book {
    private int hanMuonNgay;
    private static final BookType DOMESTIC_TYPE = new BookType("Sach trong nuoc", 2000.0);

    public DomesticBook(String maSach, String tenSach, String tacGia, String ngayMuon,
                        int soLuongMuon, double donGia, int hanMuonNgay, int soNgayTre) {
        super(maSach, tenSach, tacGia, ngayMuon, soLuongMuon, donGia, soNgayTre);
        if (hanMuonNgay <= 0) {
            throw new IllegalArgumentException("Han muon (ngay) phai lon hon 0.");
        }
        this.hanMuonNgay = hanMuonNgay;
    }

    public int getHanMuonNgay() {
        return hanMuonNgay;
    }

    @Override
    public BookType getBookType() {
        return DOMESTIC_TYPE;
    }

    @Override
    public double tinhPhiMuon() {
        return tinhPhiQuaHelper();
    }

    @Override
    public String toString() {
        return super.toString() + String.format(" | Han muon: %d ngay", hanMuonNgay);
    }
}