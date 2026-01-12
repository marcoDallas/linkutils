/*
 * LinkUtils
 *
 * Copyright (C) 2013-2026: Marco Dalla Libera
 *
 * LinkUtils is free software; you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation; either version 3 of the License, or
 * (at your option) any later version.
 *
 * LinkUtils is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with this program; if not, write to the Free Software
 * Foundation, Inc., 51 Franklin Street, Fifth Floor, Boston,
 * MA 02110-1301, USA.
 */
package linkutils;

import java.awt.Desktop;
import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Questa classe fornisce vari metodi per interagire con l'apertura e la gestione dei link
 * @author Marco Dalla Libera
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
