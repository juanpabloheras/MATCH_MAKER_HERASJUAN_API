/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/WebServices/GenericResource.java to edit this template
 */
package api;

import daos.IPerfilesDAO;
import daos.PerfilesDAO;
import dominio.Perfil;
import dtos.ProfileDTO;
import implementaciones.PerfilesBO;
import interfaces.IPerfilesBO;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.UriInfo;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.Path;
import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Inject;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.QueryParam;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * REST Web Service
 *
 * @author juanpheras
 */
@Path("perfiles")
@RequestScoped
public class PerfilesResource {

    @Context
    private UriInfo context;

    private final IPerfilesBO perfilesBO = new PerfilesBO();

    /**
     * Creates a new instance of PerfilesResource
     */
    public PerfilesResource() {
    }

    /**
     * Retrieves representation of an instance of api.PerfilesResource
     *
     * @param genero
     * @param pais
     * @param edad
     * @return an instance of dtos.ProfileDTO
     */
    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response getJson(
            @QueryParam("genero") String genero,
            @QueryParam("pais") String pais,
            @QueryParam("edad") Integer edad
    ) {
        
        //return new ProfileDTO("hola", "s", "dd");
        try {
            if (edad == null) {
                edad = 0;
            }

            List<ProfileDTO> encontrados = perfilesBO.obtenerPerfilesPorCriterio(genero, pais, edad);

            if (encontrados.isEmpty()) {
                return Response.status(Response.Status.NOT_FOUND)
                        .entity("No hay perfiles que cumplan los criterios")
                        .build();
            }

            ProfileDTO seleccionado
                    = encontrados.size() > 1
                    ? encontrados.get(new Random().nextInt(encontrados.size()))
                    : encontrados.get(0);

            return Response.ok(seleccionado).build();

        } catch (Exception ex) {
            ex.printStackTrace(); // 🔥 para ver el error real
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity("Error procesando la solicitud: " + ex.getMessage())
                    .build();
        }
    }

    /**
     * PUT method for updating or creating an instance of PerfilesResource
     *
     * @param content representation for the resource
     */
    @PUT
    @Consumes(MediaType.APPLICATION_JSON)
    public void putJson(ProfileDTO content) {
    }

    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public ProfileDTO crearPerfil(ProfileDTO dto) {
        // Aquí iría la lógica para guardar en base de datos
        // Por ahora solo lo regresamos para probar
        return dto;
    }

}
