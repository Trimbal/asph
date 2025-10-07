
// Copyright (c) 2015 MENESR

package habillage;

/**

 */
import java.util.Vector;
import java.util.Iterator;
import java.sql.Connection;
import java.awt.Font;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;


import org.apache.poi.hssf.usermodel.HSSFCellStyle;
import org.apache.poi.hssf.usermodel.HSSFDataFormat;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.hssf.usermodel.HSSFSheet;

import org.apache.poi.hssf.usermodel.HSSFFont;
import org.apache.poi.hssf.usermodel.HSSFRichTextString;
import org.apache.poi.hssf.usermodel.HSSFRow;
import org.apache.poi.hssf.usermodel.HSSFCell;
import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.FillPatternType;
import org.apache.poi.ss.usermodel.HorizontalAlignment;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.VerticalAlignment;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.hslf.model.Sheet;
//import org.apache.poi.hssf.util.HSSFFont;
import org.apache.poi.hssf.record.FontRecord;

import bdd.*;

//import org.apache.poi.hssf.usermodel.examples.*

public class FichierExportExcel {

	private int 		annee;
    private static HSSFCellStyle _style;
    private String[] 	rubriquesChoisies;
    /** cleEtabPourLabNum est utilisee pour identifier l'etab de reference pour les donnees etab-dependantes (label, numero et idEtab) */
    private String cleEtabPourLabNum;
	private IdentRepStruct userDemandeExport;

	/**
	 * Constructor
	 */
	public FichierExportExcel() {
	}

	public void construireFichier(FileWriter fw, Vector listeStruct) throws IOException {
		// non implémentée
	}
	
    public FileOutputStream construireFichier(FileOutputStream output, Vector listeStruct, String typeExport,Connection conn) throws IOException {
    	try{
        	HSSFWorkbook wb = new HSSFWorkbook();
            HSSFSheet feuille = wb.createSheet("listePia");

            _style = wb.createCellStyle();
            _style.setWrapText(true);
            _style.setShrinkToFit(true);
            
           //style.setVerticalAlignment(HSSFCellStyle.VERTICAL_TOP);

            if("simple".equals(typeExport)||"mult".equals(typeExport)){
            // 	exportSimple(wb,feuille, listeStruct, conn,typeExport);
            	//exportSimplePart(wb,feuille,listeStruct,conn);
            	exportRich(wb,feuille,listeStruct,conn);
            }
            else if ("public".equals(typeExport))
            	exportRichPublic(wb,feuille,listeStruct,conn);
            else{
            	String[] donnees = new String[]{"", "", "", ""};
                for(int j=0; j<rubriquesChoisies.length; j++){
                	if("ADR".equals(rubriquesChoisies[j])) donnees[0] = "ADR";
                    if("ETAB".equals(rubriquesChoisies[j])) donnees[1] = "ETAB";
                    if("ORG".equals(rubriquesChoisies[j])) donnees[2] = "ORG";
                    if("DS".equals(rubriquesChoisies[j])) donnees[3] = "DS";
                    //System.out.println("rubriques = "+_rubriquesChoisies[j]);
                }
     //       	exportPerso(feuille, listeStruct, donnees, getConn());
            }
            wb.write(output);
        }
        catch(Exception e){
        	commun.Log.error(this, "erreur dans construireFichier : "+e);
        }
        return output;
    }

