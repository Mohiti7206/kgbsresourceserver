package com.example.admin;

import com.ids.kgbs_commons.entities.User;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;


//http://localhost:9006/home
@RestController
public class HomeController {

    @PreAuthorize("hasRole('role_admin')")
    @GetMapping("/admin")
    public String adminOnly() {
        System.out.println("Accessible by Admin only");
        User u = new User();
        return "Accessible by Admin only!";
    }

//                 claims.claim("role", "role_admin");


    @PreAuthorize("hasRole('role_user')")
    @GetMapping("/user")
    public String userOnly() {
        System.out.println("Accessible by User only");
        return "Accessible by User only!";
    }
//                 claims.claim("role", "role_user");

    @PreAuthorize("hasAuthority('PERM_VIEWONLY')")
    @GetMapping("/viewMethod")
    public String viewMethod() {

        System.out.println("Accessible by User only");
        return "Accessible by PERM_VIEWONLY permissiion  only!";
    }
//            claims.claim("permissions", "VIEWONLY");


    @CrossOrigin
    @PreAuthorize("hasAuthority('PERM_POSTONLY')")
    @GetMapping("/postMethod")
    public String postMethod() {

        System.out.println("Accessible by Admin only 2");
        return "Accessible by PERM_VIEWONLY permissiion  & PERM_POSTONLY only!";
    }
//                 claims.claim("role", "POSTONLY");



    @PreAuthorize("hasAuthority('PERM_POSTONLY') or hasAuthority('PERM_VIEWONLY')")
    @GetMapping("/bothEndpoint")
    public String accessAllowed() {
        return "Allowed if POSTONLY or VIEWONLY permission present";
    }
//                claims.claim("permissions", "POSTONLY"); or  claims.claim("permissions", " claims.claim("permissions", "POSTONLY");"); or //                claims.claim("permissions", Arrays.asList("POSTONLY", "VIEWONLY"));



    @PreAuthorize("hasAuthority('PERM_POSTONLY') and hasAuthority('PERM_VIEWONLY')")
    @GetMapping("/bothEndpoint2")
    public String accessAllowed1() {
        return "Allowed if POSTONLY AND VIEWONLY permission present";
    }
//                claims.claim("permissions", Arrays.asList("POSTONLY", "VIEWONLY"));



    @PreAuthorize("(hasRole('role_user') and hasAuthority('PERM_POSTONLY') )")
    @GetMapping("/complexMethod")
    public String complexMethod() {
        return "Allowed if role_user AND PERM_POSTONLY permission present";
    }
//                    claims.claim("role", "role_user");
//                    claims.claim("permissions", "POSTONLY");


}






















