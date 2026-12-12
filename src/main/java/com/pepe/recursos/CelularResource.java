package com.pepe.recursos;

import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.net.URI;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Path("/api/v1/celular")
public class CelularResource {

    List<String> listaCelulares = new ArrayList<>();
    @GET
    @Produces(MediaType.TEXT_PLAIN)
    public Response listarCelulares(){
        return Response.ok(listaCelulares).build();
    }
    @POST
    @Consumes(MediaType.TEXT_PLAIN)
    public Response agregarCelular(String celular){
        listaCelulares.add(celular);
        return Response.created(URI.create("/api/v1/celular/etc")).build();
    }
    @PUT
    @Path("/{celular}")
    @Consumes(MediaType.TEXT_PLAIN)
    @Produces(MediaType.TEXT_PLAIN)
    public Response modificarCelular(@PathParam("celular") String actual, @QueryParam("nuevoCelular") String nuevoCelular){
        listaCelulares = listaCelulares.stream().map(cel ->{
            if(cel.equals(actual)){
                return nuevoCelular;
            }else{
                return cel;
            }
        }).collect(Collectors.toList());
        return Response.ok(listaCelulares).build();
    }
    @DELETE
    @Path("/{celular}")
    @Produces(MediaType.TEXT_PLAIN)
    public Response eliminarCelular(@PathParam("celular") String celular){
        if(listaCelulares.remove(celular)){
            return Response.ok(listaCelulares).build();
        }else{
            return Response.status(Response.Status.NOT_FOUND).build();
        }
    }
}
