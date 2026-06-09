package kr.or.ddit.free.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import kr.or.ddit.ServiceResult;
import kr.or.ddit.free.mapper.IFreeMapper;
import kr.or.ddit.vo.FreeVO;
import kr.or.ddit.vo.PaginationInfoVO;

@Service
public class FreeServiceImpl implements IFreeService {

	@Autowired
	private IFreeMapper mapper;
	
	@Override
	public FreeVO selectFree(int freeNo) {
		mapper.incrementHit(freeNo);
		return mapper.selectFree(freeNo);
	}

	@Override
	public ServiceResult insertFree(FreeVO freeVO) {
		ServiceResult result = null;
		
		int status = mapper.insertFree(freeVO);
		if(status > 0) {
			result = ServiceResult.OK;
		}else {
			result = ServiceResult.FAILED;
		}
		
		return result;
	}

	@Override
	public ServiceResult updateFree(FreeVO freeVO) {
		ServiceResult result = null;
		
		int status = mapper.updateFree(freeVO);
		if(status > 0) {
			result = ServiceResult.OK;
		}else {
			result = ServiceResult.FAILED;
		}
		
		return result;
	}

	@Override
	public ServiceResult deleteFree(int freeNo) {
		ServiceResult result = null;
		
		int status = mapper.deleteFree(freeNo);
		if(status > 0) {
			result = ServiceResult.OK;
		}else {
			result = ServiceResult.FAILED;
		}
		
		return result;
	}

	@Override
	public int selectfreeCount(PaginationInfoVO<FreeVO> pagingVO) {
		
		return mapper.selectFreeCount(pagingVO);
	}

	@Override
	public List<FreeVO> selectFreeList(PaginationInfoVO<FreeVO> pagingVO) {
		
		return mapper.selectFreeList(pagingVO);
	}
	
	
		

}















