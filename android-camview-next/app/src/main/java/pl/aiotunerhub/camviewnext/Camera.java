package pl.aiotunerhub.camviewnext;
import org.json.JSONObject;
import java.net.URI;
public final class Camera {
 String name="Kamera",host="192.168.0.50",user="admin",password="",main="/11",sub="/12",onvif="",uid="";
 int rtsp=554,http=80;
 static Camera from(String data)throws Exception { JSONObject j=new JSONObject(data); Camera c=new Camera(); c.name=j.optString("name",c.name);c.host=j.optString("host",c.host);c.user=j.optString("user",c.user);c.password=j.optString("password","");c.main=j.optString("main",c.main);c.sub=j.optString("sub",c.sub);c.onvif=j.optString("onvif","");c.uid=j.optString("uid","");c.rtsp=j.optInt("rtsp",554);c.http=j.optInt("http",80);return c; }
 String json(){try{JSONObject j=new JSONObject();j.put("name",name);j.put("host",host);j.put("user",user);j.put("password",password);j.put("main",main);j.put("sub",sub);j.put("onvif",onvif);j.put("uid",uid);j.put("rtsp",rtsp);j.put("http",http);return j.toString();}catch(Exception e){throw new IllegalStateException(e);}}
 String url(boolean low)throws Exception { return new URI("rtsp",user.isEmpty()?null:user+":"+password,host,rtsp,low?sub:main,null,null).toASCIIString(); }
 void validate() throws Exception { if(!host.matches("[a-zA-Z0-9][a-zA-Z0-9.-]{0,252}")||rtsp<1||rtsp>65535||http<1||http>65535||!main.startsWith("/")||!sub.startsWith("/"))throw new Exception("Nieprawidłowy adres, port lub ścieżka RTSP");url(false); }
}
