package com.site.portfolio;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.site.portfolio.product.ProductService;

@SpringBootTest
class PortfolioApplicationTests {
	
	// @Autowired
	// private ProductRepository productRepository;

	@Autowired
	private ProductService productService;

	@Test
	void testJpa() 
	{
		String[] names = {
			"갤럭시 버즈3 프로",
			"로지텍 MX Master 3S",
			"LG 울트라기어 모니터",
			"애플 매직 키보드",
			"소니 WH-1000XM5",
			"레노버 게이밍 키보드",
			"삼성 T7 외장 SSD 1TB",
			"앤커 65W 고속 충전기",
			"벨킨 USB-C 멀티 허브",
			"샤오미 스마트 스탠드"
		};

		int[] prices = {
			259000,
			139000,
			329000,
			119000,
			399000,
			89000,
			149000,
			45000,
			59000,
			39000
		};

		String[] descriptions = {
			"강력한 노이즈 캔슬링과 선명한 음질을 제공하는 프리미엄 무선 이어폰입니다.",
			"인체공학적 디자인과 정밀한 트래킹 기능을 갖춘 사무용 무선 마우스입니다.",
			"부드러운 화면 전환과 선명한 화질을 제공하는 게이밍 모니터입니다.",
			"깔끔한 디자인과 편리한 타이핑 경험을 제공하는 무선 키보드입니다.",
			"주변 소음을 효과적으로 차단하고 장시간 편안하게 사용할 수 있는 무선 헤드폰입니다.",
			"빠른 입력 반응과 뛰어난 내구성을 갖춘 게이밍 키보드입니다.",
			"대용량 파일을 빠르게 저장하고 전송할 수 있는 휴대용 외장 SSD입니다.",
			"스마트폰과 노트북을 빠르게 충전할 수 있는 고속 충전기입니다.",
			"다양한 USB 포트와 HDMI 연결을 지원하는 멀티 허브입니다.",
			"밝기와 색온도를 조절할 수 있어 공부와 업무에 적합한 스마트 스탠드입니다."
		};

		// for(int j = 0; j < 10; j++)
		// {
		// 	for(int i = 0; i < 10; i++)
		// 	{
		// 		String name = names[i];
		// 		int price = prices[i];
		// 		String description = descriptions[i];
		// 		this.productService.create(name, price, description);
		// 	}
		// }
		// // 상품 1
		// Product p1 = new Product();
		// p1.setName("무선 블루투스 이어폰");
		// p1.setPrice(59000);
		// p1.setDescription("고음질 사운드와 노이즈 캔슬링 기능을 지원하는 무선 이어폰");
		// this.productRepository.save(p1);

		// // 상품 2
		// Product p2 = new Product();
		// p2.setName("기계식 키보드");
		// p2.setPrice(89000);
		// p2.setDescription("타건감이 뛰어난 RGB 백라이트 기계식 키보드");
		// this.productRepository.save(p2);

		// // 상품 3
		// Product p3 = new Product();
		// p3.setName("게이밍 마우스");
		// p3.setPrice(45000);
		// p3.setDescription("정밀한 센서와 다양한 버튼을 지원하는 게이밍 마우스");
		// this.productRepository.save(p3);

		// // 상품 4
		// Product p4 = new Product();
		// p4.setName("27인치 모니터");
		// p4.setPrice(249000);
		// p4.setDescription("선명한 화질과 넓은 화면을 제공하는 FHD 모니터");
		// this.productRepository.save(p4);

		// // 상품 5
		// Product p5 = new Product();
		// p5.setName("USB-C 허브");
		// p5.setPrice(32000);
		// p5.setDescription("USB 포트와 HDMI 포트를 확장할 수 있는 멀티 허브");
		// this.productRepository.save(p5);

		// // 상품 6
		// Product p6 = new Product();
		// p6.setName("노트북 거치대");
		// p6.setPrice(27000);
		// p6.setDescription("높이 조절이 가능하며 안정적인 거치가 가능한 알루미늄 거치대");
		// this.productRepository.save(p6);

		// // 상품 7
		// Product p7 = new Product();
		// p7.setName("휴대용 보조배터리");
		// p7.setPrice(35000);
		// p7.setDescription("10000mAh 용량으로 스마트폰 충전을 지원하는 보조배터리");
		// this.productRepository.save(p7);

		// // 상품 8
		// Product p8 = new Product();
		// p8.setName("스마트 LED 스탠드");
		// p8.setPrice(42000);
		// p8.setDescription("밝기와 색온도 조절이 가능한 책상용 LED 스탠드");
		// this.productRepository.save(p8);

		// // 상품 9
		// Product p9 = new Product();
		// p9.setName("외장 SSD");
		// p9.setPrice(119000);
		// p9.setDescription("빠른 데이터 전송 속도를 지원하는 500GB 외장 SSD");
		// this.productRepository.save(p9);

		// // 상품 10
		// Product p10 = new Product();
		// p10.setName("웹캠");
		// p10.setPrice(65000);
		// p10.setDescription("온라인 회의와 영상 촬영에 적합한 Full HD 웹캠");
		// this.productRepository.save(p10);
	}

}