    /**
     AG : le mardi 19/12/2017, suite à demande Moa, Stephan Sirven du 14/12/2017
    *
    * Le Mardi 31 Juillet 2018 - Suppression de la colonne en double (datfin ) 
    * c'est à dire
    * la cinquième en partant de zéro ou F 
    * 
    * => rajout de la colonne région le 19_03_2020 
    * 
    */
    public void exportSimplePart(HSSFWorkbook wb,HSSFSheet feuille, Vector listeStruct, Connection conn) throws Exception {
    	try{
    		String libPart="";
        	// objet ligne
            HSSFRow r = null;
            // object cellule
            HSSFCell c = null;
            
            Action st2=new Action();
            
            
            HSSFCellStyle style;
            
            HSSFCellStyle style2;
            HSSFCellStyle style3;
    		HSSFDataFormat format = wb.createDataFormat();
    		style = wb.createCellStyle();
    		style.setBorderBottom((short)0);
    		style.setWrapText(true);
    		style.setAlignment((short)1024);
    		style3 = wb.createCellStyle();
    		style3.setBorderBottom((short)0);
    		style3.setWrapText(true);
    		style3.setVerticalAlignment((short)1024);

            // 1° ligne : intitules colonnes
            r = feuille.createRow((short)0);

            

            style2=wb.createCellStyle();
            style2.setWrapText(true);
            style2.setBorderTop((short)0);
            HSSFFont font = wb.createFont();  
            font.setFontHeightInPoints((short)12);  
            font.setFontName("Courier New");  
            font.setItalic(true);
            font.setBold(true);
            font.setColor((short)56);
           // font.setStrikeout(true);  
            // Applying font to the style  
            //  style2.setFillBackgroundColor(IndexedColors.BRIGHT_GREEN.getIndex());
            style2.setFont(font);
            
            
            r.setRowStyle(style2);
            //r.setHeightInPoints((float)30);
            r.isFormatted();            
            // rajout de la clé Menesr
           
            
            c=r.createCell((short)0);
            c.setCellValue("Otp Anr");
            c.setCellStyle(style3);
            
            c = r.createCell((short)1);
            c.setCellValue("Type Pia");
            c.setCellStyle(style2);
            c = r.createCell((short)2);
           // c.setCellValue("Otp");
           // c = r.createCell((short)2);
            c.setCellValue("Acronyme");
            c.setCellStyle(style2);
            c = r.createCell((short)3);
            c.setCellValue("Libellé");
            c.setCellStyle(style2);
            c=r.createCell((short)4);
            c.setCellValue("Début de la convention attributive d'aide");
            c.setCellStyle(style2);
            c=r.createCell((short) 5);
            c.setCellValue("Fin de la convention attributive d'aide");
            c.setCellStyle(style2);
      //     c=r.createCell((short) 5);
      //      c.setCellValue("Date fin");
            c = r.createCell((short)6);            
            c.setCellValue("Domaine");
            c.setCellStyle(style2);
            c = r.createCell((short)7);
            c.setCellValue("Projet intégré à une Idex/Isite");
            c.setCellStyle(style2);
            c=r.createCell((short) 8);
            c.setCellValue("Groupement associé à l'établissement coordinateur");
            c.setCellStyle(style2);
            c=r.createCell((short) 9);
            c.setCellValue("Région associée à l'établissement coordinateur");
            c.setCellStyle(style2);
            c = r.createCell((short)10);
            c.setCellValue("Etablissement coordinateur");
            c.setCellStyle(style2);
            c = r.createCell((short)11);
            c.setCellValue("Etablissements partenaires");
            c.setCellStyle(style2);
            c = r.createCell((short)12);
            c.setCellStyle(style2);
            c.setCellValue("Dotation non \nconsommable");
            c.setCellStyle(style2);
            c=r.createCell((short)13);
            c.setCellValue(new HSSFRichTextString("Intérêts de la dotation\n non consommable"));
            c.setCellStyle(style2);
            c=r.createCell((short)14);
            c.setCellValue("Dotation consommable");
            c.setCellStyle(style2);
            c=r.createCell((short)15);
            c.setCellValue("Versements réalisés\nau 31/12/2018");
            c.setCellStyle(style2);
            c = r.createCell((short)16);
            c.setCellValue("Type partenaire");
            c.setCellStyle(style2);
            
            // 
                      
           
            
            ProjPart pp=new ProjPart();
            
            
            Vector <ProjPart> vp= new Vector <ProjPart> ();
	        

            // pour chaque struture du vecteur, creation d'une ligne
            
           for (int i=0;i < listeStruct.size();i++){
            	ActionPia st = (ActionPia) listeStruct.elementAt(i);
                
                r = feuille.createRow(i+1);

                c = r.createCell((short)0);
                c.setCellValue(st.getOtp_anr());

                c = r.createCell((short)1);
                c.setCellValue(st.getTypeAction());

               // c = r.createCell((short)1);
            //	c.setCellValue(st.getOtp());

            	c = r.createCell((short)2);
                c.setCellValue(st.getAcronyme());
                
                c = r.createCell((short)3);
                c.setCellValue(st.getLibAction());
                c.setCellStyle(style);
          	
                // Le 08/01/2015 , ajout de la date 
                
                c=r.createCell((short)4);
                if (st.getDatePM()!=null&&st.getDatePM().length()>0)
                {
                String datPm=st.getDatePM().substring(8,10)+"-"+st.getDatePM().substring(5,7)+
						  "-"+st.getDatePM().substring(0,4);
                c.setCellValue(datPm);
                }
                
                c = r.createCell((short)5);
            	if (st.getDtfinconv()!=null) { 
    				  String datFr=st.getDtfinconv().substring(8,10)+"-"+st.getDtfinconv().substring(5,7)+
   						  "-"+st.getDtfinconv().substring(0,4);	
                  c.setCellValue(datFr);
       			}
                // dtfin à créer dans la classe
                //c=r.createCell((short)5);
                //c.setCellValue("");
                
            	c = r.createCell((short)6);
            	c.setCellValue(st.getDomaine());
            	
            	if (st.getIdex()!=null) {
             		ActMere  actm=new ActMere();
             		String idex=st.getTypRatt();
             		System.out.println(st.getIdex());
             		actm.litActMere(conn,st.getIdex().trim());
             		c = r.createCell((short)7);
                 	c.setCellValue(actm.getAcronyme());
                 	        		}
             	else {
             		c = r.createCell((short)7);
                 	c.setCellValue("");
             	}
            	
            	c = r.createCell((short)8);
            	c.setCellValue(st.getSit().getLib());
            	c.setCellStyle(style);
            	
            	c = r.createCell((short)9);
            	c.setCellValue(st.getReg().getLibReg());
            	c.setCellStyle(style);

            	/*
            	c = r.createCell((short)8);
            	c.setCellValue(st.getEtab().getTypEtab());
            	
            	c = r.createCell((short)7);
            	c.setCellValue(st.getEtab().getLibelle());
            	
            	
            	c = r.createCell((short)9);
            	c.setCellValue(st.getCom().getLibcom());
            	
            	c=r.createCell((short)10);
            	style.setDataFormat(format.getFormat("#,###.00"));
            	c.setCellStyle(style);
            	c.setCellValue(st.getDc());
            	
            	c=r.createCell((short)11);
            	style.setDataFormat(format.getFormat("#,###.00"));
            	c.setCellStyle(style);
            	c.setCellValue(st.getDnc());
        		
            	c=r.createCell((short)12);
            	style.setDataFormat(format.getFormat("#,###.00"));
            	c.setCellStyle(style);
            	c.setCellValue(st.getIdnc());
            	

                c = r.createCell((short)13);
             	c.setCellValue(st.getOtp());
             	*/
                pp=st.getpCoord(conn, st.getOtp());
               
             
                String libcoord=pp.getLibpart();
                
             
                c = r.createCell((short)10);
            	c.setCellValue(libcoord);
            	
            	libPart="";
            	vp=st.getvPart(conn, st.getOtp());
    	        st.setvPart(vp);
    	        int nb = vp.size();
    	        int second=0;
    			for (int ii=0;ii<nb;ii++) {
    				if (second>0) libPart+=";";
    				libPart +=vp.elementAt(ii).getLibpart();
    				second++; 
             }
    			c=r.createCell((int)11);
    			c.setCellStyle(_style);
    		
    			c.setCellValue(libPart);
    			
    			vp.clear();
    			

            	c=r.createCell((short)12);
            	style.setDataFormat(format.getFormat("###,###,###.00"));
            	c.setCellStyle(style);
            	c.setCellValue(st.getDnc());
            	

            	c=r.createCell((short)13);
            	style.setDataFormat(format.getFormat("###,###,###.00"));
            	c.setCellStyle(style);
            	c.setCellValue(st.getIdnc());
            	

            	c=r.createCell((short)14);
            	style.setDataFormat(format.getFormat("###,###,###.00"));
            	c.setCellStyle(style);
            	c.setCellValue(st.getDc());
            	
            	c=r.createCell((short)15);
            	style.setDataFormat(format.getFormat("###,###,###.00"));
            	c.setCellStyle(style);
                st2=st.getLitverst(conn,st.getOtp());           
            	c.setCellValue(st2.getVerst());
            	
            	c = r.createCell((short)16);
            	c.setCellValue(st.getLibtetab());
            	
            	
           }
           //feuille.autoSizeColumn(16);
           feuille.setColumnWidth(0, 15*256);
           feuille.setColumnWidth(1, 20*256);
           feuille.setColumnWidth(2,30*256);
           feuille.setColumnWidth(3, 40*256);
           feuille.setColumnWidth(4, 20*256);
           feuille.setColumnWidth(5, 20*256);
           feuille.setColumnWidth(6, 20*256);
           feuille.setColumnWidth(7, 20*256);
           feuille.setColumnWidth(11, 40*256);
           feuille.setColumnWidth(15, 20*256);
           feuille.setColumnWidth(14, 20*256);
           feuille.setColumnWidth(13, 20*256);
           feuille.setColumnWidth(12, 20*256);
           feuille.setColumnWidth(10, 20*256);
           feuille.setColumnWidth(8, 25*256);
           feuille.setColumnWidth(9, 25*256);
           feuille.setAutobreaks(true);
           feuille.autoSizeColumn(16);
           	pp=null;
           	vp=null;
            //System.out.println("i="+i);
        }
        catch(Exception e){
        	throw e;
        }
    }
    
    
    /**
    
    Cette version c'est suite à demande MOA - pr cellules vers le haut, du cp
    un style pour chaque cellule 
   
   
   
   */
   public void exportRich(HSSFWorkbook wb,HSSFSheet feuille, Vector listeStruct, Connection conn) throws Exception {
   	try{
   		String libPart="";
       	// objet ligne
           HSSFRow r = null;
           HSSFCell c=null;
           
           // juste temporaire 
           
           HSSFCellStyle style;
           
           HSSFCellStyle style2;
           HSSFCellStyle style3;
   		HSSFDataFormat format = wb.createDataFormat();
   		style = wb.createCellStyle();
   		style.setBorderBottom((short)0);
   		style.setWrapText(true);
   		style.setAlignment((short)1024);
   		
   		// fin temporaire 
           // object cellule
         //  HSSFCell c = null;
           
           ActionPia st2=new ActionPia();
           
           
                      // 1° ligne : intitules colonnes
           r = feuille.createRow((short)0);

          

           
           HSSFFont font = wb.createFont();  
           //font.setFontHeightInPoints((short)12);  
           font.setFontName("Arial"); 
           org.apache.poi.ss.usermodel.Font fonte = wb.createFont();  
           fonte.setFontHeightInPoints((short)12);  
           fonte.setFontName("Arial");
           fonte.setBold(true);
           fonte.setItalic(true);
           fonte.setBold(true);
           fonte.setColor((short)56);
          
           //font.setItalic(true);
           //font.setBold(true);
           //font.setColor((short)56);
          // font.setStrikeout(true);  
           // Applying font to the style  
           //  style2.setFillBackgroundColor(IndexedColors.BRIGHT_GREEN.getIndex());
           
           
           
           //r.setHeightInPoints((float)30);
          // r.isFormatted();            
           // rajout de la clé Menesr
          
          
           createEnt(wb,r,0,"Otp anr",fonte);
           createEnt(wb,r,1,"Type Pia",fonte);
           createEnt(wb,r,2,"Acronyme",fonte);
           createEnt(wb,r,3,"Libellé",fonte);
           createEnt(wb,r,4,"Début de la convention attributive d'aide",fonte);
           createEnt(wb,r,5,"Fin de la convention attributive d'aide",fonte);
           createEnt(wb,r,6,"Domaine",fonte);
           createEnt(wb,r,7,"Projet intégré à une Idex/Isite",fonte);
           createEnt(wb,r,8,"Groupement associé à l'établissement coordinateur",fonte);
           createEnt(wb,r,9,"Région associée à l'établissement coordinateur",fonte);
           createEnt(wb,r,10,"Etablissement coordinateur",fonte);
           createEnt(wb,r,11,"Etablissements partenaires",fonte);
           createEnt(wb,r,12,"Dotations",fonte);
           createEnt(wb,r,13,"Versements",fonte);
           createEnt(wb,r,14,"Dévolution dotation non consommable",fonte);
          // createEnt(wb,r,15,"Versements réalisés\nau 31/12/2018",fonte);
           createEnt(wb,r,15,"Type partenaire",fonte);
           
           
           // 
                     
          
           
           ProjPart pp=new ProjPart();
           
           
           Vector <ProjPart> vp= new Vector <ProjPart> ();
	        

           // pour chaque struture du vecteur, creation d'une ligne
           
          for (int i=0;i < listeStruct.size();i++){
           	ActionPia st = (ActionPia) listeStruct.elementAt(i);
               
               r = feuille.createRow(i+1);
               createCell(wb,r,0,st.getOtp_anr(),font);
                              
               createCell(wb,r,1,st.getTypeAction(),font);
               
               createCell(wb,r,2,st.getAcronyme(),font);
               
                              
               createCell(wb,r,3,st.getLibAction(),font);
                        	
               // Le 08/01/2015 , ajout de la date 
               
               
               if (st.getDatePM()!=null&&st.getDatePM().length()>0)
               {
               String datPm=st.getDatePM().substring(8,10)+"-"+st.getDatePM().substring(5,7)+
						  "-"+st.getDatePM().substring(0,4);
               createCell(wb,r,4,datPm,font);
               }
               
               
           	if (st.getDtfinconv()!=null) { 
   				  String datFr=st.getDtfinconv().substring(8,10)+"-"+st.getDtfinconv().substring(5,7)+
  						  "-"+st.getDtfinconv().substring(0,4);	
                 createCell(wb,r,5,datFr,font);
      			}
               // dtfin à créer dans la classe
               //c=r.createCell((short)5);
               //c.setCellValue("");
               
           	
           	createCell(wb,r,6,st.getDomaine(),font);
           	
           	if (st.getIdex()!=null) {
            		ActMere  actm=new ActMere();
            		String idex=st.getTypRatt();
            		System.out.println(st.getIdex());
            		actm.litActMere(conn,st.getIdex().trim());
            		
                	createCell(wb,r,7,actm.getAcronyme(),font);
                	        		}
            	else {
            		
                	createCell(wb,r,7,"",font);
            	}
           	
           	
           	createCell(wb,r,8,st.getSit().getLib(),font);
           	
           	
           	
           	createCell(wb,r,9,st.getReg().getLibReg(),font);
           	

           	  pp=st.getpCoord(conn, st.getOtp());
              
            
               String libcoord=pp.getLibpart();
               
            
            
           	createCell(wb,r,10,libcoord,font);
           	
           	libPart="";
           	vp=st.getvPart(conn, st.getOtp());
   	        st.setvPart(vp);
   	        int nb = vp.size();
   	        int second=0;
   			for (int ii=0;ii<nb;ii++) {
   				if (second>0) libPart+=";";
   				libPart +=vp.elementAt(ii).getLibpart();
   				second++; 
            }
   			
   			createCell(wb,r,11,libPart,font);
   			
   			vp.clear();
   			

           	c=r.createCell((int)12);
           	_style.setDataFormat(format.getFormat("###,###,###.00"));
           	c.setCellStyle(_style);
            c.setCellValue(st.getDc());
           	

           	c=r.createCell((int)13);
           	_style.setDataFormat(format.getFormat("###,###,###.00"));
           	c.setCellStyle(_style);
           	c.setCellValue(st.getVt());
           	

           	c=r.createCell((int)14);
           _style.setDataFormat(format.getFormat("###,###,###.00"));
           c.setCellStyle(_style);
           	c.setCellValue(st.getDnc());
           	
           	/*
           	c=r.createCell((int)15);
           _style.setDataFormat(format.getFormat("###,###,###.00"));
           	c.setCellStyle(_style);
               st2=st.getLitverst(conn,st.getOtp());           
           	c.setCellValue(st2.getVerst());
           	*/
           	//c = r.createCell((short)16);
           	createCell(wb,r,15,st.getLibtetab(),font);
           	
           	
          }
          //feuille.autoSizeColumn(16);
          feuille.setColumnWidth(0, 15*256);
          feuille.setColumnWidth(1, 20*256);
          feuille.setColumnWidth(2,30*256);
          feuille.setColumnWidth(3, 40*256);
          feuille.setColumnWidth(4, 20*256);
          feuille.setColumnWidth(5, 20*256);
          feuille.setColumnWidth(6, 20*256);
          feuille.setColumnWidth(7, 20*256);
          feuille.setColumnWidth(11, 40*256);
          feuille.setColumnWidth(15, 20*256);
          feuille.setColumnWidth(14, 20*256);
          feuille.setColumnWidth(13, 20*256);
          feuille.setColumnWidth(12, 20*256);
          feuille.setColumnWidth(10, 20*256);
          feuille.setColumnWidth(8, 25*256);
          feuille.setColumnWidth(9, 25*256);
          feuille.setAutobreaks(true);
        //  feuille.autoSizeColumn(15);
          	pp=null;
          	vp=null;
           //System.out.println("i="+i);
       }
       catch(Exception e){
       	throw e;
       }
   }
   
