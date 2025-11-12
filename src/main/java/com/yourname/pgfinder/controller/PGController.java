package com.yourname.pgfinder.controller;

import com.yourname.pgfinder.model.PGListing;
import com.yourname.pgfinder.model.PGPhoto;
import com.yourname.pgfinder.service.PGService;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@Controller
@RequestMapping("/owner")
public class PGController {

    private final PGService pgService;

    public PGController(PGService pgService){
        this.pgService = pgService;
    }

    // Show form to create listing
    @GetMapping("/create")
    public String createForm(Model model) {
        model.addAttribute("pg", new PGListing());
        return "owner/create_listing";
    }

    // Handle form submit (multipart)
    @PostMapping(value = "/create", consumes = {"multipart/form-data"})
    public String createListing(@ModelAttribute PGListing pg,
                                @RequestParam("photos") MultipartFile[] photos,
                                HttpSession session,
                                Model model) {
        // You should set ownerId from session user
        Object u = session.getAttribute("USER_SESSION");
        if (u != null) {
            try {
                // Example if you have a User object stored in session:
                // User user = (User) u;
                // pg.setOwnerId(user.getUserId());
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        }

        pgService.createListing(pg, photos);
        model.addAttribute("msg", "Listing created successfully");
        return "redirect:/";
    }

    // PG detail page
    @GetMapping("/view/{pgId}")
    public String viewListing(@PathVariable Long pgId, Model model) {
        PGListing listing = pgService.getListingById(pgId).orElse(null); // ✅ use service method instead of repo
        if (listing == null) return "redirect:/";
        List<PGPhoto> photos = pgService.getPhotos(pgId);
        model.addAttribute("listing", listing);
        model.addAttribute("photos", photos);
        return "owner/view_listing";
    }
}
