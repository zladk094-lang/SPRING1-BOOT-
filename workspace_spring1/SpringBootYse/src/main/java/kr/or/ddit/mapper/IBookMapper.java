package kr.or.ddit.mapper;

import java.util.List;
import java.util.Map;

import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface IBookMapper {

	public int insert(Map<String, Object> param);

	public Map<String, Object> selectBook(int bookId);

	public int update(Map<String, Object> map);

	public int remove(Map<String, Object> map);

	public List<Map<String, Object>> selectBookList(Map<String, Object> map);

}
