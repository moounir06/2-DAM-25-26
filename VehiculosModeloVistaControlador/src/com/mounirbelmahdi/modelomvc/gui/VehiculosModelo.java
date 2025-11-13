package com.mounirbelmahdi.modelomvc.gui;

import com.mounirbelmahdi.modelomvc.base.Coche;
import com.mounirbelmahdi.modelomvc.base.Moto;
import com.mounirbelmahdi.modelomvc.base.Vehiculo;
import org.w3c.dom.*;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.transform.Result;
import javax.xml.transform.Source;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import java.io.File;
import java.time.LocalDate;
import java.util.ArrayList;

public class VehiculosModelo {
    private ArrayList<Vehiculo> listaVehiculos;

    public VehiculosModelo(){
        listaVehiculos=new ArrayList<Vehiculo>();
    }

    public ArrayList<Vehiculo> obtenerVehiculos(){
        return listaVehiculos;
    }

    public void altaCoche(String matricula, String marca, String modelo, LocalDate fechaMatriculacion, int numPlazas){
        Coche cocheNuevo = new Coche(matricula, marca, modelo, fechaMatriculacion, numPlazas);
        listaVehiculos.add(cocheNuevo);
    }

    public void altaMoto(String matricula, String marca, String modelo, LocalDate fechaMatriculacion, double kms){
        Moto motoNueva = new Moto (matricula, marca, modelo, fechaMatriculacion, kms);
        listaVehiculos.add(motoNueva);
    }

    public boolean existeMatricula(String matricula){
        for (Vehiculo unVehiculo : listaVehiculos) {
            if (unVehiculo.getMaatricula().equals(matricula)) {
                return true;
            }
        }
        return false;
    }

    public void exportarXML(File fichero) throws ParserConfigurationException {
        DocumentBuilderFactory factory=DocumentBuilderFactory.newInstance();
        DocumentBuilder builder=factory.newDocumentBuilder();
        DOMImplementation dom= builder.getDOMImplementation();
        Document documento=dom.createDocument(null,"xml", null);

        //Añado el nodo raiz(La etiqueta que contiene las demas)
        Element raiz = documento.createElement("Vehiculos");
        documento.getDocumentElement().appendChild(raiz);

        Element nodoVehiculo=null;
        Element nodoDatos=null;
        Element texto=null;

        for (Vehiculo unVehiculo:listaVehiculos) {
            if(unVehiculo instanceof Coche){
                nodoVehiculo=documento.createElement("Coche");
            }
            else {
                nodoVehiculo=documento.createElement("Moto");
            }
            raiz.appendChild(nodoVehiculo);

            //Dentro del vehiculo que corresponda añado etiquetas (matricula, marca, modelo, fechaMatriculacion)
            nodoDatos=documento.createElement("matricula");
            nodoVehiculo.appendChild(nodoDatos);

            texto=documento.createElement(unVehiculo.getMaatricula());
            nodoVehiculo.appendChild(texto);

            nodoDatos=documento.createElement("marca");
            nodoVehiculo.appendChild(nodoDatos);

            texto=documento.createElement(unVehiculo.getMarca());
            nodoVehiculo.appendChild(texto);

            nodoDatos=documento.createElement("modelo");
            nodoVehiculo.appendChild(nodoDatos);

            texto=documento.createElement(unVehiculo.getModelo());
            nodoVehiculo.appendChild(texto);

            nodoDatos=documento.createElement("fecha-matriculacion");
            nodoVehiculo.appendChild(nodoDatos);

            texto= (Element) documento.createTextNode(unVehiculo.getFechaMatriculacion().toString());
            nodoVehiculo.appendChild(texto);

            if (unVehiculo instanceof Coche){
                nodoDatos=documento.createElement("numero-plazas");
                nodoVehiculo.appendChild(nodoDatos);

                texto=documento.createElement(String.valueOf((((Coche) unVehiculo).getNumPlazas())));
                nodoVehiculo.appendChild(texto);
            }

            else{
                nodoDatos=documento.createElement("kms");
                nodoVehiculo.appendChild(nodoDatos);

                texto=documento.createElement(String.valueOf((((Moto) unVehiculo).getKms())));
                nodoVehiculo.appendChild(texto);
            }

            //Guardo datos en el fichero
            Source source = new DOMSource(documento);
            Result resultado = new StreamResult(fichero);





        }

    }

    public void importarXML() throws ParserConfigurationException {
        listaVehiculos=new ArrayList<Vehiculo>();
        Coche nuevoCoche=null;
        Moto nuevaMoto=null;

        DocumentBuilderFactory factory=DocumentBuilderFactory.newInstance();
        DocumentBuilder builder=factory.newDocumentBuilder();
        DOMImplementation dom= builder.getDOMImplementation();
        Document documento=dom.createDocument(null,"xml", null);

        NodeList listaElementos = documento.getElementsByTagName("*");

        for (int i=0 ;i < listaElementos.getLength() ;i++){
            Element nodoVehiculo = (Element) listaElementos.item(i);

            if(nodoVehiculo.getTagName().equals("Coche")){
                nuevoCoche=new Coche();
                nuevoCoche.setMaatricula(nodoVehiculo.getChildNodes().item(0).getTextContent());
                nuevoCoche.setMarca(nodoVehiculo.getChildNodes().item(0).getTextContent());
                nuevoCoche.setModelo(nodoVehiculo.getChildNodes().item(0).getTextContent());
                nuevoCoche.setFechaMatriculacion(LocalDate.parse(nodoVehiculo.getChildNodes().item(0).getTextContent()));
                nuevoCoche.setNumPlazas(Integer.parseInt(nodoVehiculo.getChildNodes().item(0).getTextContent()));

            }
            else{
                nuevaMoto=new Moto();
                nuevaMoto.setMaatricula(nodoVehiculo.getChildNodes().item(0).getTextContent());
                nuevaMoto.setMarca(nodoVehiculo.getChildNodes().item(0).getTextContent());
                nuevaMoto.setModelo(nodoVehiculo.getChildNodes().item(0).getTextContent());
                nuevaMoto.setFechaMatriculacion(LocalDate.parse(nodoVehiculo.getChildNodes().item(0).getTextContent()));
                nuevaMoto.setKms(Double.parseDouble(nodoVehiculo.getChildNodes().item(4).getTextContent()));
                listaVehiculos.add(nuevaMoto);
            }
        }
    }
}
