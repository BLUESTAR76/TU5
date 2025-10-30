package nz.ac.massey.cs.rss.runner;

import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.net.URL;
import java.util.List;
import javax.xml.bind.JAXBContext;
import javax.xml.bind.JAXBElement;
import javax.xml.bind.Unmarshaller;
import nz.ac.massey.cs.sdc.parsers.Rss;
import nz.ac.massey.cs.sdc.parsers.RssChannel;
import nz.ac.massey.cs.sdc.parsers.RssItem;

public class RssParserRunner {
    public static void main(String[] args) {
        try {
            InputStream inputStream;
            /*本地版
            String localFilePath = "media-technology.xml";
            inputStream = new FileInputStream(new File(localFilePath));*/
            String rssUrl = "http://rss.sina.com.cn/news/marquee/ddt.xml";//网络版-
            // 若处于代理环境（如梅西大学校园网），取消以下注释并配置代理
            // System.setProperty("http.proxyHost", "turcache.massey.ac.nz");
            // System.setProperty("http.proxyPort", "8080");
            // System.setProperty("https.proxyHost", "turcache.massey.ac.nz");
            // System.setProperty("https.proxyPort", "8080");
            // 从网络获取输入流
            URL url = new URL(rssUrl);
            inputStream = url.openStream();//网络版

            JAXBContext jaxbContext = JAXBContext.newInstance("nz.ac.massey.cs.sdc.parsers");
            Unmarshaller unmarshaller = jaxbContext.createUnmarshaller();
            Rss rss = (Rss) unmarshaller.unmarshal(inputStream);
            RssChannel channel = rss.getChannel();
            List<RssItem> items = channel.getItem();

            for (RssItem item : items) {
                for (Object obj : item.getTitleOrDescriptionOrLink()) {
                    if (obj instanceof JAXBElement) {
                        JAXBElement<?> element = (JAXBElement<?>) obj;
                        String name = element.getName().getLocalPart();
                        Object value = element.getValue();
                        if (value instanceof String) {
                            String valueStr = (String) value;
                            switch (name) {
                                case "title":
                                    System.out.println("title: " + valueStr);
                                    break;
                                case "description":
                                    System.out.println("description:\n" + valueStr);
                                    break;
                                case "link":
                                    System.out.println("link:\n" + valueStr);
                                    break;
                                case "pubDate":
                                    System.out.println("pubDate: " + valueStr);
                                    break;
                            }
                        }
                    }
                }
                System.out.println("\n");
            }

            inputStream.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}