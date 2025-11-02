import java.util.Scanner;

public class AcademicSupportSystem
{
    private InputReader reader;
    private Responder responder;

    public AcademicSupportSystem()
    {
        reader = new InputReader();
        responder = new Responder(); 
    }

    public void startSupport()
    {
        System.out.println("--- Selamat Datang di Sistem Dukungan Akademik (FRS) ---");
        System.out.println("Anda dapat bertanya mengenai FRS, jadwal, dosen, dll.");
        System.out.println("(ketik 'exit' jika telah selesai)");
        
        String report;
        do {
            System.out.println("\nApa permasalahan yang sedang dihadapi?");
            report = reader.getInput();
            
            if (!report.equalsIgnoreCase("exit")) {
                processRequest(report);
            }
        } while (!report.equalsIgnoreCase("exit"));
        
        System.out.println("Terima kasih telah menghubungi layanan kami.");
    }

    private void processRequest(String request)
    {
        String response = responder.generateResponse(request);
        System.out.println("-> Solusi Sistem: " + response);
        
        logInteraction(request, response);
    }
    
    private void logInteraction(String input, String output)
    {
        System.out.println("[LOG INTERAKSI] Permintaan dicatat sebagai bagian dari sesi dukungan."); 
    }

    public static void main(String[] args) {
        AcademicSupportSystem as = new AcademicSupportSystem();
        as.startSupport();
    }
}