package org.example;

import javax.xml.XMLConstants;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.transform.stream.StreamSource;
import javax.xml.validation.Schema;
import javax.xml.validation.SchemaFactory;
import javax.xml.validation.Validator;
import javax.xml.xpath.XPath;
import javax.xml.xpath.XPathConstants;
import javax.xml.xpath.XPathFactory;

import org.w3c.dom.Document;
import org.w3c.dom.NodeList;

import java.io.InputStream;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== DÉBUT DE L'EXÉCUTION ===\n");

        // Utiliser les ressources du classpath
        String xmlPath = "films.xml";
        String xsdPath = "schema.xsd";

        validerXMLavecXSD(xmlPath, xsdPath);
        executerRequetesXPath(xmlPath);

        System.out.println("\n=== FIN DE L'EXÉCUTION ===");
    }

    public static void validerXMLavecXSD(String xmlPath, String xsdPath) {
        try {
            System.out.println(" VALIDATION XML/XSD EN COURS...");

            // Charger depuis le classpath
            SchemaFactory factory = SchemaFactory.newInstance(XMLConstants.W3C_XML_SCHEMA_NS_URI);

            // Charger le XSD depuis les ressources
            InputStream xsdStream = Main.class.getClassLoader().getResourceAsStream(xsdPath);
            Schema schema = factory.newSchema(new StreamSource(xsdStream));

            Validator validator = schema.newValidator();

            // Charger le XML depuis les ressources
            InputStream xmlStream = Main.class.getClassLoader().getResourceAsStream(xmlPath);
            validator.validate(new StreamSource(xmlStream));

            System.out.println("Validation XML/XSD réussie !\n");

        } catch (Exception e) {
            System.out.println("Erreur de validation : " + e.getMessage());
            e.printStackTrace();
        }
    }

    public static void executerRequetesXPath(String xmlPath) {
        Scanner scanner= new Scanner(System.in);

        try {
            // Charger le document XML
            InputStream xmlStream = Main.class.getClassLoader().getResourceAsStream("films.xml");
            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            DocumentBuilder builder = factory.newDocumentBuilder();
            Document document = builder.parse(xmlStream);

            // Créer l'objet XPath
            XPath xPath = XPathFactory.newInstance().newXPath();

            // Demander la requête à l'utilisateur
            System.out.print("Entrez votre requête XPath: ");
            String requete = scanner.nextLine();

            // Exécuter la requête
            NodeList resultats = (NodeList) xPath.evaluate(requete, document, XPathConstants.NODESET);

            // Afficher les résultats
            System.out.println("\n Résultats pour: " + requete);
            System.out.println("────────────────────────────");

            for (int i = 0; i < resultats.getLength(); i++) {
                String valeur = resultats.item(i).getTextContent();
                System.out.println((i + 1) + ". " + valeur);
            }

            System.out.println("Total: " + resultats.getLength() + " résultat(s)");

        } catch (Exception e) {
            System.out.println(" Erreur: " + e.getMessage());
        }
    }
}