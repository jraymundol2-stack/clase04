/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package clase04examen.pkgfinal;

/**
 *
 * @author Eliezer
 */   //nombre
public class Cliente {
    //atributos
    private Integer codigo;
    private String nombre;
    private Integer edad;

    public Cliente(Integer codigo, String nombre, Integer edad) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.edad = edad;
    }

    

    /**
     * @return the codigo
     *///metodos
    public Integer getCodigo() {
        return codigo;
    }

    /**
     * @param codigo the codigo to set
     */
    public void setCodigo(Integer codigo) {
        this.codigo = codigo;
    }

    
    /**
     * @return the edad
     */
    public Integer getEdad() {
        return edad;
    }

    /**
     * @param edad the edad to set
     */
    public void setEdad(Integer edad) {
        this.edad = edad;
    }

    /**
     * @return the nombre
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * @param nombre the nombre to set
     */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    
    
}
