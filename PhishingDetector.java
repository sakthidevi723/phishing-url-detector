import java.util.*;
import java.net.*;

public class PhishingDetector {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter URL (with http/https): ");
        String url = sc.nextLine();

        int score = 0;

        try {
            // Extract domain
            URL u = new URL(url);
            String domain = u.getHost();
            System.out.println("Domain: " + domain);

            // Trusted domains list
            String[] trusted = {"amazon.com", "google.com", "facebook.com"};

            boolean isTrusted = false;

            for (String t : trusted) {
                if (domain.contains(t)) {
                    isTrusted = true;
                    break;
                }
            }

            // Check 1: Unknown domain
            if (!isTrusted) {
                System.out.println("⚠ Unknown domain");
                score += 3;
            }

            // Check 2: Suspicious keywords
            if (url.contains("login") || url.contains("verify") || url.contains("update") || url.contains("secure")) {
                System.out.println("⚠ Suspicious keyword found");
                score += 2;
            }

            // Check 3: Long URL
            if (url.length() > 50) {
                System.out.println("⚠ URL too long");
                score += 2;
            }

            // Check 4: Special characters
            if (url.contains("@") || url.contains("-")) {
                System.out.println("⚠ Suspicious symbols in URL");
                score += 1;
            }

            // Final Result
            System.out.println("\n🔍 Risk Score: " + score);

            if (score >= 5) {
                System.out.println("🚨 High Risk: Phishing URL");
            } else if (score >= 3) {
                System.out.println("⚠ Suspicious URL");
            } else {
                System.out.println("✅ Low Risk (Not fully safe)");
            }

        } catch (Exception e) {
            System.out.println("❌ Invalid URL format. Please include http/https");
        }

        sc.close();
    }
}