package com.app.demo.controller;

import java.io.InputStream;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;

import org.springframework.http.ContentDisposition;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;
import com.app.demo.service.*;

import java.io.IOException;
import java.util.List;

import org.languagetool.JLanguageTool;
import org.languagetool.language.BritishEnglish;
import org.languagetool.rules.RuleMatch;
import org.springframework.stereotype.Service;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;

import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ContentDisposition;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;


@Controller
public class GrammarController {
	
	@GetMapping("/")
	public String homepage()
	{
		
		return "index";
	}
	
	
	@PostMapping("/upload")
	public String upload(@RequestParam("file") MultipartFile file, Model model) {
		
		try {
		
	   String fileString	=	extractStringFromFile(file);
	   
	          List<RuleMatch> grammarIssues  = GrammarService.checkGrammar(fileString);
	          
	          String grammarCorrection = grammarIssues.toString();
	          
	          
	     FileCreation(grammarCorrection);
	   
	   
		System.out.println("File Info");
		System.out.println("name: " + file.getOriginalFilename());
		//System.out.println("content: " + fileString);
		
		model.addAttribute("GrammarFound",!(grammarIssues.isEmpty()));
        model.addAttribute("GrammarIssue", grammarCorrection);
		model.addAttribute("fileName", file.getOriginalFilename());
		model.addAttribute("filecontent", fileString);
		model.addAttribute("uploadSuccess", true);


		}
		
		catch(Exception e) {
	        e.printStackTrace();
	    }
		
		
		return "index2";
		
		
		
	}
	
	@PostMapping("/download")
	private ResponseEntity<byte[]> FileCreation(String grammarText) {
		try {
	        

	        String filename = "corrected_grammar.txt";

	        // Set headers for the response
	        HttpHeaders headers = new HttpHeaders();
	        headers.setContentType(MediaType.TEXT_PLAIN);
	        headers.setContentDisposition(ContentDisposition.attachment().filename(filename).build());
	        
	        headers.setCacheControl("no-cache, no-store, must-revalidate");
	        headers.setPragma("no-cache");
	        headers.setExpires(0);

	        return ResponseEntity.ok()
	                .headers(headers)
	                .body(grammarText.getBytes());

	    } catch (Exception e) {
	        e.printStackTrace();
	        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
	    }
		
	}
	
	
	@GetMapping("/index2")
	public String textPage()
	{
		return "index2";
	}


	
	
	

	private String extractStringFromFile(MultipartFile file) {
		try {
			InputStream inputStream = file.getInputStream();
			String content = new String(inputStream.readAllBytes());
			inputStream.close();
			return content;
			
		} catch (Exception e) {
			e.printStackTrace();
			return "Error reading file: " + e.getMessage();
			
		}
		
	}
	
	
	
}
