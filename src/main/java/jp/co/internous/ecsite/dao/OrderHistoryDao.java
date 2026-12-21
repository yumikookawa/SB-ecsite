package jp.co.internous.ecsite.dao;

import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;

/**

 */
@Mapper
public interface OrderHistoryDao {


	@Insert("""
    			INSERT INTO
    			 order_history
    			 (product_id,order_count,ordered_at)
    			VALUES
    			 (#{productId},#{orderCount},NOW());
            """)
	public void insertOrderHistory(int productId, int orderCount);

}
