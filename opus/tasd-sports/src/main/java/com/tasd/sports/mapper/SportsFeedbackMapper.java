package com.tasd.sports.mapper;

import java.util.List;
import com.tasd.sports.domain.SportsFeedback;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
/**
 * 用户反馈Mapper接口
 * 
 * @author rainy_juzixiao
 * @date 2024-06-13
 */
@Mapper
public interface SportsFeedbackMapper extends BaseMapper<SportsFeedback>
{
    /**
     * 查询用户反馈
     * 
     * @param id 用户反馈主键
     * @return 用户反馈
     */
    public SportsFeedback selectSportsFeedbackById(Long id);

    /**
     * 查询用户反馈列表
     * 
     * @param sportsFeedback 用户反馈
     * @return 用户反馈集合
     */
    public List<SportsFeedback> selectSportsFeedbackList(SportsFeedback sportsFeedback);

    /**
     * 新增用户反馈
     * 
     * @param sportsFeedback 用户反馈
     * @return 结果
     */
    public int insertSportsFeedback(SportsFeedback sportsFeedback);

    /**
     * 修改用户反馈
     * 
     * @param sportsFeedback 用户反馈
     * @return 结果
     */
    public int updateSportsFeedback(SportsFeedback sportsFeedback);

    /**
     * 删除用户反馈
     * 
     * @param id 用户反馈主键
     * @return 结果
     */
    public int deleteSportsFeedbackById(Long id);

    /**
     * 批量删除用户反馈
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteSportsFeedbackByIds(Long[] ids);
}
