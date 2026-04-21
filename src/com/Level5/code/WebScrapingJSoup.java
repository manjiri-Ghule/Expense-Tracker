//Level 5 - Task 1: Web scraping using JSoup

package com.Level5.code;

import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;
import org.jsoup.Jsoup;

public class WebScrapingJSoup {

	public static void main(String[] args) throws Exception{
		
		Document doc = Jsoup.connect("https://en.wikipedia.org/wiki/Web_scraping")
		        .userAgent("Mozilla/5.0") // third party API to extract data
		        .get();
		System.out.println("Title: " + doc.title());
		
		
		
		// get all headings from website
		System.out.println("\n----- HEADINGS -----");
		Elements head = doc.select("h1,h2");
		for(Element e : head)
		{
			System.out.println(e.text());
		}
		
		
		// get paragraph from website starts with p
		System.out.println("\n----- Paragraphs -----");
		Elements pargph = doc.select("p");
		int count = 0;
		for(Element p : pargph)
		{
			System.out.println(p.text());
			if (++count == 3) break;
		}
		
		
		// get Links availabe in website
		System.out.println("\n----- Links -----\n");
		Elements link = doc.select("a[href]");
		int countlink = 0;
		for(Element l : link)
		{
			System.out.println(l.text() + " - " + l.absUrl("href"));
			if(++countlink == 3) break;   // limit with different count
		}
		
		
		
		System.out.println("\n----- Main Content -----\n");
		Elements maincont = doc.select("#mw-content-text p");
		int countM = 0;
		for(Element mn : maincont)
		{
			System.out.println(mn.text());
			if(++countM == 1) break;
		}
		
		//it will extract only main content links
		/*System.out.println("\n----- Inside Links -----\n");
		Elements linkInside = doc.select("#mw-content-text a[href]");
		System.out.println(linkInside);
		
		// it will extract 1st image
		System.out.println("\n----- Images -----\n");
		String img = doc.select("img").attr("src");
		System.out.println(img);*/
		
	}
	
}
