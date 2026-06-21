package com.lcy.ai.service;

import com.lcy.ai.entity.UserInfo;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class UserService {
    static Map<String, UserInfo> map = new HashMap<String, UserInfo>();
    static {
        map.put("zhangsan",new UserInfo("zhangsan", 18, "男", "北京"));
        map.put("lisi",new UserInfo("lisi", 19, "男", "上海"));
        map.put("wangwu",new UserInfo("wangwu", 20, "⼥", "⼴州"));
        map.put("zhaoliu",new UserInfo("zhaoliu", 21, "⼥", "深圳"));
        map.put("sunqi",new UserInfo("sunqi", 22, "男", "西安"));
        map.put("zhouba",new UserInfo("zhouba", 23, "⼥", "天津"));
    }


    @Tool(description = "根据⽤⼾的姓名, 获取⽤⼾信息")
    public String getUserInfo(String username) {
        if (map.containsKey(username)) {
            return map.get(username).toString();
        }
        return "未查询到⽤⼾信息";
    }
}