   /*
    * Le Mercredi 24 Juin 2020 , export joli public
    * 
    */

   public void exportRichPublic(HSSFWorkbook wb,HSSFSheet feuille, Vector listeStruct, Connection conn) throws Exception {
	   	try{
	   		String libPart="";
	       	// objet ligne
	           HSSFRow r = null;
	           HSSFCell c=null;
	           
	           // juste temporaire 
	           
	           HSSFCellStyle style;
	           
	           HSSFCellStyle style2;
	           HSSFCellStyle style3;
	   		HSSFDataFormat format = wb.createDataFormat();
	   		style = wb.createCellStyle();
	   		style.setBorderBottom((short)0);
	   		style.setWrapText(true);
	   		style.setAlignment((short)1024);
	   		
	   		// fin temporaire 
	           // object cellule
	         //  HSSFCell c = null;
	           
	           ActionPia st2=new ActionPia();
	           
	           
	                      // 1° ligne : intitules colonnes
	           r = feuille.createRow((short)0);

	          

	           
	           HSSFFont font = wb.createFont();  
	           //font.setFontHeightInPoints((short)12);  
	           font.setFontName("Arial"); 
	           org.apache.poi.ss.usermodel.Font fonte = wb.createFont();  
	           fonte.setFontHeightInPoints((short)12);  
	           fonte.setFontName("Arial");
	           fonte.setBold(true);
	           fonte.setItalic(true);
	           fonte.setBold(true);
	           fonte.setColor((short)56);
	          
	           //font.setItalic(true);
	           //font.setBold(true);
	           //font.setColor((short)56);
	          // font.setStrikeout(true);  
	           // Applying font to the style  
	           //  style2.setFillBackgroundColor(IndexedColors.BRIGHT_GREEN.getIndex());
	           
	           
	           
	           //r.setHeightInPoints((float)30);
	          // r.isFormatted();            
	           // rajout de la clé Menesr
	          
	          
	           createEnt(wb,r,0,"Otp anr",fonte);
	           createEnt(wb,r,1,"Type Pia",fonte);
	           createEnt(wb,r,2,"Acronyme",fonte);
	           createEnt(wb,r,3,"Libellé",fonte);
	           createEnt(wb,r,4,"Début de la convention attributive d'aide",fonte);
	           createEnt(wb,r,5,"Fin de la convention attributive d'aide",fonte);
	           createEnt(wb,r,6,"Domaine",fonte);
	           createEnt(wb,r,7,"Projet intégré à une Idex/Isite",fonte);
	           createEnt(wb,r,8,"Groupement associé à l'établissement coordinateur",fonte);
	           createEnt(wb,r,9,"Région associée à l'établissement coordinateur",fonte);
	           createEnt(wb,r,10,"Etablissement coordinateur",fonte);
	           createEnt(wb,r,11,"Etablissements partenaires",fonte);
	           /*
	           createEnt(wb,r,12,"Dotation non consommable",fonte);
	           createEnt(wb,r,13,"Intérêts de la dotation non consommable",fonte);
	           createEnt(wb,r,14,"Dotation consommable",fonte);
	           createEnt(wb,r,15,"Versements réalisés\nau 31/12/2018",fonte);
	           createEnt(wb,r,16,"Type partenaire",fonte);
	           
	           */
	           // 
	                     
	          
	           
	           ProjPart pp=new ProjPart();
	           
	           
	           Vector <ProjPart> vp= new Vector <ProjPart> ();
		        

	           // pour chaque struture du vecteur, creation d'une ligne
	           
	          for (int i=0;i < listeStruct.size();i++){
	           	ActionPia st = (ActionPia) listeStruct.elementAt(i);
	               
	               r = feuille.createRow(i+1);
	               createCell(wb,r,0,st.getOtp_anr(),font);
	                              
	               createCell(wb,r,1,st.getTypeAction(),font);
	               
	               createCell(wb,r,2,st.getAcronyme(),font);
	               
	                              
	               createCell(wb,r,3,st.getLibAction(),font);
	                        	
	               // Le 08/01/2015 , ajout de la date 
	               
	               
	               if (st.getDatePM()!=null&&st.getDatePM().length()>0)
	               {
	               String datPm=st.getDatePM().substring(8,10)+"-"+st.getDatePM().substring(5,7)+
							  "-"+st.getDatePM().substring(0,4);
	               createCell(wb,r,4,datPm,font);
	               }
	               
	               
	           	if (st.getDtfinconv()!=null) { 
	   				  String datFr=st.getDtfinconv().substring(8,10)+"-"+st.getDtfinconv().substring(5,7)+
	  						  "-"+st.getDtfinconv().substring(0,4);	
	                 createCell(wb,r,5,datFr,font);
	      			}
	               // dtfin à créer dans la classe
	               //c=r.createCell((short)5);
	               //c.setCellValue("");
	               
	           	
	           	createCell(wb,r,6,st.getDomaine(),font);
	           	
	           	if (st.getIdex()!=null) {
	            		ActMere  actm=new ActMere();
	            		String idex=st.getTypRatt();
	            		System.out.println(st.getIdex());
	            		actm.litActMere(conn,st.getIdex().trim());
	            		
	                	createCell(wb,r,7,actm.getAcronyme(),font);
	                	        		}
	            	else {
	            		
	                	createCell(wb,r,7,"",font);
	            	}
	           	
	           	
	           	createCell(wb,r,8,st.getSit().getLib(),font);
	           	
	           	
	           	
	           	createCell(wb,r,9,st.getReg().getLibReg(),font);
	           	

	           	  pp=st.getpCoord(conn, st.getOtp());
	              
	            
	               String libcoord=pp.getLibpart();
	               
	            
	            
	           	createCell(wb,r,10,libcoord,font);
	           	
	           	libPart="";
	           	vp=st.getvPart(conn, st.getOtp());
	   	        st.setvPart(vp);
	   	        int nb = vp.size();
	   	        int second=0;
	   			for (int ii=0;ii<nb;ii++) {
	   				if (second>0) libPart+=";";
	   				libPart +=vp.elementAt(ii).getLibpart();
	   				second++; 
	            }
	   			
	   			createCell(wb,r,11,libPart,font);
	   			
	   			vp.clear();
	   			
                /*
	           	c=r.createCell((int)12);
	           	_style.setDataFormat(format.getFormat("###,###,###.00"));
	           	c.setCellStyle(_style);
	            c.setCellValue(st.getDnc());
	           	

	           	c=r.createCell((int)13);
	           	_style.setDataFormat(format.getFormat("###,###,###.00"));
	           	c.setCellStyle(_style);
	           	c.setCellValue(st.getIdnc());
	           	

	           	c=r.createCell((int)14);
	           _style.setDataFormat(format.getFormat("###,###,###.00"));
	           c.setCellStyle(_style);
	           	c.setCellValue(st.getDc());
	           	
	           	c=r.createCell((int)15);
	           _style.setDataFormat(format.getFormat("###,###,###.00"));
	           	c.setCellStyle(_style);
	               st2=st.getLitverst(conn,st.getOtp());           
	           	c.setCellValue(st2.getVerst());
	           	
	           	//c = r.createCell((short)16);
	           	createCell(wb,r,16,st.getLibtetab(),font);
	           	
	          */ 	
	          }
	          /*
	          //feuille.autoSizeColumn(16);
	           * 
	           */
	          feuille.setColumnWidth(0, 15*256);
	          feuille.setColumnWidth(1, 20*256);
	          feuille.setColumnWidth(2,30*256);
	          feuille.setColumnWidth(3, 40*256);
	          feuille.setColumnWidth(4, 20*256);
	          feuille.setColumnWidth(5, 20*256);
	          feuille.setColumnWidth(6, 20*256);
	          feuille.setColumnWidth(7, 20*256);
	          feuille.setColumnWidth(11, 40*256);
	          /*
	          feuille.setColumnWidth(15, 20*256);
	          feuille.setColumnWidth(14, 20*256);
	          feuille.setColumnWidth(13, 20*256);
	          feuille.setColumnWidth(12, 20*256);
	          */
	          feuille.setColumnWidth(10, 20*256);
	          feuille.setColumnWidth(8, 25*256);
	          feuille.setColumnWidth(9, 25*256);
	          feuille.setAutobreaks(true);
	          //feuille.autoSizeColumn(11);
	          	pp=null;
	          	vp=null;
	           //System.out.println("i="+i);
	       }
	       catch(Exception e){
	       	throw e;
	       }
	   }

