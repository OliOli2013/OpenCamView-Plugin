package pl.aiotunerhub.camviewnext;
import org.w3c.dom.*;import javax.xml.parsers.*;import java.io.*;import java.nio.charset.StandardCharsets;
final class Xml {
 static Document parse(String x)throws Exception{if(x.toUpperCase(java.util.Locale.ROOT).contains("<!DOCTYPE")||x.toUpperCase(java.util.Locale.ROOT).contains("<!ENTITY"))throw new IOException("Niedozwolony DTD");DocumentBuilderFactory f=DocumentBuilderFactory.newInstance();f.setNamespaceAware(true);try{f.setFeature("http://apache.org/xml/features/disallow-doctype-decl",true);}catch(ParserConfigurationException ignored){}f.setExpandEntityReferences(false);return f.newDocumentBuilder().parse(new ByteArrayInputStream(x.getBytes(StandardCharsets.UTF_8)));}
 static String first(Node n,String local){NodeList a=n instanceof Document?((Document)n).getElementsByTagNameNS("*",local):((Element)n).getElementsByTagNameNS("*",local);return a.getLength()==0?"":a.item(0).getTextContent().trim();}
 static Element element(Node n,String local){NodeList a=n instanceof Document?((Document)n).getElementsByTagNameNS("*",local):((Element)n).getElementsByTagNameNS("*",local);return a.getLength()==0?null:(Element)a.item(0);}
 static String esc(String s){return s.replace("&","&amp;").replace("<","&lt;").replace(">","&gt;").replace("\"","&quot;").replace("'","&apos;");}
}
