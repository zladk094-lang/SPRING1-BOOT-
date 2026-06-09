package kr.or.ddit.board.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import kr.or.ddit.ServiceResult;
import kr.or.ddit.board.mapper.IBoardMapper;
import kr.or.ddit.vo.BoardVO;
import kr.or.ddit.vo.PaginationInfoVO;
@Service
public class BoardServiceImpl implements IBoardService {
	
	@Autowired
	private IBoardMapper mapper;

	@Override
	public ServiceResult insertBoard(BoardVO boardVO) {
		ServiceResult result = null;
		
		int status = mapper.insertBoard(boardVO);
		if(status > 0) {		// 등록 성공
			result = ServiceResult.OK;
		}else {					// 등록 실패
			result = ServiceResult.FAILED;
		}
		
		return result;
	}

	@Override
	public BoardVO selectBoard(int boNo) {
		// 조회수 증가
		mapper.incrementHit(boNo);	
		return mapper.selectBoard(boNo);
	}

	@Override
	public ServiceResult updateBoard(BoardVO boardVO) {
		ServiceResult result = null;
		
		int status = mapper.updateBoard(boardVO);
		if(status > 0) {		// 수정 성공
			result = ServiceResult.OK;
		}else {					// 수정 실패
			result = ServiceResult.FAILED;
		}
		
		return result;
	}

	@Override
	public ServiceResult deleteBoard(int boNo) {
		ServiceResult result = null;
		
		int status = mapper.deleteBoard(boNo);
		if(status > 0) {		// 삭제성공
			result = ServiceResult.OK;
		}else {
			result = ServiceResult.FAILED;
		}
			
		return result;
	}

	@Override
	public int selectBoardCount(PaginationInfoVO<BoardVO> pagingVO) {
		
		return mapper.selectBoardCount(pagingVO);
	}

	@Override
	public List<BoardVO> selectBoardList(PaginationInfoVO<BoardVO> pagingVO) {
		
		return mapper.selectBoardList(pagingVO);
	}

}
