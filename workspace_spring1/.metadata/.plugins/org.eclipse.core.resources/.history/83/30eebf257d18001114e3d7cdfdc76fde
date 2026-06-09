package kr.or.ddit.notice.service;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

import kr.or.ddit.ServiceResult;

import kr.or.ddit.vo.NoticeVO;
import kr.or.ddit.vo.PaginationInfoVO;


public interface INoticeService {

	public ServiceResult insertNotice(NoticeVO noticeVO);
	
	public void incrementHit(int noticeNo);

	public NoticeVO selectNotice(int noticeNo);

	public ServiceResult updateNotice(NoticeVO noticeVO);

	public ServiceResult deleteNotice(int noticeNo);

	public int selectNoticeCount(PaginationInfoVO<NoticeVO> pagingVO);

	public List<NoticeVO> selectNoticeList(PaginationInfoVO<NoticeVO> pagingVO);

	
}
