package kr.or.ddit.notice.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import kr.or.ddit.ServiceResult;
import kr.or.ddit.notice.mapper.INoticeMapper;
import kr.or.ddit.vo.NoticeVO;
import kr.or.ddit.vo.PaginationInfoVO;

@Service
public class NoticeServiceImpl implements INoticeService {
	
	@Autowired
	private INoticeMapper mapper;

	@Override
	public ServiceResult insertNotice(NoticeVO noticeVO) {
		ServiceResult result = null;
		
		int status = mapper.insertNotice(noticeVO);
		if(status > 0) {		// 등록 성공
			result = ServiceResult.OK;
		}else {					// 등록 실패
			result = ServiceResult.FAILED;
		}
		
		return result;
	}

	@Override
	public NoticeVO selectNotice(int noticeNo) {
		mapper.incrementHit(noticeNo);	
		return mapper.selectNotice(noticeNo);
	}


	@Override
	public ServiceResult updateNotice(NoticeVO noticeVO) {
		ServiceResult result = null;
		
		int status = mapper.updateNotice(noticeVO);
		if(status > 0) {		// 수정 성공
			result = ServiceResult.OK;
		}else {					// 수정 실패
			result = ServiceResult.FAILED;
		}
		
		return result;
	}

	@Override
	public ServiceResult deleteNotice(int noticeNo) {
		ServiceResult result = null;
		
		int status = mapper.deleteNotice(noticeNo);
		if(status > 0) {		// 삭제성공
			result = ServiceResult.OK;
		}else {
			result = ServiceResult.FAILED;
		}
			
		return result;
	}

	@Override
	public int selectNoticeCount(PaginationInfoVO<NoticeVO> pagingVO) {
		
		return mapper.selectNoticeCount(pagingVO);
	}

	@Override
	public List<NoticeVO> selectNoticeList(PaginationInfoVO<NoticeVO> pagingVO) {
		
		return mapper.selectNoticeList(pagingVO);
	}

	@Override
	public void incrementHit(int noticeNo) {
		// TODO Auto-generated method stub
		
	}

	
	

	

	

	

		
}
