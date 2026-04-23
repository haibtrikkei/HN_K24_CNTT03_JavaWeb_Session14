package session14.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import session14.model.entity.City;
import session14.service.CityService;
import session14.service.CountryService;

@Controller
@RequestMapping("/cities")
public class CityController {
    @Autowired
    private CityService cityService;
    @Autowired
    private CountryService countryService;

    @GetMapping("/add")
    public String addCity(Model model){
        model.addAttribute("city", new City());
        model.addAttribute("listCountries",countryService.getOnlyCountries());
        return "insertCity";
    }

    @PostMapping("/add")
    public String doAddCity(@ModelAttribute("city")City city, Model model){
        boolean result = cityService.insertCity(city);
        if(result){
            return "redirect:/countries";
        }else{
            model.addAttribute("error","Thêm mới thành phố thất bại!");
            model.addAttribute("city", city);
            model.addAttribute("listCountries",countryService.getOnlyCountries());
            return "insertCity";
        }
    }
}
