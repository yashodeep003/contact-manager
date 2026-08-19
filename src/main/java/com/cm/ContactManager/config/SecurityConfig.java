package com.cm.ContactManager.config;



import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

import com.cm.ContactManager.servicesImpl.SecurityCustomUserDetailService;

@Configuration
public class SecurityConfig {

    @Autowired
    private SecurityCustomUserDetailService userDetailService;    
    
    @Autowired
    private OAuthAuthenicationSuccessHandler handler;
    
    
    //Congiguration of Authentication provider spring security
    @Bean
    public DaoAuthenticationProvider authenticationProvider() {
        
        DaoAuthenticationProvider daoAuthenticationProvider = new DaoAuthenticationProvider();
        //daoAuthenticationProvider.setUserDetailsPasswordService(userDetailService);
        daoAuthenticationProvider.setUserDetailsService(userDetailService);   
        daoAuthenticationProvider.setPasswordEncoder(passwordEncoder());

        return daoAuthenticationProvider;
    }
    
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity httpSecurity) throws Exception
    {    
    	
    	//url configure -  konse public konse protected
    	httpSecurity.authorizeHttpRequests(authorize->{
    		//authorize.requestMatchers("/home").permitAll();
    		authorize.requestMatchers("/user/**").authenticated();
    		authorize.anyRequest().permitAll();
    		
    	});
    	
    	
    	//form default login
    	httpSecurity.formLogin(formLogin->{
    		
    		formLogin.loginPage("/signin");  // or signin
    		
    		formLogin.loginProcessingUrl("/authenticate");
    		
    		formLogin.successForwardUrl("/user/profile");
    		
    		formLogin.failureForwardUrl("/signinerror");
    		
    		formLogin.usernameParameter("email");
    		
    		formLogin.passwordParameter("password");
    		
    		
    		
//    		formLogin.failureHandler(new AuthenticationFailureHandler() {
//				
//				@Override
//				public void onAuthenticationFailure(HttpServletRequest request, HttpServletResponse response,
//						AuthenticationException exception) throws IOException, ServletException {
//					// TODO Auto-generated method stub
//					
//				}
//			});
//    		
//    		
//    		formLogin.successHandler(new AuthenticationSuccessHandler() {
//				
//				@Override
//				public void onAuthenticationSuccess(HttpServletRequest request, HttpServletResponse response,
//						Authentication authentication) throws IOException, ServletException {
//					// TODO Auto-generated method stub
//					
//				}
//			});
//    		
    	});
    
    	
    	httpSecurity.csrf(AbstractHttpConfigurer::disable);
    	httpSecurity.logout(logoutForm->{
    		
    		
    		logoutForm.logoutUrl("/do-logout");
    		logoutForm.logoutSuccessUrl("/signin?logout=true");
    		
    	});  	
    	
    	
    	//OAuth Config
    	httpSecurity.oauth2Login(oauth->{
    		
    		oauth.loginPage("/login");
    		oauth.successHandler(handler);
    	});
    	
    	
    	
    	
    	
    	return httpSecurity.build();
    }

    
    
    
    
    
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}