    /**
      AG, le Lundi 18 Décembre 2017 
      
      Pour export, accès libre sans authentification 
      
      Sans données financières, il y a 9 colonnes 
      
      --> rajout d'une dixième colonne, après le site => la région 19/03/2020
     * 
     */
     public void exportSimplePublic(HSSFWorkbook wb,HSSFSheet feuille, Vector listeStruct, Connection conn) throws Exception {
     	try{
     		String libPart="";
         	// objet ligne
             HSSFRow r = null;
             // object cellule
             HSSFCell c = null;
             
             HSSFCellStyle style;
     		HSSFDataFormat format = wb.createDataFormat();
     		style = wb.createCellStyle();
             // 1° ligne : intitules colonnes
             r = feuille.createRow((short)0);
             // rajout de la clé Menesr 
             c = r.createCell((short)0);
             c.setCellValue("Type Pia");
             c = r.createCell((short)1);
            // c.setCellValue("Otp");
            // c = r.createCell((short)2);
             c.setCellValue("Acronyme");
             c = r.createCell((short)2);
             c.setCellValue("Libellé");
             c=r.createCell((short)3);
             c.setCellValue("Date init.");
             c = r.createCell((short)4);            
             c.setCellValue("Domaine");
             c = r.createCell((short)5);
             c.setCellValue("IDEX/ISITE");
             c = r.createCell((short)6);
             c.setCellValue("Groupement");
             c = r.createCell((short)7);
             c.setCellValue("Région");
             c = r.createCell((short)8);
             c.setCellValue("Etab Coord");
             c = r.createCell((short)9);
             c.setCellValue("Etab Part");
             c=r.createCell((short)10);
             c.setCellValue("Date fin");           
            
             
             ProjPart pp=new ProjPart();
             
             
             Vector <ProjPart> vp= new Vector <ProjPart> ();
 	        

             // pour chaque struture du vecteur, creation d'une ligne
             
            for (int i=0;i < listeStruct.size();i++){
             	ActionPia st = (ActionPia) listeStruct.elementAt(i);
                 
                 r = feuille.createRow(i+1);

                 c = r.createCell((short)0);
                 c.setCellValue(st.getTypeAction());

                // c = r.createCell((short)1);
             //	c.setCellValue(st.getOtp());

             	c = r.createCell((short)1);
                 c.setCellValue(st.getAcronyme());
                 
                 c = r.createCell((short)2);
                 c.setCellValue(st.getLibAction());
           	
                 // Le 08/01/2015 , ajout de la date 
                 
                 c=r.createCell((short)3);
                 c.setCellValue(st.getDatePM());
                 
             	c = r.createCell((short)4);
             	c.setCellValue(st.getDomaine());
             	
             	if (st.getIdex()!=null) {
             		ActMere  actm=new ActMere();
             		String idex=st.getTypRatt();
             		System.out.println(st.getIdex());
             		actm.litActMere(conn,st.getIdex().trim());
             		c = r.createCell((short)5);
                 	c.setCellValue(actm.getAcronyme());
                 	        		}
             	else {
             		c = r.createCell((short)5);
                 	c.setCellValue("");
             	}
             		

             	c = r.createCell((short)6);
             	c.setCellValue(st.getSit().getLib());
             	
             	
             	c = r.createCell((short)7);
             	c.setCellValue(st.getReg().getLibReg());
             	
             	pp=st.getpCoord(conn, st.getOtp());
                             
                String libcoord=pp.getLibpart();
               
                c = r.createCell((short)8);
             	c.setCellValue(libcoord);
             	
             	libPart="";
             	vp=st.getvPart(conn, st.getOtp());
     	        st.setvPart(vp);
     	        int nb = vp.size();
     	        int second=0;
     			for (int ii=0;ii<nb;ii++) {
     				if (second>0) libPart+="\n";
     				libPart +=vp.elementAt(ii).getLibpart();
     				second++; 
              }
     			c=r.createCell((int)9);
     			c.setCellStyle(_style);
     		
     			c.setCellValue(libPart);
     			vp.clear();
     			
     			c=r.createCell((short)10);
     			if (st.getDtfinconv()!=null) { 
  				  String datFr=st.getDtfinconv().substring(8,10)+"-"+st.getDtfinconv().substring(5,7)+
  						  "-"+st.getDtfinconv().substring(0,4);	
                c.setCellValue(datFr);
     			}
            }
            feuille.autoSizeColumn(10);
            	pp=null;
            	vp=null;
             //System.out.println("i="+i);
         }
         catch(Exception e){
         	throw e;
         }
     }
    
