package ro.project.practica.config;

import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.stereotype.Service;
import ro.project.practica.service.impl.UserDetailsServiceImpl;

@Service
public class CustomAuthenticationProvider extends DaoAuthenticationProvider {
    public CustomAuthenticationProvider(final CustomPasswordEncoder passwordEncoder,
                                        final UserDetailsServiceImpl userService) {
        setPasswordEncoder(passwordEncoder);
        setUserDetailsService(userService);
    }

    @Override
    public Authentication authenticate(Authentication auth) throws AuthenticationException {
        try {
            Authentication result = super.authenticate(auth);
            return new UsernamePasswordAuthenticationToken(result.getPrincipal(), result.getCredentials(),
                    result.getAuthorities());
        } catch (AuthenticationException exc) {
            logger.error(exc.getMessage(), exc);
            throw new BadCredentialsException("Error authenticating the user: " + exc.getMessage());
        }
    }

    @Override
    public boolean supports(Class<?> authentication) {
        return authentication.equals(UsernamePasswordAuthenticationToken.class);
    }
}
