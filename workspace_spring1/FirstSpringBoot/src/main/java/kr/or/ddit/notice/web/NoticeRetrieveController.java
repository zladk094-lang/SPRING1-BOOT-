package kr.or.ddit.notice.web;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import io.micrometer.common.util.StringUtils;

import kr.or.ddit.notice.service.INoticeService;

import kr.or.ddit.vo.NoticeVO;
import kr.or.ddit.vo.PaginationInfoVO;

@Controller
@RequestMapping("/notice")
public class NoticeRetrieveController {

	@Autowired
	private INoticeService noticeService;
	
	// 일반 게시판 목록 요청
	@RequestMapping("/list.do")
	public String noticeList(
		@RequestParam(name = "page", required = false, defaultValue = "1") int currentPage,
		@RequestParam(required = false, defaultValue = "title") String searchType,
		@RequestParam(required = false) String searchWord,
		Model model
			) {
		PaginationInfoVO<NoticeVO> pagingVO = new PaginationInfoVO<>();
		
		// 브라우저에서 검색한 검색 유형, 검색 키워드를 이용하여 검색 처리
		// 검색 키워드가 있으면 검색을 한거고, 키워드가 없으면 검색을 하지 않음
		if(StringUtils.isNotBlank(searchWord)) {	// 검색 진행함
			pagingVO.setSearchType(searchType);
			pagingVO.setSearchWord(searchWord);
			// list 페이지에서 검색한 내역을 사용자에게 그대로 보여주기 위해 model 이라는 데이터 전달자를 
			// 통해 데이터를 전달합니다.
			model.addAttribute("searchType", searchType);
			model.addAttribute("searchWord", searchWord);
		}
		
		// startRow, endRow, startPage, endPage를 결정
		pagingVO.setCurrentPage(currentPage);
		// 목록 총 게시글 수 가져오기(totlaRecode)
		int totalRecord = noticeService.selectNoticeCount(pagingVO);
		// totalPage를 결정
		pagingVO.setTotalRecode(totalRecord);
		List<NoticeVO> dataList = noticeService.selectNoticeList(pagingVO);
		// 1페이지에 해당하는 screenSize 갯수만큼의 게시글이 목록으로 저장
		pagingVO.setDataList(dataList);
		
		model.addAttribute("pagingVO", pagingVO);
		return "notice/list";
	}
	
	// 일반 게시판 상세보기 요청
	@GetMapping("/detail.do")
	public String noticeDetail(int noticeNo, Model model) {
		
		NoticeVO noticeVO = noticeService.selectNotice(noticeNo);
		model.addAttribute("notice", noticeVO);
		return "notice/view";
	}
	
}
