package kr.or.ddit.main.web;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class MainController {

	// 메인화면 요청
	@GetMapping({"/", "/main.do"})
	public String main() {
		return "main";
	}
	
}
