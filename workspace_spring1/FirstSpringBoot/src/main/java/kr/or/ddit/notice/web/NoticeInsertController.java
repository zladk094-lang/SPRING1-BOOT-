package kr.or.ddit.notice.web;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import io.micrometer.common.util.StringUtils;
import kr.or.ddit.ServiceResult;
import kr.or.ddit.notice.service.INoticeService;
import kr.or.ddit.vo.NoticeVO;

@Controller
@RequestMapping("/notice")
public class NoticeInsertController {
	
	@Autowired
	private INoticeService noticeService;
	
	@GetMapping("/form.do")
	public String noticeList() {
		return "notice/form";
	}
	
	@PostMapping("/insert.do")
	public String noticeInsert(NoticeVO noticeVO, Model model) {
		String goPage = "";
		Map<String, String> errors = new HashMap<>();
		
		if(StringUtils.isBlank(noticeVO.getNoticeTitle())) {
			errors.put("noTitle", "제목을 입력해주세요!");
		}
		if(StringUtils.isBlank(noticeVO.getNoticeContent())) {
			errors.put("noContent", "내용을 입력해주세요!");
		}
		
		if(errors.size() > 0) {
			model.addAttribute("errors", errors);
			model.addAttribute("notice", noticeVO);
			goPage = "notice/form";
		}else {
			noticeVO.setNoticeWriter("a001");	// 로그인 사용자 하드코딩
			ServiceResult result = noticeService.insertNotice(noticeVO);
			if(result.equals(ServiceResult.OK)) {		// 등록 성공
				goPage = "redirect:/notice/detail.do?NoticeNo=" + noticeVO.getNoticeNo();
			}else {										// 등록 실패
				model.addAttribute("notice", noticeVO);
				goPage = "notice/form";
			}
		}
		  return goPage;
		
	}
	
	
}























