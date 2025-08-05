package com.example.demo;

import org.junit.jupiter.api.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.nio.channels.FileChannel;

import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;

@RunWith(SpringRunner.class)
@SpringBootTest
@AutoConfigureMockMvc
class DemoApplicationTests {

//    @MockitoBean
//    private UserMapper userMapper;

    @Autowired
    private MockMvc mockMvc;


    @Test
    void contextLoads() throws Exception{

//        User mockUser = Mockito.mock(User.class);
//        String jsonStr = JSONUtil.toJsonStr(mockUser);
        mockMvc.perform(MockMvcRequestBuilders
                .post("/user/redis")
//                .content(jsonStr)
                .accept(MediaType.APPLICATION_JSON)
                .contentType(MediaType.APPLICATION_JSON_VALUE))
                .andExpect(MockMvcResultMatchers.status().isOk())
                .andDo(print());

        System.out.println("...");
    }

    @Test
    void testFile() throws Exception{

        String inputPath = "C:\\Users\\zhangjunlong\\Pictures\\1.png";
        String outputPath = "C:\\Users\\zhangjunlong\\Pictures\\1-副本.png";

        try(FileInputStream inputStream = new FileInputStream(inputPath);
            FileOutputStream outputStream = new FileOutputStream(outputPath)) {
            FileChannel inChannel = inputStream.getChannel();
            FileChannel outChannel = outputStream.getChannel();
            inChannel.transferTo(0, inChannel.size(), outChannel);
            System.out.println("文件赋值完毕");
        }

        System.out.println("...");
    }

}
