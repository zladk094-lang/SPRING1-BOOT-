package kr.or.ddit.notice.web;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import kr.or.ddit.ServiceResult;

import kr.or.ddit.notice.service.INoticeService;
import kr.or.ddit.vo.NoticeVO;


@Controller
@RequestMapping("/notice")
public class NoticeModifyController {
	
	@Autowired
	private INoticeService noticeService; 
	
	@GetMapping("/update.do")
	public String noticeUpdateForm(int noticeNo, Model model) {
		NoticeVO noticeVO = noticeService.selectNotice(noticeNo);
		model.addAttribute("notice", noticeVO);
		model.addAttribute("status", "u");
		return "notice/form";
	}
	
	@PostMapping("/update.do")
	public String boardUpdate(NoticeVO noticeVO, Model model) {
		String goPage= "";
		ServiceResult result = noticeService.updateNotice(noticeVO);
		if(result.equals(ServiceResult.OK)) {
			goPage = "redirect:/notice/detail.do?noticeNo=" + noticeVO.getNoticeNo();
		}else {
			model.addAttribute("notice", noticeVO);
			model.addAttribute("status", "u");
			goPage = "notice/form";
		}
		return goPage;
	}
	
	@PostMapping("/delete.do")
	public String noticeDelete(int noticeNo, Model model) {
		String goPage = "";
		ServiceResult result = noticeService.deleteNotice(noticeNo);
		if(result.equals(ServiceResult.OK)) {	// 삭제 성공
			goPage = "redirect:/notice/list.do";
		}else {									// 삭제 실패
			goPage = "redirect:/notice/detail.do?noticeNo=" + noticeNo;
		}
		
		return goPage;
	}
	
}
