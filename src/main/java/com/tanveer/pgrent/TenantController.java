package com.tanveer.pgrent;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;


@Controller
@RequestMapping("/tenants")
public class TenantController {
    private final TenantRepository repo;
    public TenantController(TenantRepository repo){
        this.repo = repo;
    }

    @GetMapping
    public String list(Model model){
        model.addAttribute("tenants",repo.findAll());
        return "tenants";
    }

    @PostMapping
    public String add(Tenant tenant){
        repo.save(tenant);
        return "redirect:/tenants";
    }
    @PostMapping("/{id}/paid")
    public String markPaid(@PathVariable Long id){
        Tenant tenant = repo.findById(id).orElseThrow();
        tenant.setMonthsPaid(tenant.getMonthsPaid()+1);
        repo.save(tenant);
        return "redirect:/tenants";
    }
    @PostMapping("/{id}/undo")
    public String undo(@PathVariable Long id){
        Tenant tenant = repo.findById(id).orElseThrow();
        if(tenant.getMonthsPaid()>0) {
            tenant.setMonthsPaid(tenant.getMonthsPaid() - 1);
            repo.save(tenant);
        }
        return "redirect:/tenants";
    }
    @GetMapping("/{id}/remind")
    public String remind(@PathVariable Long id){
        Tenant tenant = repo.findById(id).orElseThrow();
        String message = "Hi "+tenant.getName() + ", your rent of Rs:"+tenant.getMonthlyRent()+
                " for room "+tenant.getRoomNumber() + " is due on "+ tenant.getNextDue()+
                ". Please Pay and Send the screenshot. Thank You.";
        return "redirect:https://wa.me/91"+tenant.getPhone()+"?text="+URLEncoder.encode(message, StandardCharsets.UTF_8);

    }
    @PostMapping("/{id}/notice")
    public String notice(@PathVariable Long id, @RequestParam(required = false)
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)LocalDate leavingDate){
        Tenant tenant = repo.findById(id).orElseThrow();
        tenant.setLeavingDate(leavingDate);
        repo.save(tenant);
        return "redirect:/tenants";

    }

}
