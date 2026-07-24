package com.association.util;

import jakarta.mail.*;
import jakarta.mail.internet.*;
import java.util.Properties;

public class EmailUtil {

    // ⚠️ CONFIGURE ICI TON EMAIL GMAIL
	private static final String EMAIL_EXPEDITEUR = "bamouhamadou938@gmail.com";
	private static final String MOT_DE_PASSE_APP = "rtorzkzmbpaxboje";
    private static final String NOM_ASSOCIATION = "Association Gestion Cotisations";

    private static Session getSession() {
        Properties props = new Properties();
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true");
        props.put("mail.smtp.host", "smtp.gmail.com");
        props.put("mail.smtp.port", "587");
        props.put("mail.smtp.ssl.trust", "smtp.gmail.com");

        return Session.getInstance(props, new Authenticator() {
            @Override
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(EMAIL_EXPEDITEUR, MOT_DE_PASSE_APP);
            }
        });
    }

    // Méthode générique d'envoi
    public static void envoyerEmail(String destinataire, String sujet, String contenuHTML) {
        new Thread(() -> {
            try {
                Session session = getSession();
                Message message = new MimeMessage(session);
                message.setFrom(new InternetAddress(EMAIL_EXPEDITEUR, NOM_ASSOCIATION));
                message.setRecipients(Message.RecipientType.TO,
                    InternetAddress.parse(destinataire));
                message.setSubject(sujet);
                message.setContent(contenuHTML, "text/html; charset=utf-8");
                Transport.send(message);
                System.out.println("✅ Email envoyé à : " + destinataire);
            } catch (Exception e) {
                System.err.println("❌ Erreur envoi email : " + e.getMessage());
            }
        }).start();
    }

    // Email de bienvenue nouveau membre
    public static void envoyerEmailBienvenue(String destinataire, String nomComplet,
                                              String numero, String motDePasse) {
        String sujet = "🎉 Bienvenue dans notre Association !";
        String contenu = "<!DOCTYPE html><html><body style='font-family:Arial,sans-serif;'>" +
            "<div style='max-width:600px;margin:0 auto;background:#f8f9fa;padding:20px;border-radius:10px;'>" +
            "<div style='background:#0d6efd;padding:20px;border-radius:10px 10px 0 0;text-align:center;'>" +
            "<h1 style='color:white;margin:0;'>🏢 " + NOM_ASSOCIATION + "</h1>" +
            "</div>" +
            "<div style='background:white;padding:30px;border-radius:0 0 10px 10px;'>" +
            "<h2 style='color:#0d6efd;'>Bienvenue " + nomComplet + " !</h2>" +
            "<p>Votre compte a été créé avec succès. Voici vos informations :</p>" +
            "<table style='width:100%;border-collapse:collapse;margin:20px 0;'>" +
            "<tr><td style='padding:10px;background:#f8f9fa;font-weight:bold;'>Numéro membre</td>" +
            "<td style='padding:10px;'><strong style='color:#0d6efd;'>" + numero + "</strong></td></tr>" +
            "<tr><td style='padding:10px;background:#f8f9fa;font-weight:bold;'>Email</td>" +
            "<td style='padding:10px;'>" + destinataire + "</td></tr>" +
            "<tr><td style='padding:10px;background:#f8f9fa;font-weight:bold;'>Mot de passe</td>" +
            "<td style='padding:10px;'>" + motDePasse + "</td></tr>" +
            "</table>" +
            "<p style='color:#666;'>Connectez-vous sur notre plateforme pour gérer vos cotisations.</p>" +
            "<div style='text-align:center;margin-top:20px;'>" +
            "<a href='http://localhost:8080/gestion-cotisations/login' " +
            "style='background:#0d6efd;color:white;padding:12px 30px;border-radius:8px;" +
            "text-decoration:none;font-weight:bold;'>Se connecter</a>" +
            "</div>" +
            "</div></div></body></html>";
        envoyerEmail(destinataire, sujet, contenu);
    }

    // Email cotisation payée
    public static void envoyerEmailCotisationPayee(String destinataire, String nomComplet,
                                                    int mois, int annee, String montant) {
        String[] moisNoms = {"", "Janvier", "Février", "Mars", "Avril", "Mai", "Juin",
                             "Juillet", "Août", "Septembre", "Octobre", "Novembre", "Décembre"};
        String sujet = "✅ Cotisation payée - " + moisNoms[mois] + " " + annee;
        String contenu = "<!DOCTYPE html><html><body style='font-family:Arial,sans-serif;'>" +
            "<div style='max-width:600px;margin:0 auto;background:#f8f9fa;padding:20px;border-radius:10px;'>" +
            "<div style='background:#198754;padding:20px;border-radius:10px 10px 0 0;text-align:center;'>" +
            "<h1 style='color:white;margin:0;'>✅ Cotisation Confirmée</h1>" +
            "</div>" +
            "<div style='background:white;padding:30px;border-radius:0 0 10px 10px;'>" +
            "<h2 style='color:#198754;'>Bonjour " + nomComplet + ",</h2>" +
            "<p>Votre cotisation a été enregistrée avec succès !</p>" +
            "<table style='width:100%;border-collapse:collapse;margin:20px 0;'>" +
            "<tr><td style='padding:10px;background:#f8f9fa;font-weight:bold;'>Période</td>" +
            "<td style='padding:10px;'>" + moisNoms[mois] + " " + annee + "</td></tr>" +
            "<tr><td style='padding:10px;background:#f8f9fa;font-weight:bold;'>Montant</td>" +
            "<td style='padding:10px;'><strong style='color:#198754;'>" + montant + " FCFA</strong></td></tr>" +
            "<tr><td style='padding:10px;background:#f8f9fa;font-weight:bold;'>Statut</td>" +
            "<td style='padding:10px;'><span style='background:#198754;color:white;padding:4px 10px;" +
            "border-radius:4px;'>Payé</span></td></tr>" +
            "</table>" +
            "<p style='color:#666;'>Merci pour votre fidélité !</p>" +
            "</div></div></body></html>";
        envoyerEmail(destinataire, sujet, contenu);
    }

    // Email amende générée
    public static void envoyerEmailAmende(String destinataire, String nomComplet,
                                           String montantAmende, int mois, int annee) {
        String[] moisNoms = {"", "Janvier", "Février", "Mars", "Avril", "Mai", "Juin",
                             "Juillet", "Août", "Septembre", "Octobre", "Novembre", "Décembre"};
        String sujet = "⚠️ Amende générée - Retard cotisation " + moisNoms[mois] + " " + annee;
        String contenu = "<!DOCTYPE html><html><body style='font-family:Arial,sans-serif;'>" +
            "<div style='max-width:600px;margin:0 auto;background:#f8f9fa;padding:20px;border-radius:10px;'>" +
            "<div style='background:#dc3545;padding:20px;border-radius:10px 10px 0 0;text-align:center;'>" +
            "<h1 style='color:white;margin:0;'>⚠️ Amende de Retard</h1>" +
            "</div>" +
            "<div style='background:white;padding:30px;border-radius:0 0 10px 10px;'>" +
            "<h2 style='color:#dc3545;'>Bonjour " + nomComplet + ",</h2>" +
            "<p>Une amende a été générée suite au retard de votre cotisation.</p>" +
            "<table style='width:100%;border-collapse:collapse;margin:20px 0;'>" +
            "<tr><td style='padding:10px;background:#f8f9fa;font-weight:bold;'>Cotisation concernée</td>" +
            "<td style='padding:10px;'>" + moisNoms[mois] + " " + annee + "</td></tr>" +
            "<tr><td style='padding:10px;background:#f8f9fa;font-weight:bold;'>Montant amende</td>" +
            "<td style='padding:10px;'><strong style='color:#dc3545;'>" + montantAmende + " FCFA</strong></td></tr>" +
            "<tr><td style='padding:10px;background:#f8f9fa;font-weight:bold;'>Statut</td>" +
            "<td style='padding:10px;'><span style='background:#dc3545;color:white;padding:4px 10px;" +
            "border-radius:4px;'>Non Payée</span></td></tr>" +
            "</table>" +
            "<p style='color:#dc3545;font-weight:bold;'>Veuillez régulariser votre situation rapidement.</p>" +
            "<div style='text-align:center;margin-top:20px;'>" +
            "<a href='http://localhost:8080/gestion-cotisations/login' " +
            "style='background:#dc3545;color:white;padding:12px 30px;border-radius:8px;" +
            "text-decoration:none;font-weight:bold;'>Payer maintenant</a>" +
            "</div>" +
            "</div></div></body></html>";
        envoyerEmail(destinataire, sujet, contenu);
    }

    // Email amende payée
    public static void envoyerEmailAmendePayee(String destinataire, String nomComplet,
                                                String montantAmende) {
        String sujet = "✅ Amende payée - Merci !";
        String contenu = "<!DOCTYPE html><html><body style='font-family:Arial,sans-serif;'>" +
            "<div style='max-width:600px;margin:0 auto;background:#f8f9fa;padding:20px;border-radius:10px;'>" +
            "<div style='background:#198754;padding:20px;border-radius:10px 10px 0 0;text-align:center;'>" +
            "<h1 style='color:white;margin:0;'>✅ Amende Payée</h1>" +
            "</div>" +
            "<div style='background:white;padding:30px;border-radius:0 0 10px 10px;'>" +
            "<h2 style='color:#198754;'>Bonjour " + nomComplet + ",</h2>" +
            "<p>Votre amende a été payée avec succès. Votre situation est maintenant régularisée.</p>" +
            "<table style='width:100%;border-collapse:collapse;margin:20px 0;'>" +
            "<tr><td style='padding:10px;background:#f8f9fa;font-weight:bold;'>Montant payé</td>" +
            "<td style='padding:10px;'><strong style='color:#198754;'>" + montantAmende + " FCFA</strong></td></tr>" +
            "<tr><td style='padding:10px;background:#f8f9fa;font-weight:bold;'>Statut</td>" +
            "<td style='padding:10px;'><span style='background:#198754;color:white;padding:4px 10px;" +
            "border-radius:4px;'>Payée</span></td></tr>" +
            "</table>" +
            "<p style='color:#666;'>Merci pour votre règlement rapide !</p>" +
            "</div></div></body></html>";
        envoyerEmail(destinataire, sujet, contenu);
    }
}