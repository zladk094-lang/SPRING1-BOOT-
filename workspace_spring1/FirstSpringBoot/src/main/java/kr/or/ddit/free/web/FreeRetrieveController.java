package kr.or.ddit.free.web;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import io.micrometer.common.util.StringUtils;
import kr.or.ddit.free.service.IFreeService;

import kr.or.ddit.vo.FreeVO;
import kr.or.ddit.vo.PaginationInfoVO;

@Controller
@RequestMapping("/free")
public class FreeRetrieveController {
	
	@Autowired
	private IFreeService freeService;

	@RequestMapping("/list.do")
	public String freeList(
		@RequestParam(name = "page", required = false, defaultValue = "1") int currentPage,
		@RequestParam(required = false, defaultValue = "title") String searchType,
		@RequestParam(required = false) String searchWord,
		Model model
			) {
		PaginationInfoVO<FreeVO> pagingVO = new PaginationInfoVO<>();
		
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
			
		pagingVO.setCurrentPage(currentPage);
		int totalRecode = freeService.selectfreeCount(pagingVO);
		pagingVO.setTotalRecode(totalRecode);
		List<FreeVO> dataList = freeService.selectFreeList(pagingVO);
		pagingVO.setDataList(dataList);
		
		model.addAttribute("pagingVO", pagingVO);
		return "free/list";
	}
	
	
	// 자유 게시판 상세보기 요청
	@GetMapping("/detail.do")
	public String freeDetail(int freeNo, Model model) {
		FreeVO freeVO = freeService.selectFree(freeNo);
		model.addAttribute("free", freeVO);
		return "free/view";
	}
}
