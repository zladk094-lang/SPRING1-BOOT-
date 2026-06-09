package kr.or.ddit.free.web;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import kr.or.ddit.ServiceResult;
import kr.or.ddit.free.service.IFreeService;

import kr.or.ddit.vo.FreeVO;

@Controller
@RequestMapping("/free")
public class FreeModifyController {
	
	@Autowired
	private IFreeService freeService;
	
	@GetMapping("/update.do")
	public String freeUpdateForm(int freeNo, Model model) {
		FreeVO freeVO = freeService.selectFree(freeNo);
		model.addAttribute("free", freeVO);
		model.addAttribute("status", "u");
		return "free/form";
	}
	
	@PostMapping("/update.do")
	public String freeUpdate(FreeVO freeVO, Model model) {
		String goPage= "";
		ServiceResult result = freeService.updateFree(freeVO);
		if(result.equals(ServiceResult.OK)) {
			goPage = "redirect:/free/detail.do?freeNo=" + freeVO.getFreeNo();
		}else {
			model.addAttribute("free", freeVO);
			model.addAttribute("status", "u");
			goPage = "free/form";
		}
		return goPage;
	}
	
	@PostMapping("/delete.do")
	public String freeDelete(int freeNo, Model model) {
		String goPage = "";
		ServiceResult result = freeService.deleteFree(freeNo);
		if(result.equals(ServiceResult.OK)) {	// 삭제 성공
			goPage = "redirect:/free/list.do";
		}else {									// 삭제 실패
			goPage = "redirect:/free/detail.do?freeNo=" + freeNo;
		}
		
		return goPage;
	}
	
}








