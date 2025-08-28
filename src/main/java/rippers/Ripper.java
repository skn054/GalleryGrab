package rippers;

import java.net.URL;
import java.util.List;

public interface Ripper {
	
	List<URL> getFileUrls(URL url) throws Exception;

}
