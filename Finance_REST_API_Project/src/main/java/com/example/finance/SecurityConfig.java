package com.example.finance;
import java.time.Instant; import java.util.*; import javax.crypto.spec.SecretKeySpec;
import com.nimbusds.jose.jwk.source.ImmutableSecret;
import org.springframework.beans.factory.annotation.Value; import org.springframework.context.annotation.*; import org.springframework.security.config.annotation.web.builders.HttpSecurity; import org.springframework.security.config.http.SessionCreationPolicy; import org.springframework.security.core.userdetails.*; import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder; import org.springframework.security.oauth2.jwt.*; import org.springframework.security.oauth2.jose.jws.MacAlgorithm; import org.springframework.security.web.SecurityFilterChain;
@Configuration public class SecurityConfig {
@Bean SecretKeySpec key(@Value("${JWT_SECRET}") String s){if(s.length()<32)throw new IllegalArgumentException("JWT_SECRET must have 32+ characters");return new SecretKeySpec(s.getBytes(java.nio.charset.StandardCharsets.UTF_8),"HmacSHA256");}
@Bean JwtDecoder decoder(SecretKeySpec k){return NimbusJwtDecoder.withSecretKey(k).macAlgorithm(MacAlgorithm.HS256).build();}
@Bean JwtEncoder encoder(SecretKeySpec k){return new NimbusJwtEncoder(new ImmutableSecret<>(k));}
@Bean BCryptPasswordEncoder passwords(){return new BCryptPasswordEncoder();}
@Bean UserDetailsService users(BCryptPasswordEncoder b,@Value("${ADMIN_PASSWORD}") String a,@Value("${STAFF_PASSWORD}") String s,@Value("${USER_PASSWORD}") String u){return new InMemoryUserDetailsManager(User.withUsername("admin").password(b.encode(a)).roles("ADMIN").build(),User.withUsername("staff").password(b.encode(s)).roles("STAFF").build(),User.withUsername("user").password(b.encode(u)).roles("USER").build());}
@Bean SecurityFilterChain chain(HttpSecurity h)throws Exception{return h.csrf(c->c.disable()).sessionManagement(s->s.sessionCreationPolicy(SessionCreationPolicy.STATELESS)).authorizeHttpRequests(a->a.requestMatchers("/auth/login","/v3/api-docs/**","/swagger-ui/**","/swagger-ui.html").permitAll().anyRequest().authenticated()).oauth2ResourceServer(o->o.jwt(j->{})).build();}
}