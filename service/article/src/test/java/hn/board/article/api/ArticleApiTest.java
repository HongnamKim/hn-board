package hn.board.article.api;

import hn.board.article.service.response.ArticleResponse;
import lombok.AllArgsConstructor;
import lombok.Getter;
import org.junit.jupiter.api.Test;
import org.springframework.web.client.RestClient;

public class ArticleApiTest {
	RestClient restClient = RestClient.create("http://localhost:9000");

	@Test
	void createTest() {
		ArticleResponse response = create(new ArticleCreateRequest("hi", "my content", 1L, 1L));

    System.out.println("response = " + response);
	}



	ArticleResponse create(ArticleCreateRequest request) {
		return restClient.post()
						.uri("/v1/articles")
						.body(request)
						.retrieve()
						.body(ArticleResponse.class);
	}

	@Test
	void readTest(){
		ArticleResponse response = read(256431435472916480L);
    System.out.println("response = " + response);
	}

	ArticleResponse read(Long articleId) {
		return restClient.get()
						.uri("/v1/articles/{articleId}", articleId)
						.retrieve()
						.body(ArticleResponse.class);
	}

	@Getter
	@AllArgsConstructor
	static class ArticleCreateRequest {
		private String title;
		private String content;
		private Long writerId;
		private Long boardId;
	}

	@Getter
	@AllArgsConstructor
	static class ArticleUpdateRequest {
		private String title;
		private String content;
	}
}
