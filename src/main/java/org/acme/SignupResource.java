package org.acme;

import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("/signup")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class SignupResource {

    public static class SignupRequest {
        public String username;
        public String email;
        public String password;
    }

    @POST
    public Response signup(SignupRequest request) {
        return Response.ok("{\"message\":\"Signup successful for " + request.username + "\"}")
                .build();
    }
}
