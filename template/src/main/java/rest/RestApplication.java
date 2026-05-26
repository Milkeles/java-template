package rest;

import jakarta.ws.rs.ApplicationPath;
import jakarta.ws.rs.core.Application;

// Turns on JAX-RS and roots every endpoint under /api
// Full path example: http://localhost:8080/cw_p2/api/products
@ApplicationPath("/api")
public class RestApplication extends Application {
}