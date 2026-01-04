package com.codegym.controller;

import com.codegym.model.Song;
import com.codegym.service.SongService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/song")
public class SongController {

    @Autowired
    private SongService songService;

    @GetMapping("")
    public String home() {
        return "redirect:/song/list";
    }

    @GetMapping("/list")
    public String list(Model model) {
        model.addAttribute("songs", songService.findAll());
        return "song/list";
    }

    @GetMapping("/create")
    public String showCreate(Model model) {
        model.addAttribute("song", new Song());
        return "song/create";
    }

    @PostMapping("/create")
    public String create(@Valid @ModelAttribute("song") Song song,
                         BindingResult bindingResult,
                         Model model) {
        if (bindingResult.hasErrors()) {
            return "song/create";
        }
        songService.save(song);
        return "redirect:/song/list";
    }

    @GetMapping("/edit/{id}")
    public String showEdit(@PathVariable("id") int id, Model model) {
        Song song = songService.findById(id);
        if (song == null) {
            return "redirect:/song/list";
        }
        model.addAttribute("song", song);
        model.addAttribute("id", id);
        return "song/edit";
    }

    @PostMapping("/update/{id}")
    public String update(@PathVariable("id") int id,
                         @Valid @ModelAttribute("song") Song song,
                         BindingResult bindingResult,
                         Model model) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("id", id);
            return "song/edit";
        }
        songService.update(id, song);
        return "redirect:/song/list";
    }

    @GetMapping("/view/{id}")
    public String view(@PathVariable("id") int id, Model model) {
        Song song = songService.findById(id);
        if (song == null) {
            return "redirect:/song/list";
        }
        model.addAttribute("song", song);
        return "song/view";
    }
}
