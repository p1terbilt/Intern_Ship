package app.controller;

import app.service.DictionaryService;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class WebController {

    private final DictionaryService dictionaryService;

    public WebController(DictionaryService dictionaryService) {
        this.dictionaryService = dictionaryService;
    }

    @GetMapping("/")
    public String index(@RequestParam(defaultValue = "ALL") String type,
                        @RequestParam(defaultValue = "") String query,
                        Model model) {
        model.addAttribute("keys", dictionaryService.search(type, query));
        model.addAttribute("currentType", type);
        model.addAttribute("currentQuery", query);
        return "index";
    }

    @GetMapping("/edit")
    public String editPage(@RequestParam(required = false) Long id, Model model) {
        if (id != null) {
            model.addAttribute("dictKey", dictionaryService.getKeyById(id));
        }
        return "edit";
    }

    @PostMapping("/save")
    public String save(@RequestParam(required = false) Long id,
                       @RequestParam String dictType,
                       @RequestParam String keyValue,
                       @RequestParam(required = false) String val,
                       Model model) {
        try {
            dictionaryService.saveOrUpdate(id, dictType, keyValue, val);
            return "redirect:/";
        } catch (IllegalArgumentException e) {
            model.addAttribute("error", e.getMessage());
            return "edit";
        }
    }

    @DeleteMapping("/api/key/{id}")
    @ResponseBody
    public ResponseEntity<?> deleteKey(@PathVariable Long id) {
        dictionaryService.deleteKey(id);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/api/key/{keyId}/value/{valueId}")
    @ResponseBody
    public ResponseEntity<?> deleteValue(@PathVariable Long keyId, @PathVariable Long valueId) {
        dictionaryService.deleteValue(keyId, valueId);
        return ResponseEntity.ok().build();
    }
}
