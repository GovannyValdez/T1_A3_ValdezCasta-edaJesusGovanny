/*
 *
 * Operaciones sobre cadena especial
 * 
 * 0) Crear cadena desde cero
 * 1) Mostrar cadena a la inversa (por letras)
 * 2) Mostrar cadena a la inversa (por palabras)
 * 3) Agregar elementos al inicio
 * 4) Agregar elementos al final 
 * 5) Agregar elementos en posicion especifica
 * 6) Eliminar elemento al inicio 
 * 7) Eliminar elemento al final
 * 8) Mostrar cadena en formato Camel Case especial
 * 9) Mostrar la primer letra de cada palabra en mayúscula
 * 10) FUNCIONALIDAD ESPECIAL: Agregar letras a los números de control
 */

import java.util.Scanner;

class CadenaEspecial {
    
    private String cadena;
    
    
    public CadenaEspecial(String cadena) {
        this.setCadena(cadena);
    }

    public String getCadena() {
        return cadena;
    }

    public void setCadena(String cadena) {
        this.cadena = cadena;
    }
    
    public String mostrarCadena() {
        return cadena;
    }
    
    
    
    public String MostrarCadenaInvertida(String cadena) {
       
    	String invertida = "";
        for (int i = 0; i < cadena.length(); i++) {
            invertida = cadena.charAt(i) + invertida;
        }
        return invertida;
    }
    
    public String MostrarCadenaPalabras(String texto) {
        
    	
    	String[] palabras = texto.split(" "); 
        String resultado = "";
        for (int i = palabras.length - 1; i >= 0; i--) {
            resultado += palabras[i] + " ";
        }
        
        return resultado.trim();
    }
    
    public String agregarElementoInicio(String datoAgregado) {
       
    	cadena = datoAgregado + cadena;
        return cadena;
    }
    
    public String AgregarElementoFinal(String datoAgregado) {
        
    	cadena = cadena + datoAgregado;
        return cadena;
    }
    
    public String AgregarElementosPosEs(int posicion, String datoAgregado) {
        
    	if (posicion >= 0 && posicion <= cadena.length()) {
            
    		String cadenaNueva = "";
            
    		for (int i = 0; i < posicion; i++) {
                
    			cadenaNueva += cadena.charAt(i);
            }
           
    		cadenaNueva += datoAgregado;
            for (int i = posicion; i < cadena.length(); i++) {
              
            	cadenaNueva += cadena.charAt(i);
            }
            
            cadena = cadenaNueva;
            
            return cadena;
        } else {
            
        	System.out.println("Posicion erronea");
            return cadena;
        }
    }
    
    public String EliminarInicio() {
        
    	if (cadena.length() > 0) {
            cadena = cadena.substring(1);
        }
        
    	return cadena;
    }
    
    public String EliminarFinal() {
        
    	if (cadena.length() > 0) {
            
    		cadena = cadena.substring(0, cadena.length() - 1);
        }
        
    	return cadena;
    }
    
    public String CamelCaseEspecial() {
        
    	String resultado = "";
        boolean mayus = true;
       
        
        for (int i = 0; i < cadena.length(); i++) {
            
        	char c = cadena.charAt(i);
            
        	if (c != ' ') {
                if (mayus) {
                    resultado += Character.toUpperCase(c);
                } else {
                    resultado += Character.toLowerCase(c);
                }
                mayus = !mayus;
            } else {
                resultado += " ";
            }
        }
        
        return resultado;
    }
    
    public String PrimeraLetraMayuscula() {
        
    	String[] palabras = cadena.split(" ");
        String resultado = "";
        
        for (int i = 0; i < palabras.length; i++) {
            
        	if (palabras[i].length() > 0) {
                
            	String primera = palabras[i].substring(0, 1).toUpperCase();
                String resto = "";
                
                if (palabras[i].length() > 1) {
                    resto = palabras[i].substring(1).toLowerCase();
                }
                
                resultado += primera + resto + " ";
            }
        }
        
        return resultado.trim();
    }
    
    public String AgregarLetrasNumerosControl() {
        
    	String resultado = "";
        
    	for (int i = 0; i < cadena.length(); i++) {
            
    		char c = cadena.charAt(i);
            
    		if (c >= '0' && c <= '9') {
                resultado += c + "X";
            } else {
                resultado += c;
            }
        }
       
    	return resultado;
    }
}

public class PruebaCadenaEspecial {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        String cad = "cadenita de prueba 1234";
        CadenaEspecial cd = new CadenaEspecial(cad);

        int opcion = 0;

        while (opcion != 11) {
        	
            System.out.println("\n===== MENU DE OPCIONES =====");
            System.out.println("0) Crear cadena desde cero");
            System.out.println("1) Mostrar cadena a la inversa (por letras)");
            System.out.println("2) Mostrar cadena a la inversa (por palabras)");
            System.out.println("3) Agregar elementos al inicio");
            System.out.println("4) Agregar elementos al final");
            System.out.println("5) Agregar elementos en posicion especifica");
            System.out.println("6) Eliminar elemento al inicio");
            System.out.println("7) Eliminar elemento al final");
            System.out.println("8) Mostrar cadena en formato Camel Case especial");
            System.out.println("9) Mostrar primer letra de cada palabra en mayuscula");
            System.out.println("10) Agregar letras a los numeros de control");
            System.out.println("11) SALIR");
            System.out.print("Selecciona una opcion: ");
            
            opcion = scanner.nextInt();
            scanner.nextLine();

            switch (opcion) {
            
                case 0:
                    System.out.print("Nueva cadena: ");
                    String nueva = scanner.nextLine();
                    cd.setCadena(nueva);
                    System.out.println("Cadena actual: " + cd.mostrarCadena());
                    break;
                case 1:
                    System.out.println("Invertida por letras: " + cd.MostrarCadenaInvertida(cd.getCadena()));
                    break;
                case 2:
                    System.out.println("Invertida por palabras: " + cd.MostrarCadenaPalabras(cd.getCadena()));
                    break;
                case 3:
                    System.out.print("Elemento a agregar al inicio: ");
                    String ini = scanner.nextLine();
                    cd.agregarElementoInicio(ini);
                    System.out.println("Resultado: " + cd.mostrarCadena());
                    break;
                case 4:
                    System.out.print("Elemento a agregar al final: ");
                    String fin = scanner.nextLine();
                    cd.AgregarElementoFinal(fin);
                    System.out.println("Resultado: " + cd.mostrarCadena());
                    break;
                case 5:
                    System.out.print("Posicion: ");
                    int pos = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("Elemento a agregar: ");
                    String medio = scanner.nextLine();
                    cd.AgregarElementosPosEs(pos, medio);
                    System.out.println("Resultado: " + cd.mostrarCadena());
                    break;
                case 6:
                    cd.EliminarInicio();
                    System.out.println("Resultado: " + cd.mostrarCadena());
                    break;
                case 7:
                    cd.EliminarFinal();
                    System.out.println("Resultado: " + cd.mostrarCadena());
                    break;
                case 8:
                    System.out.println("Camel Case especial: " + cd.CamelCaseEspecial());
                    break;
                case 9:
                    System.out.println("Primera letra mayuscula: " + cd.PrimeraLetraMayuscula());
                    break;
                case 10:
                    System.out.println("Numeros de control con letras: " + cd.AgregarLetrasNumerosControl());
                    break;
                case 11:
                    System.out.println("Saliendo del programa");
                    break;
                default:
                    System.out.println("Opcion no valida.");
            }
        }
        
       
    }
}
