package pl.aiotunerhub.camviewnext;
import org.junit.Test;import static org.junit.Assert.*;import java.util.*;import java.io.*;
public class ArchiveTest {
 @Test public void sameHostOnly()throws Exception{List<String> a=SdFiles.entries("http://cam:80","/sd/","<a href='20261129/'>d</a><a href='http://else/sd/x.mp4'>x</a><a href='../'>p</a><a href='clip.264'>v</a><a href='%2e%2e/x.mp4'>p</a>");assertEquals(Arrays.asList("/sd/clip.264","/sd/20261129/"),a);}
 @Test public void cgiAcknowledgement(){assertTrue(Control.accepted("[Succeed]"));assertTrue(Control.accepted("[Success]"));assertFalse(Control.accepted("[Error]"));}
}
