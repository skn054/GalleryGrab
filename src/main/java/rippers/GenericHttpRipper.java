package rippers;

import java.io.IOException;
import java.net.URL;
import java.net.http.HttpClient;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;

import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;

public class GenericHttpRipper implements Ripper{

	@Override
	public List<URL> getFileUrls(URL url) throws Exception {
		// TODO Auto-generated method stub
		OkHttpClient client = net.HttpClient.client;
		Request request = new Request.Builder()
				.header("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64; rv:109.0) Gecko/20100101 Firefox/117.0")
				.url(url)
				.build();
		
		String htmlContent;
		try(Response response = client.newCall(request).execute()) {
			
				if(!response.isSuccessful()) throw new IOException("Unexpected Code"+ response);
				
			    htmlContent = response.body().string();
		}
		// parse html
		Document doc = Jsoup.parse(htmlContent,url.toExternalForm());
		List<Element> elements =  doc.select("img");
		List<String> imageUrls = new ArrayList<>();
		for(Element element : elements) {
			String imageUrl =  element.attr("abs:src");
			if(!imageUrl.isEmpty()) {
				imageUrls.add(imageUrl);
			}
		}
		
		return imageUrls.stream().map(urlString ->{
			try {
				return new URL(urlString);
			}catch(Exception e) {
				return null;
			}
		}).filter(java.util.Objects::nonNull)
			.collect(Collectors.toList());
		
			
		
	}

}
