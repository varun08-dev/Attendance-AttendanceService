http://localhost:8082/swagger-ui/index.html

api docs








#agar Swagger pe Test krna h to.. JwtAuthFilter me ye wala code
#dalo... qki Swagger **Cookie** nhi **Bearer** generate krta h


`
@Override
protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {

        String authHeader = request.getHeader("Authorization");

        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            filterChain.doFilter(request, response);
            return;
        }

        String token = authHeader.substring(7);

        String email = jwtService.getSubject(token);

        String role = jwtService
                .extractPayload(token)
                .get("role", String.class);

        List<SimpleGrantedAuthority> authorities =
                List.of(
                        new SimpleGrantedAuthority("ROLE_" + role)
                );

        UsernamePasswordAuthenticationToken authentication =
                new UsernamePasswordAuthenticationToken(
                        email,
                        null,
                        authorities
                );

        authentication.setDetails(
                new WebAuthenticationDetailsSource()
                        .buildDetails(request)
        );

        SecurityContextHolder.getContext()
                .setAuthentication(authentication);

        filterChain.doFilter(request, response);
    }
`

#### Aur SpringSecuity me request matcher me saare endpoint allow kr do
_`"/attendance/**",
"/recognition/**",
"/students/**",`_

_`"/v3/api-docs/**",
"/swagger-ui/**",
"/swagger-ui.html"`_

from all services