    /*
     *  
     * 
     */

    public void exportSimple(HSSFWorkbook wb,HSSFSheet feuille, Vector listeStruct, Connection conn,String typ) throws Exception {
    	try{
    		String libPart="";
        	// objet ligne
            HSSFRow r = null;
            // object cellule
            HSSFCell c = null;
            
            HSSFCellStyle style;
    		HSSFDataFormat format = wb.createDataFormat();
    		style = wb.createCellStyle();
            // 1° ligne : intitules colonnes
            r = feuille.createRow((short)0);
            // rajout de la clé Menesr 
            //c=r.createCell((short)0);
           // c.setCellValue("Clé Menesr");
            c = r.createCell((short)0);
            c.setCellValue("Type Pia");
            c = r.createCell((short)1);
           // c.setCellValue("Otp");
           // c = r.createCell((short)2);
            c.setCellValue("Acronyme");
            c = r.createCell((short)2);
            c.setCellValue("Libellé");
            c=r.createCell((short)3);
            c.setCellValue("Date init.");
            c = r.createCell((short)4);            
            c.setCellValue("Domaine");
            c = r.createCell((short)5);
            c.setCellValue("Dépend");
            c=r.createCell((short)6);            
            c.setCellValue("Type partenaire");
            /*
            c = r.createCell((short)7);
            c.setCellValue("Libet");
            c = r.createCell((short)8);
            c.setCellValue("Codcom");
            c = r.createCell((short)9);
            c.setCellValue("Libcom");
            */
            c=r.createCell((short)7);
            c.setCellValue("Dotation Cons + intérêts");
            c=r.createCell((short)8);
            c.setCellValue("Versements effectués");
            //c=r.createCell((short)12);
            //c.setCellValue("Intérêts DNC");
            
            c = r.createCell((short)9);
            c.setCellValue("Otp");
            
            // ajout du coordinateur et des partenaires , le 23/02/2016
            
            c=r.createCell((short) 10);
            c.setCellValue("Etab Coord");
            
            c=r.createCell((short) 11);
            c.setCellValue("Site");
            
            /*
             * 
             * 
             * 
             */
            
            
            if ("mult".equals(typ))
            {
            	
            	for (int i=12;i<=16;i++)
            	{
            	
            	c=r.createCell((short)i);
            	c.setCellValue("20"+i);
            	}
            	
            	c=r.createCell((short)16);
            	c.setCellValue("2016 R");
            	
            	c=r.createCell((short)17);
            	c.setCellValue("2016 P");
            	
            	for (int i=18;i<=21;i++)
            	{
            	
            	c=r.createCell((short)i);
            	c.setCellValue("20"+(i-1));
            	}
            	
            	
            }
            
           
            
            ProjPart pp=new ProjPart();
            
            ActionPia st2=new ActionPia();
            
            
            Vector <ProjPart> vp= new Vector <ProjPart> ();
	        

            // pour chaque struture du vecteur, creation d'une ligne
            
           for (int i=0;i < listeStruct.size();i++){
            	ActionPia st = (ActionPia) listeStruct.elementAt(i);
                
                r = feuille.createRow(i+1);

               // c = r.createCell((short)0);
               // c.setCellValue(st.getCleAct());

                c = r.createCell((short)0);
                c.setCellValue(st.getTypeAction());

               // c = r.createCell((short)1);
            //	c.setCellValue(st.getOtp());

            	c = r.createCell((short)1);
                c.setCellValue(st.getAcronyme());
                
                c = r.createCell((short)2);
                c.setCellValue(st.getLibAction());
          	
                // Le 08/01/2015 , ajout de la date 
                
                c=r.createCell((short)3);
                c.setCellValue(st.getDatePM());
                
            	c = r.createCell((short)4);
            	c.setCellValue(st.getDomaine());
            	
            	c=r.createCell((short)5);
            	c.setCellValue(st.getTypRatt());

            	c = r.createCell((short)6);
            	c.setCellValue(st.getLibtetab());
            	/*
            	c = r.createCell((short)7);
            	c.setCellValue(st.getEtab().getLibelle());
            	
            	c = r.createCell((short)8);
            	c.setCellValue(st.getCom().getCodcom());
            	
            	c = r.createCell((short)9);
            	c.setCellValue(st.getCom().getLibcom());
            	*/
            	c=r.createCell((short)7);
            	style.setDataFormat(format.getFormat("#,###.00"));
            	c.setCellStyle(style);
            	c.setCellValue(st.getDc()+st.getIdnc());
            	
            	c=r.createCell((short)8);
            	style.setDataFormat(format.getFormat("#,###.00"));
            	c.setCellStyle(style);
                st2=st.getLitverst(conn,st.getOtp());           
            	c.setCellValue(st2.getVerst());
        		/*
            	c=r.createCell((short)12);
            	style.setDataFormat(format.getFormat("#,###.00"));
            	c.setCellStyle(style);
            	c.setCellValue(st.getIdnc());
            	*/

                c = r.createCell((short)9);
             	c.setCellValue(st.getOtp());
             	
                pp=st.getpCoord(conn, st.getOtp());
               
             
                String libcoord=pp.getLibpart();
                
             
                c = r.createCell((short)10);
            	c.setCellValue(libcoord);
            	
            	libPart="";
            	vp=st.getvPart(conn, st.getOtp());
    	        st.setvPart(vp);
    	        int nb = vp.size();
    	        int second=0;
    			for (int ii=0;ii<nb;ii++) {
    				if (second>0) libPart+="\n";
    				libPart +=vp.elementAt(ii).getLibpart();
    				second++; 
             }
    			c=r.createCell((int)11);
    			c.setCellStyle(_style);
    		
    			c.setCellValue(st.getSit().getLib());
    			vp.clear();
           }
           feuille.autoSizeColumn(12);
           	pp=null;
           	vp=null;
            //System.out.println("i="+i);
        }
        catch(Exception e){
        	throw e;
        }
    }

    
   private int getAnnee(){
    	return annee;
    }
    public void setAnnee(int annee){
    	annee = annee;
    }
    private String[] getRubriquesChoisies(){
    	return rubriquesChoisies;
    }
    public void setRubriquesChoisies(String[] rub){
    	rubriquesChoisies = rub;
    }
    
