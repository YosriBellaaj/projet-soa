package com.findly.rest;

import com.findly.config.Jpa;
import com.findly.exception.ApiException;
import com.findly.model.Role;
import com.findly.model.User;
import jakarta.persistence.EntityManager;
import jakarta.persistence.NoResultException;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.mindrot.jbcrypt.BCrypt;

import java.util.Map;

/** Registration and login endpoint. Password hashes never leave this service. */
@Path("auth")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class AuthResource {
    @POST @Path("register")
    public Response register(Credentials input) {
        if (input == null || blank(input.fullName) || blank(input.email) || input.password == null || input.password.length() < 8) {
            throw new ApiException(400, "Name, email and a password of at least 8 characters are required");
        }
        EntityManager em = Jpa.em();
        em.getTransaction().begin();
        try {
            Long count = em.createQuery("select count(u) from User u where lower(u.email)=lower(:email)", Long.class)
                    .setParameter("email", input.email.trim()).getSingleResult();
            if (count > 0) throw new ApiException(409, "An account already exists for that email");
            User user = new User();
            user.fullName = input.fullName.trim(); user.email = input.email.trim();
            user.passwordHash = BCrypt.hashpw(input.password, BCrypt.gensalt()); user.role = Role.USER;
            em.persist(user); em.getTransaction().commit();
            return Response.status(Response.Status.CREATED).entity(View.of(user)).build();
        } finally { if (em.getTransaction().isActive()) em.getTransaction().rollback(); em.close(); }
    }

    @POST @Path("login")
    public View login(Credentials input) {
        if (input == null || blank(input.email) || blank(input.password)) throw new ApiException(400, "Email and password are required");
        EntityManager em = Jpa.em();
        try {
            User user = em.createQuery("select u from User u where lower(u.email)=lower(:email)", User.class)
                    .setParameter("email", input.email.trim()).getSingleResult();
            if (!BCrypt.checkpw(input.password, user.passwordHash)) throw new ApiException(401, "Incorrect email or password");
            return View.of(user);
        } catch (NoResultException e) { throw new ApiException(401, "Incorrect email or password"); }
        finally { em.close(); }
    }
    private boolean blank(String value) { return value == null || value.isBlank(); }
    public static class Credentials { public String fullName; public String email; public String password; }
    public record View(Long id, String fullName, String email, Role role) { static View of(User u) { return new View(u.id,u.fullName,u.email,u.role); } }
}
