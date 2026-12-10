package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.example.demo.model.TomaPautada;
import com.example.demo.model.TomaPautadaService;

@Controller
public class TomaPautadaViewController {

	@Autowired
	private TomaPautadaService tomaPautadaService;

	@GetMapping("/")
	public String indexTomaPautadaView() {
		return "indexTomaPautada";
	}

	@GetMapping("/addTomaPautada")
	public String addTomaPautadaView(Model model) {
		model.addAttribute("tomaPautada", new TomaPautada());
		return "addTomaPautada";
	}

	@GetMapping("/listTomaPautada")
	public String listTomaPautadaView(Model model) {
		model.addAttribute("tomasPautadas", tomaPautadaService.getAllTomasPautadas());
		return "listTomaPautada";
	}

	@GetMapping("/editTomaPautada/{id}")
	public String editTomaPautadaView(@PathVariable("id") Long id, Model model) {
		model.addAttribute("tomaPautada", tomaPautadaService.getTomaPautada(id));
		return "updateTomaPautada";
	}
}
