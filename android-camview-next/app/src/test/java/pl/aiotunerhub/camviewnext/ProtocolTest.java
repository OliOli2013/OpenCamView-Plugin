package pl.aiotunerhub.camviewnext;
import org.junit.Test;import static org.junit.Assert.*;import java.net.URL;import java.util.Map;
public class ProtocolTest {
 @Test public void parseCgi(){Map<String,String> m=Control.vars("var bps_1=\"1024\";\nvar fps_1='20'; var imagegrade_1=\"1\";");assertEquals("1024",m.get("bps_1"));assertEquals("20",m.get("fps_1"));assertEquals("1",m.get("imagegrade_1"));}
 @Test public void soapNamespace()throws Exception{assertEquals("camera",Xml.first(Xml.parse("<s:Envelope xmlns:s='urn:s'><a:Model xmlns:a='urn:a'>camera</a:Model></s:Envelope>"),"Model"));}
 @Test public void rejectDtd()throws Exception{try{Xml.parse("<!DOCTYPE x [<!ENTITY e SYSTEM 'file:///etc/passwd'>]><x>&e;</x>");fail();}catch(java.io.IOException expected){}}
 @Test public void encodeCredential()throws Exception{Camera c=new Camera();c.user="admin";c.password="p@ss /?#";assertEquals("rtsp://admin:p%40ss%20%2F%3F%23@192.168.0.50:554/11",c.url(false));assertTrue(c.url(true).endsWith("/12"));}
 @Test public void digest()throws Exception{Camera c=new Camera();c.user="Mufasa";c.password="Circle Of Life";String auth=Http.authorization("Digest realm=\"testrealm@host.com\", nonce=\"dcd98b7102dd2f0e8b11d0f600bfb0c093\"",c,"GET",new URL("http://host.com/dir/index.html"));assertTrue(auth.contains("response=\"670fd8c2df070c60b045671b8b24ff02\""));}
 @Test public void jpeg(){assertTrue(Control.jpeg(new byte[]{-1,-40,1,-1,-39}));assertFalse(Control.jpeg("<html>404</html>".getBytes()));}
 @Test public void rejectForeignHost()throws Exception{Camera c=new Camera();try{Http.request(c,"http://example.org",null,null);fail();}catch(java.io.IOException expected){assertEquals("Odrzucono obcy adres usługi",expected.getMessage());}}
}
