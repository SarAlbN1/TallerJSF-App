package com.saralbn.tallerjsf;

import jakarta.enterprise.context.SessionScoped;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.inject.Named;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

@Named("carritoBean")
@SessionScoped
public class CarritoBean implements Serializable {
    private static final long serialVersionUID = 1L;

    public static class Item implements Serializable {
        private static final long serialVersionUID = 1L;
        private String id;
        private String nombre;
        public Item() {}
        public Item(String id, String nombre) { this.id = id; this.nombre = nombre; }
        public String getId() { return id; }
        public void setId(String id) { this.id = id; }
        public String getNombre() { return nombre; }
        public void setNombre(String nombre) { this.nombre = nombre; }
    }

    // Campos para "Añadir"
    private String id;
    private String nombre;

    // Estado del carrito
    private final List<Item> items = new ArrayList<>();

    // Acciones de dominio
    public String add() {
        if (id != null && !id.isBlank() && nombre != null && !nombre.isBlank()) {
            items.add(new Item(id.trim(), nombre.trim()));
            id = "";
            nombre = "";
            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_INFO, "Producto agregado", "Se añadió al carrito."));
        } else {
            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_WARN, "Datos incompletos", "Id y Nombre son obligatorios."));
        }
        // volver a Home redirigiendo para evitar reenvío
        return "home?faces-redirect=true";
    }

    public String pay() {
        FacesContext.getCurrentInstance().addMessage(null,
                new FacesMessage(FacesMessage.SEVERITY_INFO, "Pago", "La opción estará disponible pronto."));
        // volver a Home
        return "home?faces-redirect=true";
    }

    // Navegación
    public String goHome() { return "home?faces-redirect=true"; }
    public String goAdd()  { return "add?faces-redirect=true"; }
    public String goCart() { return "cart?faces-redirect=true"; }

    // Getters/Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public List<Item> getItems() { return items; }
}
