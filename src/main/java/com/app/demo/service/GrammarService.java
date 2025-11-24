package com.app.demo.service;

import java.io.IOException;
import java.util.List;

import org.languagetool.JLanguageTool;
import org.languagetool.language.BritishEnglish;
import org.languagetool.rules.RuleMatch;
import org.springframework.stereotype.Service;

@Service
public class GrammarService {
	
	public static List<RuleMatch> checkGrammar(String text) throws IOException {
        // Initialize the tool for English. You can use other languages as well.
        JLanguageTool langTool = new JLanguageTool(new BritishEnglish());
        
        // Get the list of matching rules that were violated
        List<RuleMatch> matches = langTool.check(text);
        
        // You can process these matches here (e.g., log them, or create a summary)
        for (RuleMatch match : matches) {
           // System.out.println("Potential error at line " + match.getLine() + ", column " +
         //           match.getColumn() + ": " + match.getMessage());
        //    System.out.println("Suggested correction(s): " + match.getSuggestedReplacements());
        }
        
        return matches;
    }
	

}
