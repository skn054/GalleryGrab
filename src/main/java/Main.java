import java.net.MalformedURLException;
import java.net.URL;
import java.util.List;

import okhttp3.OkHttpClient;
import rippers.GenericHttpRipper;
import rippers.Ripper;

public class Main {
	
	public static void main(String args[]) {
		
		 String testUrl = "https://commons.wikimedia.org/wiki/Category:Featured_pictures_of_landscapes";
		 
		
		 
		 Ripper ripper = new GenericHttpRipper();
		 try {
			URL url = new URL(testUrl);
			 List<URL> imageUrls =  ripper.getFileUrls(url);
			 for (URL imageUrl : imageUrls) {
                 System.out.println(" - " + imageUrl);
             }
		} catch (MalformedURLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		 
	}

}
