package com.board.basic;

import com.board.basic.article.ArticleRepository;
import com.board.basic.article.ArticleService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class BasicApplicationTests {

	@Autowired
	private ArticleService articleService;

	@Autowired
	private ArticleRepository articleRepository;

	@Test
	void testJpa012() {
		for (int i = 1; i <= 10; i++) {
			String title = String.format("테스트 데이터입니다:[%03d]", i);
			String content = "내용무";
			this.articleService.create(title, content, null);
		}
	}

}
