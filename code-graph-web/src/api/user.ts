import { http } from "@/utils/http";

export interface ApiResponse<T = any> {
  code: number;
  message: string;
  data: T;
}

export type UserResult = ApiResponse<{
  /** `token` */
  token: string;
  /** 用户名 */
  username: string;
  /** 昵称 */
  nickname: string;
  /** `token`的过期时间 */
  expireTime: Date;
}>;

export type RefreshTokenResult = ApiResponse<{
  /** `token` */
  token: string;
  /** 用户名 */
  username: string;
  /** 昵称 */
  nickname: string;
  /** `token`的过期时间 */
  expireTime: Date;
}>;

/** 登录 */
export const getLogin = (data?: object) => {
  return http.request<UserResult>("post", "/api/auth/login", { data });
};

/** 刷新`token` */
export const refreshTokenApi = (token?: string) => {
  return http.request<RefreshTokenResult>("post", "/api/auth/refresh", {
    params: { token }
  });
};