	public String getCleEtabPourLabNum() {
		return cleEtabPourLabNum;
	}
	public void setCleEtabPourLabNum(String cleEtabPourLabNum) {
		this.cleEtabPourLabNum = cleEtabPourLabNum;
	}

	public IdentRepStruct getUserDemandeExport() {
		return userDemandeExport;
	}
	public void setUserDemandeExport(IdentRepStruct user) {
		this.userDemandeExport = user;
	}

	 /**
     * Creates a cell and aligns it a certain way.
     *
     * @param wb     the workbook
     * @param row    the row to create the cell in
     * @param column the column number to create the cell in
     * @param halign the horizontal alignment for the cell.
     */
    private void createCell(HSSFWorkbook wb, HSSFRow row, int column, String ch,HSSFFont f)
    {
       // CreationHelper ch = wb.getCreationHelper();
        HSSFCell cell = row.createCell(column);
        cell.setCellValue(ch);
        //CellStyle cellStyle = wb.createCellStyle();
       // cellStyle.setAlignment(halign);
        _style.setVerticalAlignment((short) 8096);
        //cellStyle.setAlignment((short)1024);
        _style.setWrapText(true);
        //_style.setFillBackgroundColor(IndexedColors.LIGHT_CORNFLOWER_BLUE.getIndex());
        _style.setFont(f);
        _style.setFillBackgroundColor(IndexedColors.AQUA.getIndex());
        _style.setFillPattern((short)1024);
      
        // Orange "foreground", foreground being the fill foreground not the font color.
        
        _style.setFillForegroundColor(IndexedColors.ORANGE.getIndex());
      
        cell.setCellStyle(_style);
        //cellStyle=null;
    }
    
    private void createEnt(HSSFWorkbook wb, HSSFRow row, int column, String ch,org.apache.poi.ss.usermodel.Font f)
    {
       // CreationHelper ch = wb.getCreationHelper();
        HSSFCell cell = row.createCell(column);
        cell.setCellValue(ch);
        CellStyle cellStyle = wb.createCellStyle();
       // cellStyle.setAlignment(halign);
        cellStyle.setVerticalAlignment((short) 8096);
        //cellStyle.setAlignment((short)1024);
        cellStyle.setWrapText(true);
        //_style.setFillBackgroundColor(IndexedColors.LIGHT_CORNFLOWER_BLUE.getIndex());
        cellStyle.setFont(f);
       // cellStyle.setFillPattern((short)1024);
      
        // Orange "foreground", foreground being the fill foreground not the font color.
        
        //cellStyle.setFillForegroundColor(IndexedColors.ORANGE.getIndex());
      
        cell.setCellStyle(cellStyle);
        //cellStyle=null;
    }
}

