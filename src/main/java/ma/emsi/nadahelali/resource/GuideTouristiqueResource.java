package ma.emsi.nadahelali.resource;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;

@Path("/guide")
public class GuideTouristiqueResource {

    /**
     * Retourne les informations touristiques sur une ville ou un pays.
     *
     * @param lieu nom de la ville ou du pays
     * @return tableau contenant le nom du lieu
     */
    @GET
    @Path("lieu/{ville_ou_pays}")
    @Produces("application/json")
    public String[] endroitsDeVisite(
            @PathParam("ville_ou_pays") String lieu) {
        return new String[]{lieu};
    }
}