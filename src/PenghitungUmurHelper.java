import java.time.LocalDate;
import java.time.Period;

public class PenghitungUmurHelper {

    // Menghitung umur secara detail (tahun, bulan, hari)
    public String hitungUmurDetail(LocalDate lahir, LocalDate sekarang) {
    if (sekarang.isBefore(lahir)) {
        return "Tanggal lahir tidak valid";
    }

    Period period = Period.between(lahir, sekarang);
    int tahun = period.getYears();
    int bulan = period.getMonths();
    int hari = period.getDays();

    // Koreksi jika jumlah hari negatif
    if (hari < 0) {
        LocalDate temp = sekarang.minusMonths(1);
        hari = sekarang.getDayOfMonth() + (temp.lengthOfMonth() - lahir.getDayOfMonth());
        bulan -= 1;
    }

    // Koreksi jika bulan negatif
    if (bulan < 0) {
        bulan += 12;
        tahun -= 1;
    }

    return tahun + " tahun, " + bulan + " bulan, " + hari + " hari";
}


    // Menghitung hari ulang tahun berikutnya
    public LocalDate hariUlangTahunBerikutnya(LocalDate lahir, LocalDate sekarang) {
        LocalDate ulangTahun = lahir.withYear(sekarang.getYear());
        if (!ulangTahun.isAfter(sekarang)) {
            ulangTahun = ulangTahun.plusYears(1);
        }
        return ulangTahun;
    }

    // Menerjemahkan nama hari ke Bahasa Indonesia
    public String getDayOfWeekInIndonesian(LocalDate date) {
        switch (date.getDayOfWeek()) {
            case MONDAY: return "Senin";
            case TUESDAY: return "Selasa";
            case WEDNESDAY: return "Rabu";
            case THURSDAY: return "Kamis";
            case FRIDAY: return "Jumat";
            case SATURDAY: return "Sabtu";
            case SUNDAY: return "Minggu";
            default: return "";
        }
    }
}
