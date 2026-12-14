package com.pepe.recursos;

import com.pepe.Models.Celular;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.net.URI;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Path("/api/v1/celulares")
public class CelularesResource {
    List<Celular> listaCelulares = new ArrayList<>();
    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response listarCelulares(){
        return Response.ok(listaCelulares).build();
    }
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response agregarCelular(Celular celular){
        listaCelulares.add(celular);
        return Response.created(URI.create("/api/v1/celulares/"+celular.getId())).build();
    }
    
    @PUT
    @Path("/{id}")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response modificarCelular(@PathParam("id") int id, Celular celularModificado) {
        celularModificado.setId(id);
        listaCelulares = listaCelulares.stream().map(cel -> {
            if (cel.getId() == id) {
                return celularModificado;
            }else{
                return cel;
            }
        }).collect(Collectors.toList());
        return Response.ok(listaCelulares).build();
    }
    @DELETE
    @Path("/{id}")
    @Produces(MediaType.APPLICATION_JSON)
    public Response eliminarCelular(@PathParam("id") int id){
        listaCelulares.removeIf(cel -> cel.getId() == id);
        return Response.ok(listaCelulares).build();
    }
}
