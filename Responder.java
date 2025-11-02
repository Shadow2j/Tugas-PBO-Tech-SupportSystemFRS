import java.util.Map;
import java.util.HashMap;
import java.util.Random;

public class Responder
{
    private Map<String, String> responses;
    private Random random;

    public Responder()
    {
        responses = new HashMap<>();
        random = new Random();
        
        responses.put("frs", "FRS bisa diisi melalui portal akademik. Pastikan jadwal pengisian sudah dibuka.");
        responses.put("dosen", "Silakan cek nama dosen pengampu di jadwal mata kuliah atau hubungi bagian akademik.");
        responses.put("jadwal", "Jadwal kuliah dapat dilihat di portal mahasiswa atau papan pengumuman jurusan.");
        responses.put("bentrok", "Jika jadwal bentrok, coba ubah salah satu mata kuliah ke kelas paralel lain.");
        responses.put("batal", "Pembatalan mata kuliah bisa dilakukan dengan memilih drop di mata kuliah yang telah diambil.");
        responses.put("prasyarat", "Pastikan Anda sudah memenuhi mata kuliah prasyarat sebelum mengambil yang ini.");
        responses.put("penuh", "Jika kelas penuh, hubungi dosen pengampu atau bagian akademik untuk solusi.");
        responses.put("tambah", "Penambahan mata kuliah bisa dilakukan selama periode revisi FRS.");
        responses.put("kuota", "Kuota kelas diatur oleh sistem. Coba cek kembali di jam berbeda.");
        responses.put("nilai", "Nilai akan muncul setelah dosen menginput di sistem akademik.");
    }

    public String generateResponse(String userInput)
    {
        String[] words = userInput.toLowerCase().split("\\s+");
        for (String w : words) {
            if (responses.containsKey(w)) {
                return responses.get(w);
            }
        }
        
        String[] generic = {
            "Coba jelaskan lebih rinci. Saya dapat membantu dengan kata kunci FRS, Dosen, Jadwal, Kuota, atau Nilai.",
            "Saya belum mengerti, bisakah Anda ulangi? Fokuskan pada satu masalah pendaftaran FRS Anda.",
            "Bisakah Anda memberi detail lebih lanjut?"
        };
        return generic[random.nextInt(generic.length)];
    }
}