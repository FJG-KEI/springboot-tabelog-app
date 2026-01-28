package com.example.nagoyameshi.controller;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.test.context.support.WithUserDetails;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
public class AdminUserControllerTest {
	
	@Autowired
	private MockMvc mockMvc;
	
	@Test
	void 未ログイン_管理者ページ会員一覧アクセス_ログインへリダイレクト() throws Exception {
		mockMvc.perform(get("/admin/users"))
		       .andExpect(status().is3xxRedirection())
		       .andExpect(redirectedUrl("http://localhost/login"));
	}
	
	@Test
	@WithUserDetails("taro.samurai@example.com")
	void 一般ユーザー_管理者ページ会員一覧アクセス_403エラー() throws Exception {
		mockMvc.perform(get("/admin/users"))
		       .andExpect(status().isForbidden());
	}
	
	@Test
	@WithUserDetails("hanako.samurai@example.com")
	void 管理者_管理者ページ会員一覧アクセス_成功() throws Exception {
		mockMvc.perform(get("/admin/users"))
		       .andExpect(status().isOk())
		       .andExpect(view().name("admin/users/index"));
	}
	
	@Test
	void 未ログイン_管理者ページ会員詳細アクセス_ログインへリダイレクト() throws Exception {
		mockMvc.perform(get("/admin/users/1"))
		       .andExpect(status().is3xxRedirection())
		       .andExpect(redirectedUrl("http://localhost/login"));
	}
	
	@Test
	@WithUserDetails("taro.samurai@example.com")
	void 一般ユーザー_管理者ページ会員詳細アクセス_403エラー() throws Exception {
		mockMvc.perform(get("/admin/users/1"))
		       .andExpect(status().isForbidden());
	}
	
	@Test
	@WithUserDetails("hanako.samurai@example.com")
	void 管理者_管理者ページ会員詳細アクセス_成功() throws Exception {
		mockMvc.perform(get("/admin/users/1"))
		       .andExpect(status().isOk())
		       .andExpect(view().name("admin/users/show"));
	}
}
