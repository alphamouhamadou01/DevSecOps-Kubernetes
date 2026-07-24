package com.association.util;

import com.association.model.Amende;
import com.association.model.Cotisation;
import com.association.model.Membre;
import com.itextpdf.text.*;
import com.itextpdf.text.pdf.*;
import java.io.ByteArrayOutputStream;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class PDFUtil {

    private static final String NOM_ASSOCIATION = "Association Gestion Cotisations";
    private static final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    private static final String[] MOIS_NOMS = {"", "Janvier", "Février", "Mars", "Avril",
        "Mai", "Juin", "Juillet", "Août", "Septembre", "Octobre", "Novembre", "Décembre"};

    // Couleurs
    private static final BaseColor BLEU = new BaseColor(13, 110, 253);
    private static final BaseColor VERT = new BaseColor(25, 135, 84);
    private static final BaseColor ROUGE = new BaseColor(220, 53, 69);
    private static final BaseColor ORANGE = new BaseColor(255, 193, 7);
    private static final BaseColor GRIS = new BaseColor(248, 249, 250);
    private static final BaseColor GRIS_TEXTE = new BaseColor(108, 117, 125);
    private static final BaseColor NOIR = new BaseColor(33, 37, 41);

    // =============================================
    // REÇU COTISATION
    // =============================================
    public static byte[] genererRecuCotisation(Cotisation cotisation) throws Exception {
        Document document = new Document(PageSize.A4);
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        PdfWriter.getInstance(document, baos);
        document.open();

        Font fontTitre = new Font(Font.FontFamily.HELVETICA, 22, Font.BOLD, BaseColor.WHITE);
        Font fontSousTitre = new Font(Font.FontFamily.HELVETICA, 12, Font.NORMAL, BaseColor.WHITE);
        Font fontLabel = new Font(Font.FontFamily.HELVETICA, 10, Font.BOLD, GRIS_TEXTE);
        Font fontValeur = new Font(Font.FontFamily.HELVETICA, 11, Font.NORMAL, NOIR);
        Font fontValeurBold = new Font(Font.FontFamily.HELVETICA, 12, Font.BOLD, BLEU);
        Font fontMontant = new Font(Font.FontFamily.HELVETICA, 24, Font.BOLD, VERT);
        Font fontFooter = new Font(Font.FontFamily.HELVETICA, 9, Font.ITALIC, GRIS_TEXTE);

        // En-tête
        PdfPTable header = new PdfPTable(1);
        header.setWidthPercentage(100);
        PdfPCell headerCell = new PdfPCell();
        headerCell.setBackgroundColor(BLEU);
        headerCell.setPadding(20);
        headerCell.setBorder(Rectangle.NO_BORDER);
        Paragraph titre = new Paragraph(NOM_ASSOCIATION, fontTitre);
        titre.setAlignment(Element.ALIGN_CENTER);
        headerCell.addElement(titre);
        Paragraph sousTitre = new Paragraph("REÇU DE COTISATION", fontSousTitre);
        sousTitre.setAlignment(Element.ALIGN_CENTER);
        headerCell.addElement(sousTitre);
        header.addCell(headerCell);
        document.add(header);
        document.add(Chunk.NEWLINE);

        // Numéro reçu
        String numeroRecu = "RC-" + cotisation.getId() + "-" +
            cotisation.getAnnee() + "-" + String.format("%02d", cotisation.getMois());
        PdfPTable recuTable = new PdfPTable(2);
        recuTable.setWidthPercentage(100);
        ajouterLigneSimple(recuTable, "N° Reçu :", numeroRecu, fontLabel, fontValeurBold);
        ajouterLigneSimple(recuTable, "Date d'émission :",
            LocalDate.now().format(formatter), fontLabel, fontValeur);
        document.add(recuTable);
        document.add(Chunk.NEWLINE);

        // Informations membre
        ajouterSectionTitre(document, "INFORMATIONS DU MEMBRE", fontLabel);
        PdfPTable membreInfo = new PdfPTable(2);
        membreInfo.setWidthPercentage(100);
        membreInfo.setSpacingBefore(5);
        ajouterLigne(membreInfo, "Numéro membre :",
            cotisation.getMembre().getNumero(), fontLabel, fontValeurBold);
        ajouterLigne(membreInfo, "Nom complet :",
            cotisation.getMembre().getNomComplet(), fontLabel, fontValeur);
        ajouterLigne(membreInfo, "Email :",
            cotisation.getMembre().getEmail(), fontLabel, fontValeur);
        document.add(membreInfo);
        document.add(Chunk.NEWLINE);

        // Détails cotisation
        ajouterSectionTitre(document, "DÉTAILS DE LA COTISATION", fontLabel);
        PdfPTable cotisationInfo = new PdfPTable(2);
        cotisationInfo.setWidthPercentage(100);
        cotisationInfo.setSpacingBefore(5);
        ajouterLigne(cotisationInfo, "Période :",
            MOIS_NOMS[cotisation.getMois()] + " " + cotisation.getAnnee(),
            fontLabel, fontValeur);
        ajouterLigne(cotisationInfo, "Mode de paiement :",
            cotisation.getModePaiement() != null ?
            cotisation.getModePaiement().toString() : "N/A", fontLabel, fontValeur);
        ajouterLigne(cotisationInfo, "Date de paiement :",
            cotisation.getDatePaiement() != null ?
            cotisation.getDatePaiement().format(formatter) : "N/A", fontLabel, fontValeur);
        ajouterLigne(cotisationInfo, "Statut :",
            cotisation.getStatut().toString(), fontLabel, fontValeur);
        document.add(cotisationInfo);
        document.add(Chunk.NEWLINE);

        // Montant
        PdfPTable montantTable = new PdfPTable(1);
        montantTable.setWidthPercentage(100);
        PdfPCell montantCell = new PdfPCell();
        montantCell.setBackgroundColor(new BaseColor(240, 255, 240));
        montantCell.setPadding(20);
        montantCell.setBorder(Rectangle.BOX);
        montantCell.setBorderColor(VERT);
        Paragraph montantLabel = new Paragraph("MONTANT PAYÉ", fontLabel);
        montantLabel.setAlignment(Element.ALIGN_CENTER);
        montantCell.addElement(montantLabel);
        Paragraph montantValeur = new Paragraph(
            cotisation.getMontant().toString() + " FCFA", fontMontant);
        montantValeur.setAlignment(Element.ALIGN_CENTER);
        montantCell.addElement(montantValeur);
        montantTable.addCell(montantCell);
        document.add(montantTable);
        document.add(Chunk.NEWLINE);

        // Footer
        Paragraph footer = new Paragraph(
            "Ce reçu a été généré automatiquement — " + NOM_ASSOCIATION +
            " — " + LocalDate.now().format(formatter), fontFooter);
        footer.setAlignment(Element.ALIGN_CENTER);
        document.add(footer);

        document.close();
        return baos.toByteArray();
    }

    // =============================================
    // RAPPORT MEMBRES
    // =============================================
    public static byte[] genererRapportMembres(List<Membre> membres) throws Exception {
        Document document = new Document(PageSize.A4.rotate());
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        PdfWriter.getInstance(document, baos);
        document.open();

        Font fontTitre = new Font(Font.FontFamily.HELVETICA, 18, Font.BOLD, BaseColor.WHITE);
        Font fontSousTitre = new Font(Font.FontFamily.HELVETICA, 10, Font.NORMAL, BaseColor.WHITE);
        Font fontEntete = new Font(Font.FontFamily.HELVETICA, 9, Font.BOLD, BaseColor.WHITE);
        Font fontDonnee = new Font(Font.FontFamily.HELVETICA, 9, Font.NORMAL, NOIR);
        Font fontFooter = new Font(Font.FontFamily.HELVETICA, 8, Font.ITALIC, GRIS_TEXTE);

        // En-tête
        PdfPTable header = new PdfPTable(1);
        header.setWidthPercentage(100);
        PdfPCell headerCell = new PdfPCell();
        headerCell.setBackgroundColor(BLEU);
        headerCell.setPadding(15);
        headerCell.setBorder(Rectangle.NO_BORDER);
        Paragraph titre = new Paragraph(NOM_ASSOCIATION, fontTitre);
        titre.setAlignment(Element.ALIGN_CENTER);
        headerCell.addElement(titre);
        Paragraph sousTitre = new Paragraph(
            "RAPPORT DES MEMBRES — Généré le " + LocalDate.now().format(formatter),
            fontSousTitre);
        sousTitre.setAlignment(Element.ALIGN_CENTER);
        headerCell.addElement(sousTitre);
        header.addCell(headerCell);
        document.add(header);
        document.add(Chunk.NEWLINE);

        // Statistiques rapides
        PdfPTable stats = new PdfPTable(3);
        stats.setWidthPercentage(100);
        stats.setSpacingBefore(5);
        stats.setSpacingAfter(15);

        long actifs = membres.stream()
            .filter(m -> m.getStatut() == Membre.Statut.ACTIF).count();
        long inactifs = membres.size() - actifs;

        ajouterStatCard(stats, "Total Membres", String.valueOf(membres.size()), BLEU);
        ajouterStatCard(stats, "Membres Actifs", String.valueOf(actifs), VERT);
        ajouterStatCard(stats, "Membres Inactifs", String.valueOf(inactifs), ROUGE);
        document.add(stats);

        // Tableau membres
        PdfPTable table = new PdfPTable(6);
        table.setWidthPercentage(100);
        table.setWidths(new float[]{1.5f, 2.5f, 3f, 2f, 1.5f, 1.5f});

        // En-têtes
        String[] entetes = {"Numéro", "Nom Complet", "Email", "Date Adhésion", "Rôle", "Statut"};
        for (String entete : entetes) {
            PdfPCell cell = new PdfPCell(new Phrase(entete, fontEntete));
            cell.setBackgroundColor(new BaseColor(30, 42, 58));
            cell.setPadding(8);
            cell.setBorder(Rectangle.NO_BORDER);
            table.addCell(cell);
        }

        // Données
        boolean alternate = false;
        for (Membre membre : membres) {
            BaseColor bgColor = alternate ? new BaseColor(248, 249, 250) : BaseColor.WHITE;

            ajouterCellule(table, membre.getNumero(), fontDonnee, bgColor);
            ajouterCellule(table, membre.getNomComplet(), fontDonnee, bgColor);
            ajouterCellule(table, membre.getEmail(), fontDonnee, bgColor);
            ajouterCellule(table, membre.getDateAdhesion() != null ?
                membre.getDateAdhesion().format(formatter) : "-", fontDonnee, bgColor);
            ajouterCellule(table, membre.getRole().toString(), fontDonnee, bgColor);

            // Statut coloré
            PdfPCell statutCell = new PdfPCell();
            statutCell.setBackgroundColor(bgColor);
            statutCell.setPadding(8);
            statutCell.setBorder(Rectangle.BOTTOM);
            statutCell.setBorderColor(new BaseColor(222, 226, 230));
            BaseColor statutColor = membre.getStatut() == Membre.Statut.ACTIF ? VERT : ROUGE;
            Font fontStatut = new Font(Font.FontFamily.HELVETICA, 8, Font.BOLD, statutColor);
            statutCell.addElement(new Phrase(membre.getStatut().toString(), fontStatut));
            table.addCell(statutCell);

            alternate = !alternate;
        }

        document.add(table);

        // Footer
        document.add(Chunk.NEWLINE);
        Paragraph footer = new Paragraph(
            NOM_ASSOCIATION + " — Rapport confidentiel — " +
            LocalDate.now().format(formatter), fontFooter);
        footer.setAlignment(Element.ALIGN_CENTER);
        document.add(footer);

        document.close();
        return baos.toByteArray();
    }

    // =============================================
    // RAPPORT RETARDS
    // =============================================
    public static byte[] genererRapportRetards(List<Cotisation> cotisations) throws Exception {
        Document document = new Document(PageSize.A4.rotate());
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        PdfWriter.getInstance(document, baos);
        document.open();

        Font fontTitre = new Font(Font.FontFamily.HELVETICA, 18, Font.BOLD, BaseColor.WHITE);
        Font fontSousTitre = new Font(Font.FontFamily.HELVETICA, 10, Font.NORMAL, BaseColor.WHITE);
        Font fontEntete = new Font(Font.FontFamily.HELVETICA, 9, Font.BOLD, BaseColor.WHITE);
        Font fontDonnee = new Font(Font.FontFamily.HELVETICA, 9, Font.NORMAL, NOIR);
        Font fontFooter = new Font(Font.FontFamily.HELVETICA, 8, Font.ITALIC, GRIS_TEXTE);

        // En-tête rouge
        PdfPTable header = new PdfPTable(1);
        header.setWidthPercentage(100);
        PdfPCell headerCell = new PdfPCell();
        headerCell.setBackgroundColor(ROUGE);
        headerCell.setPadding(15);
        headerCell.setBorder(Rectangle.NO_BORDER);
        Paragraph titre = new Paragraph(NOM_ASSOCIATION, fontTitre);
        titre.setAlignment(Element.ALIGN_CENTER);
        headerCell.addElement(titre);
        Paragraph sousTitre = new Paragraph(
            "RAPPORT DES COTISATIONS EN RETARD — Généré le " +
            LocalDate.now().format(formatter), fontSousTitre);
        sousTitre.setAlignment(Element.ALIGN_CENTER);
        headerCell.addElement(sousTitre);
        header.addCell(headerCell);
        document.add(header);
        document.add(Chunk.NEWLINE);

        // Statistiques
        PdfPTable stats = new PdfPTable(2);
        stats.setWidthPercentage(60);
        stats.setHorizontalAlignment(Element.ALIGN_CENTER);
        stats.setSpacingBefore(5);
        stats.setSpacingAfter(15);
        ajouterStatCard(stats, "Total Retards", String.valueOf(cotisations.size()), ROUGE);
        long montantTotal = cotisations.stream()
            .mapToLong(c -> c.getMontant().longValue()).sum();
        ajouterStatCard(stats, "Montant Total Dû",
            montantTotal + " FCFA", ORANGE);
        document.add(stats);

        // Tableau
        PdfPTable table = new PdfPTable(5);
        table.setWidthPercentage(100);
        table.setWidths(new float[]{1.5f, 2.5f, 3f, 1.5f, 2f});

        String[] entetes = {"Numéro", "Nom Complet", "Email", "Période", "Montant Dû"};
        for (String entete : entetes) {
            PdfPCell cell = new PdfPCell(new Phrase(entete, fontEntete));
            cell.setBackgroundColor(ROUGE);
            cell.setPadding(8);
            cell.setBorder(Rectangle.NO_BORDER);
            table.addCell(cell);
        }

        boolean alternate = false;
        for (Cotisation cotisation : cotisations) {
            BaseColor bgColor = alternate ?
                new BaseColor(255, 240, 240) : BaseColor.WHITE;

            ajouterCellule(table, cotisation.getMembre().getNumero(), fontDonnee, bgColor);
            ajouterCellule(table, cotisation.getMembre().getNomComplet(), fontDonnee, bgColor);
            ajouterCellule(table, cotisation.getMembre().getEmail(), fontDonnee, bgColor);
            ajouterCellule(table,
                MOIS_NOMS[cotisation.getMois()] + " " + cotisation.getAnnee(),
                fontDonnee, bgColor);
            ajouterCellule(table,
                cotisation.getMontant().toString() + " FCFA", fontDonnee, bgColor);

            alternate = !alternate;
        }

        document.add(table);

        document.add(Chunk.NEWLINE);
        Paragraph footer = new Paragraph(
            NOM_ASSOCIATION + " — Rapport confidentiel — " +
            LocalDate.now().format(formatter), fontFooter);
        footer.setAlignment(Element.ALIGN_CENTER);
        document.add(footer);

        document.close();
        return baos.toByteArray();
    }

    // =============================================
    // RAPPORT AMENDES
    // =============================================
    public static byte[] genererRapportAmendes(List<Amende> amendes) throws Exception {
        Document document = new Document(PageSize.A4.rotate());
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        PdfWriter.getInstance(document, baos);
        document.open();

        Font fontTitre = new Font(Font.FontFamily.HELVETICA, 18, Font.BOLD, BaseColor.WHITE);
        Font fontSousTitre = new Font(Font.FontFamily.HELVETICA, 10, Font.NORMAL, BaseColor.WHITE);
        Font fontEntete = new Font(Font.FontFamily.HELVETICA, 9, Font.BOLD, BaseColor.WHITE);
        Font fontDonnee = new Font(Font.FontFamily.HELVETICA, 9, Font.NORMAL, NOIR);
        Font fontFooter = new Font(Font.FontFamily.HELVETICA, 8, Font.ITALIC, GRIS_TEXTE);

        // En-tête orange
        PdfPTable header = new PdfPTable(1);
        header.setWidthPercentage(100);
        PdfPCell headerCell = new PdfPCell();
        headerCell.setBackgroundColor(new BaseColor(230, 126, 34));
        headerCell.setPadding(15);
        headerCell.setBorder(Rectangle.NO_BORDER);
        Paragraph titre = new Paragraph(NOM_ASSOCIATION, fontTitre);
        titre.setAlignment(Element.ALIGN_CENTER);
        headerCell.addElement(titre);
        Paragraph sousTitre = new Paragraph(
            "RAPPORT DES AMENDES — Généré le " + LocalDate.now().format(formatter),
            fontSousTitre);
        sousTitre.setAlignment(Element.ALIGN_CENTER);
        headerCell.addElement(sousTitre);
        header.addCell(headerCell);
        document.add(header);
        document.add(Chunk.NEWLINE);

        // Statistiques
        long nonPayees = amendes.stream()
            .filter(a -> a.getStatutPaiement() == Amende.StatutPaiement.NON_PAYE).count();
        long payees = amendes.size() - nonPayees;

        PdfPTable stats = new PdfPTable(3);
        stats.setWidthPercentage(100);
        stats.setSpacingBefore(5);
        stats.setSpacingAfter(15);
        ajouterStatCard(stats, "Total Amendes", String.valueOf(amendes.size()),
            new BaseColor(230, 126, 34));
        ajouterStatCard(stats, "Non Payées", String.valueOf(nonPayees), ROUGE);
        ajouterStatCard(stats, "Payées", String.valueOf(payees), VERT);
        document.add(stats);

        // Tableau
        PdfPTable table = new PdfPTable(5);
        table.setWidthPercentage(100);
        table.setWidths(new float[]{2.5f, 3f, 2f, 2f, 1.5f});

        String[] entetes = {"Nom Complet", "Email", "Montant", "Date Génération", "Statut"};
        for (String entete : entetes) {
            PdfPCell cell = new PdfPCell(new Phrase(entete, fontEntete));
            cell.setBackgroundColor(new BaseColor(230, 126, 34));
            cell.setPadding(8);
            cell.setBorder(Rectangle.NO_BORDER);
            table.addCell(cell);
        }

        boolean alternate = false;
        for (Amende amende : amendes) {
            BaseColor bgColor = alternate ? new BaseColor(248, 249, 250) : BaseColor.WHITE;

            ajouterCellule(table, amende.getMembre().getNomComplet(), fontDonnee, bgColor);
            ajouterCellule(table, amende.getMembre().getEmail(), fontDonnee, bgColor);
            ajouterCellule(table, amende.getMontant().toString() + " FCFA", fontDonnee, bgColor);
            ajouterCellule(table,
                amende.getDateGeneration() != null ?
                amende.getDateGeneration().format(formatter) : "-", fontDonnee, bgColor);

            PdfPCell statutCell = new PdfPCell();
            statutCell.setBackgroundColor(bgColor);
            statutCell.setPadding(8);
            statutCell.setBorder(Rectangle.BOTTOM);
            statutCell.setBorderColor(new BaseColor(222, 226, 230));
            BaseColor statutColor = amende.getStatutPaiement() ==
                Amende.StatutPaiement.PAYE ? VERT : ROUGE;
            Font fontStatut = new Font(Font.FontFamily.HELVETICA, 8, Font.BOLD, statutColor);
            statutCell.addElement(new Phrase(amende.getStatutPaiement().toString(), fontStatut));
            table.addCell(statutCell);

            alternate = !alternate;
        }

        document.add(table);

        document.add(Chunk.NEWLINE);
        Paragraph footer = new Paragraph(
            NOM_ASSOCIATION + " — Rapport confidentiel — " +
            LocalDate.now().format(formatter), fontFooter);
        footer.setAlignment(Element.ALIGN_CENTER);
        document.add(footer);

        document.close();
        return baos.toByteArray();
    }

    // =============================================
    // MÉTHODES UTILITAIRES
    // =============================================
    private static void ajouterSectionTitre(Document doc, String titre, Font font)
            throws DocumentException {
        PdfPTable table = new PdfPTable(1);
        table.setWidthPercentage(100);
        PdfPCell cell = new PdfPCell(new Phrase(titre, font));
        cell.setBackgroundColor(GRIS);
        cell.setPadding(8);
        cell.setBorder(Rectangle.NO_BORDER);
        table.addCell(cell);
        doc.add(table);
    }

    private static void ajouterLigneSimple(PdfPTable table, String label, String valeur,
                                            Font fontLabel, Font fontValeur) {
        PdfPCell cellLabel = new PdfPCell(new Phrase(label, fontLabel));
        cellLabel.setBorder(Rectangle.NO_BORDER);
        cellLabel.setPadding(5);
        table.addCell(cellLabel);

        PdfPCell cellValeur = new PdfPCell(new Phrase(valeur, fontValeur));
        cellValeur.setBorder(Rectangle.NO_BORDER);
        cellValeur.setPadding(5);
        cellValeur.setHorizontalAlignment(Element.ALIGN_RIGHT);
        table.addCell(cellValeur);
    }

    private static void ajouterLigne(PdfPTable table, String label, String valeur,
                                      Font fontLabel, Font fontValeur) {
        PdfPCell cellLabel = new PdfPCell(new Phrase(label, fontLabel));
        cellLabel.setBorder(Rectangle.BOTTOM);
        cellLabel.setBorderColor(new BaseColor(222, 226, 230));
        cellLabel.setPadding(8);
        table.addCell(cellLabel);

        PdfPCell cellValeur = new PdfPCell(new Phrase(valeur, fontValeur));
        cellValeur.setBorder(Rectangle.BOTTOM);
        cellValeur.setBorderColor(new BaseColor(222, 226, 230));
        cellValeur.setPadding(8);
        table.addCell(cellValeur);
    }

    private static void ajouterCellule(PdfPTable table, String valeur,
                                        Font font, BaseColor bgColor) {
        PdfPCell cell = new PdfPCell(new Phrase(valeur, font));
        cell.setBackgroundColor(bgColor);
        cell.setPadding(8);
        cell.setBorder(Rectangle.BOTTOM);
        cell.setBorderColor(new BaseColor(222, 226, 230));
        table.addCell(cell);
    }

    private static void ajouterStatCard(PdfPTable table, String label,
                                         String valeur, BaseColor couleur) {
        PdfPCell cell = new PdfPCell();
        cell.setBackgroundColor(couleur);
        cell.setPadding(12);
        cell.setBorder(Rectangle.NO_BORDER);

        Font fontValeur = new Font(Font.FontFamily.HELVETICA, 20, Font.BOLD, BaseColor.WHITE);
        Font fontLabel = new Font(Font.FontFamily.HELVETICA, 9, Font.NORMAL, BaseColor.WHITE);

        Paragraph p = new Paragraph(valeur, fontValeur);
        p.setAlignment(Element.ALIGN_CENTER);
        cell.addElement(p);

        Paragraph l = new Paragraph(label, fontLabel);
        l.setAlignment(Element.ALIGN_CENTER);
        cell.addElement(l);

        table.addCell(cell);
    }
}