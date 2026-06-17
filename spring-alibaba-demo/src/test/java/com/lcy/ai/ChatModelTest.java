package com.lcy.ai;

import com.alibaba.cloud.ai.dashscope.chat.DashScopeChatModel;
import com.alibaba.cloud.ai.dashscope.image.DashScopeImageModel;
import com.alibaba.cloud.ai.dashscope.image.DashScopeImageOptions;
import org.junit.jupiter.api.Test;
import org.springframework.ai.image.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.ArrayList;
import java.util.List;

@SpringBootTest
public class ChatModelTest {
    @Autowired
    public DashScopeChatModel dashScopeChatModel;
    @Test
    void testChat(){
        String content = dashScopeChatModel.call("你是谁");
        System.out.println(content);
    }

    @Autowired
    DashScopeImageModel imageModel;
    @Test
    void text2Img(){
        // 模型默认为万象v1
        DashScopeImageOptions imageOptions = DashScopeImageOptions.builder()
                .withStyle("<sketch>")
                .build();
        ImageResponse imageResponse = imageModel.call(new ImagePrompt("广西民族大学人工智能学院张刚强"));
                String imageUrl = imageResponse.getResult().getOutput().getUrl();
        System.out.println(imageUrl);
    }

    @Test
    void text2Img2(){
//        String prompt = "帮我生成十张日系清新视觉风格，画面中是一位长相甜美的女孩，两个长低马尾点缀着可爱的夹子，增添了几分俏皮。女孩站在她那稍显凌乱却又精致的房子里，房间的一角有明亮的光线照射进来，十分耀眼。她的表情带着一丝调皮 整个画面画质模糊 构图松散，女孩甜美可爱，双手食指对着比动作，表情委屈。";
        String prompt ="帮我生成图片:20岁亚洲高颜值女孩,清纯甜妹长相,黑色低马尾,微分刘海,发丝自然微乱,有少量碎发修饰脸颊:皮肤白皙通透,眼睛大而圆,眼妆清淡,眉毛自然野生感,表情温柔:坐姿端正,身体微微前倾,双手交叠放在大腿之间,双腿并拢,膝盖微屈,整体姿态放松又略带娇羞:连体泳衣,细肩带设计.U型领口.浅粉色底+白色细格纹,满印红色樱桃与绿色叶子图案,樱桃带有白色高光点缀,肩带与领口包边为正红色,哑光速干泳衣面料,有轻微褶皱感,贴合身体曲线但不过分紧绷:室内恒温游泳馆,清澈的蓝色泳池水面,带有白色与蓝色相间的泳道线远处可见浅色大理石墙面与玻璃门窗,光线从右侧窗户透入,浅灰色带斑点的花岗岩泳池边缘,表面微湿,有轻微反光:柔和的自然光,主光源来自画面右侧,形成面部与身体的柔和侧光,阴影过渡自然:清新夏日感,色调偏暖,整体干净通透,无明显噪点或颗粒感:8K分辨率,超高清细节,专业级摄影,浅景深,背景轻微虚化主体清晰锐利;人像摄影,真实感强,保留皮肤自然纹理与发丝细节:低饱和度高亮度,粉色泳衣与蓝色泳池形成柔和对比肤色还原自然;图风格为写真,比例";

        DashScopeImageOptions imageOptions = DashScopeImageOptions.builder()
                .withModel("wan2.2-t2i-flash")
                .build();
        ImageResponse imageResponse = imageModel.call(new ImagePrompt(prompt,imageOptions));
        String imageUrl = imageResponse.getResult().getOutput().getUrl();
        System.out.println(imageUrl);
    }
    @Test
    void text2Img3(){
//        String prompt = "帮我生成十张日系清新视觉风格，画面中是一位长相甜美的女孩，两个长低马尾点缀着可爱的夹子，增添了几分俏皮。女孩站在她那稍显凌乱却又精致的房子里，房间的一角有明亮的光线照射进来，十分耀眼。她的表情带着一丝调皮 整个画面画质模糊 构图松散，女孩甜美可爱，双手食指对着比动作，表情委屈。";
        String prompt ="\"中国⼥孩, 圆脸, 看着镜头, 优雅的⺠族服装, 商业摄影, 室外, 电影级光\n" +
                "照, 半⾝特写, 精致的淡妆, 锐利的边缘.";
        DashScopeImageOptions imageOptions = DashScopeImageOptions.builder()
                .withModel("qwen-image-plus")
                .build();
        ImageResponse imageResponse = imageModel.call(new ImagePrompt(prompt,imageOptions));
        String imageUrl = imageResponse.getResult().getOutput().getUrl();
        System.out.println(imageUrl);
    }

    // 生产多张图片
    @Test
    void text2Img4(){
        String prompt ="帮我生成1张写真:年轻东亚女 性,温婉清新,长发(棕长卷),发丝自然垂 落,部分轻拂脸颊,清透裸妆(大面积橘粉照 红+橘红/豆沙唇色),眼神灵动温柔。 身着浅色系清新裙装(浅绿色碎花吊带) 姿态:低头轻嗅花香/侧身仰头被花簇半遮面 手持三角梅/书本浅笑/回眸眨眼。 场景:户外三角梅花海茂密玫红/正红色三 角梅簇环绕,背景翠绿枝叶,春日/夏日午后 阳光充足。 风格:CCD相机拍摄效果,韩式温柔风,通 透治愈。 色彩:低饱和暖调·主色为玫红/正红、奶白 浅绿/浅粉、翠绿,和谐温柔。 光影:柔和侧逆光/自然光,花叶斑驳光斑> 发丝与花瓣边缘有细腻高光,面部均匀补光 无硬阴影,朦胧氛围感。 构图:平视/略微俯拍/仰拍,中景/近景/特 写,人物居中/偏侧,三角梅作为前景/背景遮 挡画面层次丰富,呼吸感强。 细节:发丝微乱被风吹拂,三角梅花瓣饱满 书页泛黄,草编包纹理清晰整体清新治愈";


        DashScopeImageOptions imageOptions = DashScopeImageOptions.builder()
                .withModel("wan2.2-t2i-flash")
                .withN(1)
                .build();
        ImageResponse imageResponse = imageModel.call(new ImagePrompt(prompt,imageOptions));
        List<ImageGeneration> results = imageResponse.getResults();
        List<String> urls = new ArrayList<>(3);
        for (ImageGeneration image : results) {
            urls.add(image.getOutput().getUrl());
        }
        System.out.println(urls);
    }
}
