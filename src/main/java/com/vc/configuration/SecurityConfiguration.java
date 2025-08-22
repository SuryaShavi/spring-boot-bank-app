package com.vc.configuration;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;
@Configuration
@EnableWebSecurity
@EnableMethodSecurity
public class SecurityConfiguration {
    @Bean
    UserDetailsService userDetailsService() {
		
		UserDetails userDetailsone=User.withUsername("customer1")
				.password(passwordEncoder().encode("cust1")).roles("CUSTOMER")
				.build(); 
		UserDetails userdetailstwo=User.withUsername("customer2")
				.password(passwordEncoder().encode("cust2")).roles("CUSTOMER")
				.build();
		
		UserDetails admin =User.withUsername("admin")
				.password(passwordEncoder().encode("admin1")).roles("ADMIN")
				.build();
		
		return new InMemoryUserDetailsManager(userDetailsone,userdetailstwo,admin);
	}
	@Bean
	PasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder();
		
	}

    @Bean
    SecurityFilterChain securityFilterChain(HttpSecurity httpSecurity) throws Exception {
	httpSecurity.csrf(csrf->csrf.disable()).authorizeHttpRequests(request-> request.requestMatchers("/mybank/welcome").permitAll()
			.anyRequest().authenticated());
		httpSecurity.httpBasic(Customizer.withDefaults());
		httpSecurity.sessionManagement(session-> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS));
		
		return httpSecurity.build();
	}
	
}
