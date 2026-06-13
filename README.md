# Convert Spring MVC (Blocking) to Spring WebFlux (Reactive)
The code below is a Spring MVC REST controller for managing orders. It uses a blocking JPA repository and RestTemplate to call an external payment service.

Task: Rewrite this to use Spring WebFlux. Use Mono/Flux return types, a reactive repository (R2DBC), and WebClient instead of RestTemplate. Preserve the same business logic and error handling.
