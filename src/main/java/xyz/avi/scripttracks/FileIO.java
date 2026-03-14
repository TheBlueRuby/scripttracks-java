package xyz.avi.scripttracks;

import java.io.FileNotFoundException;
import java.nio.file.Path;
import java.util.UUID;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;

import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

import xyz.avi.scripttracks.types.FaderList;
import xyz.avi.scripttracks.types.FaderState;
import xyz.avi.scripttracks.types.ScriptLine;
import xyz.avi.scripttracks.types.ScriptTable;

public class FileIO {
    // TODO: impl
    public static ScriptTable readFile(Path path) {
        ScriptTable table = new ScriptTable();
        try {
            DocumentBuilderFactory dbFactory = DocumentBuilderFactory.newInstance();
            DocumentBuilder dBuilder = dbFactory.newDocumentBuilder();

            Document doc = dBuilder.parse(path.toFile());
            doc.getDocumentElement().normalize();

            NodeList nList = doc.getElementsByTagName("scriptline");
            for (int i = 0; i < nList.getLength(); i++) {
                Node node = nList.item(i);
                if (node.getNodeType() != Node.ELEMENT_NODE) {
                    continue;
                }
                Element element = (Element) node;

                UUID id = UUID.fromString(getTagValue("id", element));
                int number;
                try {
                    number = Integer.parseInt(getTagValue("num", element));
                } catch (NumberFormatException e) {
                    number = -1;
                }
                String cue = getTagValue("cue", element);
                String lineContents = getTagValue("line", element);
                String notes = getTagValue("notes", element);

                Element faderListNode = (Element) element.getElementsByTagName("faderList").item(0);
                NodeList faderNodeList = faderListNode.getElementsByTagName("fader");
                FaderList faders = readFaders(faderNodeList);

                ScriptLine line;

                line = new ScriptLine(id, cue, number, lineContents, notes, faders);

                table.add(line);

            }

        } catch (Exception e) {
            if (e instanceof FileNotFoundException) {
                System.err.println("File Not Found: " + path.toString());
            } else {
                e.printStackTrace();
            }
        }
        return table;
    }

    public static FaderList readFaders(NodeList faderNodeList) {
        FaderList faders = new FaderList();

        for (int j = 0; j < faderNodeList.getLength(); j++) {
            Node faderNode = faderNodeList.item(j);

            Element faderElement = (Element) faderNode;

            System.out.println(faderNode);

            String id = faderElement.getAttribute("id");
            if (id == "band") {
                //TODO: impl band fader
                continue;
            }

            int faderIndex = Integer.parseInt(id);
            System.out.println(faderIndex);

            if (faderIndex <= 0 || faderIndex > 8) {
                continue;
            }

            FaderState currFaderState = FaderState.valueOf(faderNode.getChildNodes().item(0).getNodeValue());
            faders.numSetFader(faderIndex, currFaderState);
        }

        return faders;
    }

    public static void saveFile(ScriptTable table, Path path) {
        try {
            DocumentBuilderFactory dbFactory = DocumentBuilderFactory.newInstance();
            DocumentBuilder dBuilder = dbFactory.newDocumentBuilder();
            Document doc = dBuilder.newDocument();

            Element root = doc.createElement("scripttable");

            for (ScriptLine line : table) {
                Element itemElement = doc.createElement("scriptline");

                Element idElement = doc.createElement("id");
                idElement.appendChild(doc.createTextNode(line.getId().toString()));

                Element numElement = doc.createElement("num");
                numElement.appendChild(doc.createTextNode(String.valueOf(line.getLineNumber())));

                Element cueElement = doc.createElement("cue");
                cueElement.appendChild(doc.createTextNode(line.getCue()));

                Element lineElement = doc.createElement("line");
                lineElement.appendChild(doc.createTextNode(line.getLineContents()));

                Element notesElement = doc.createElement("notes");
                notesElement.appendChild(doc.createTextNode(line.getNotes()));

                Element faderListElement = doc.createElement("faderList");
                for (int i = 1; i <= 8; i++) {
                    Element faderElement = doc.createElement("fader");
                    faderElement.setAttribute("id", String.valueOf(i));

                    FaderState fader = line.getFaders().numGetFader(i);
                    faderElement.appendChild(doc.createTextNode(fader.toString()));

                    faderListElement.appendChild(faderElement);
                }
                
                Element bandFaderElem = doc.createElement("fader");
                bandFaderElem.setAttribute("id", "band");
                
                //TOOD: impl
                // FaderState fader = line.getFaders().getBandFader();
                // bandFaderElem.appendChild(doc.createTextNode(fader.toString()));

                faderListElement.appendChild(bandFaderElem);

                itemElement.appendChild(idElement);
                itemElement.appendChild(numElement);
                itemElement.appendChild(cueElement);
                itemElement.appendChild(lineElement);
                itemElement.appendChild(notesElement);
                itemElement.appendChild(faderListElement);
                root.appendChild(itemElement);
            }
            doc.appendChild(root);

            TransformerFactory transformerFactory = TransformerFactory.newInstance();
            Transformer transformer = transformerFactory.newTransformer();
            DOMSource source = new DOMSource(doc);

            StreamResult result = new StreamResult(path.toFile());
            transformer.transform(source, result);

            System.out.println("Saved!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static String getTagValue(String sTag, Element eElement) {
        String retVal = "";
        try {
            Node cNodes = eElement.getElementsByTagName(sTag).item(0);
            if (cNodes == null) {
                return "";
            }
            NodeList nlList = cNodes.getChildNodes();
            Node nValue = (Node) nlList.item(0);
            if (nValue == null) {
                return "";
            }
            retVal = nValue.getNodeValue();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return retVal;
    }
}
