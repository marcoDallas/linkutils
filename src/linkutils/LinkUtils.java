package linkutils;

import java.awt.Desktop;
import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Questa classe fornisce vari metodi per interagire con l'apertura e la gestione dei link
 * @author marco
 *
 */
public class LinkUtils {
	/**
	 * Apre il link passato in firefox, non esegue un controllo sulla correttezza del link
	 * @param link il link da aprire in firefox
	 * @return true se l'apertura è andata a buon fine, false altrimenti
	 */
	public boolean openFirefox(String link){
        ProcessBuilder pb=new ProcessBuilder("firefox",link);
        try {
            pb.start();
        } catch (IOException ex) {
            Logger.getLogger(LinkUtils.class.getName()).log(Level.SEVERE, null, ex);
            return false;
        }
		return true;
	}
	/**
	 * Tenta di aprire il browser di default utilizzando la classe Desktop
	 * @param link il link da aprire nel browser
	 * @return 0 se l'apertura è avvenuta correttamente, -1 se la classe Desktop non è supportata,
	 * 			-2 se il link non è corretto, -3 se si è verificato un errore nell'esecuzione del browser.
	 */
	public int openDefaultWebBrowser(String link){
		if(Desktop.isDesktopSupported()){
			Desktop desktop=Desktop.getDesktop();
			if(desktop.isSupported(Desktop.Action.BROWSE)){
				URI uri=null;
				try {
					uri = new URI(link);
				} catch (URISyntaxException e) {
					e.printStackTrace();
					return -2;//link non corretto
				}
				try {
					desktop.browse(uri);
				} catch (IOException e) {
					e.printStackTrace();
					return -3;//errore nell'apertura del browser
				}
			}//if
		}//if
		return -1; //classe Desktop non supportata
	}
}
