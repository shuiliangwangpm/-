package com.example.data

import java.io.Serializable

data class Course(
    val id: String,
    val title: String,
    val field: String, // 物联网, 人工智能, 大数据, 区块链, 工业互联网, 其它
    val price: String, // "免费" or "¥10.00"
    val isPaid: Boolean,
    val learnerCount: Int,
    val lecturer: String,
    val avatarColorHex: String,
    val summary: String,
    val chapters: List<String> = listOf("第1章：常识篇 - 基础概念与架构", "第2章：巩固篇 - 核心实践与编程", "第3章：提升篇 - 高级网关与调试", "第4章：应用篇 - 综合项目实操")
) : Serializable

data class Certificate(
    val id: String,
    val title: String,
    val badgeLabel: String, // "热门", "推荐", "自考"
    val type: String, // 行业认证, 工信部教考中心专项技术证书, 数字技术工程师, 职业技能等级证书
    val field: String,
    val sSlogan: String,
    val sloganDetail: String,
    val authority: String,
    val condition: String,
    val suitableFor: String,
    val fee: String,
    val coursesInvolved: List<String>,
    val examTime: String = "周六 09:00 - 11:30 (线上双机位)"
) : Serializable

data class ClassSeminar(
    val id: String,
    val title: String,
    val field: String,
    val cost: String,
    val capacity: Int,
    val learnersCount: Int,
    val lecturer: String,
    val dateRange: String,
    val description: String,
    val syllabus: List<String> = listOf("第一单元：容器化部署基础", "第二单元：Go微服务通信精讲", "第三单元：物联网消息队列调试")
) : Serializable

data class LiveBroadcast(
    val id: String,
    val title: String,
    val startTime: String,
    val duration: String,
    val status: String, // "正在直播", "未开始", "精彩回放"
    val viewerCount: Int,
    val lecturer: String,
    val documentTitle: String = "远大才华教学参考资料.pdf"
) : Serializable

data class TrainingAnnouncement(
    val id: String,
    val title: String,
    val publishDate: String,
    val method: String, // 线上下 / 线上 / 线下
    val location: String, // 北京, 南京, 其它
    val charge: String = "免费",
    val scheduleContent: String = "第一课时：概念体系和人财培养；第二课时：生态核心组件开发实物；第三课时：证书授予仪式。"
) : Serializable

data class Lecturer(
    val name: String,
    val title: String,
    val field: String,
    val bio: String,
    val imageResId: String = "" // Placeholder
) : Serializable

data class NewsInfo(
    val id: String,
    val title: String,
    val category: String, // 新闻资讯, 行业政策, 独家视点
    val source: String, // 中国职业教育, 中国教育报, 人民日报, 百度新闻
    val timeStr: String,
    val viewCount: Int,
    val text: String
) : Serializable

object MockDataProvider {

    val lecturers = listOf(
        Lecturer("陈雅", "高级讲师", "物联网 / 人工智能", "毕业于云南大学计算机科学与技术专业。有多项大中型软件仿真及边缘网关开发项目经验，精通嵌入式系统架构、Flink、Kafka编程。"),
        Lecturer("李破山", "金融学院特聘讲师", "金融科技", "金融学院中青年骨干讲师，从业近二十年来，精通分布式商业计算。曾兼任国内多家商业银行系统架构师，主持设计三代分布式支付核心交易网络。"),
        Lecturer("李铭", "人工智能方向学科带头人", "人工智能 / 深度学习", "新加坡南洋理工大学计算机科学博士。在谷歌、DeepMind参与数个大型端侧神经翻译、语音合成前沿项目。在NeurIPS、ICML发表学术论文40余篇。"),
        Lecturer("陈雅文", "金融交易研究员", "证券分析", "清华大学金融工程硕士，曾任两家头部券商核心量化分析师。全面参与中国央行数字人民币在支付底座的实战演练。"),
        Lecturer("张薇", "特聘设计顾问", "艺术设计", "曾任Apple美国加州创意部视觉设计组长。主导多款核心硬件包工业触感体验与美学评比。主张‘在克制的设计中展现技术深度与灵动的生命力’。"),
        Lecturer("王拓", "教研基地高级生物工程师", "工业互联网 / 生物工程", "英国牛津大学基因转译学博士，CRISPR/Cas9基础试剂序列改造人之一，承担着两项工信部生物传感器工业互联网互联互通教研基地课题。")
    )

    val announcements = listOf(
        TrainingAnnouncement("A01", "大数据工程人员培训班2601", "2026-02-01", "线上 / 线下", "江苏省 / 南京", "免费"),
        TrainingAnnouncement("A02", "物联网工程师培训026", "2026-01-23", "线上 / 线下", "北京市 / 大兴区", "免费"),
        TrainingAnnouncement("A03", "大数据技术人员培训", "2026-01-07", "线上 / 线下", "北京市 / 东城区", "免费"),
        TrainingAnnouncement("A04", "大数据技术人员培训261", "2026-01-31", "线下", "北京市 / 朝阳区", "自费 ¥2500"),
        TrainingAnnouncement("A05", "大数据技术人员培训262", "2026-02-01", "线上", "线上培训系统", "免费")
    )

    val news = listOf(
        NewsInfo(
            "N01", "职业院校教师人工智能素养及发展调研报告", "自考政策", "中国职业教育", "14:40:32", 154,
            "准备与AI共舞了吗？随着职业教育的全面升级，中高职院校在日常考核中加入了智慧工具使用技能等级。本次调研走访全国12.8万名骨干教师，发现利用AI工具优化备课、设计智能微课的人数已达六成以上。报告呼吁加速产教结合，以教考中心认证标准培育现代双师型教师..."
        ),
        NewsInfo(
            "N02", "“双高”建设应着力提升五个服务能力", "行业动态", "中国教育报", "16:55:57", 239,
            "多位职业院校校长和职教界学者指出，当前的“双高”建设必须紧密嵌入国家区域协同体系，打通培训、考试、考证以及绿色就业对接的整个回路，避免虚假培训、套取国家补贴等历史陈疾，让职教学历、职业认证切实匹配产业硬通货用工需求..."
        ),
        NewsInfo(
            "N03", "产教融合看职业教育新前景", "独家视点", "人民日报", "17:34:30", 387,
            "“手握高薪，心系蓝领，不用两年翻番！”。毕业即就业，上岗即高工。新大陆时代科技与行业名校、高职院建立了深层对接。通过在校期间让学生学习‘OFCA开源鸿蒙开发’、‘物联网基装调试’等工信部教考中心一站式配套，让技能直接赋能高含金量岗位..."
        ),
        NewsInfo(
            "N04", "焦点访谈 | 冰雪消费热背后，一条完善的冰雪经济产业链", "独家视点", "百度新闻", "13:49:50", 412,
            "央视网消息。随着冰雪消费客流量猛增，雪场客运安全员、人工智能物联网测温传感检测员、冰雪度假区微循环调度师等新兴工种需求供不应求。对相关复合型高技能人才开展高频职业培训迫在眉睫，远大才华技能大平台已启动了冬运配套专项认证班..."
        )
    )

    val certificates = listOf(
        Certificate(
            "C01", "OFCA-OpenHarmony 分布式技术开发工程师认证", "热门", "工信部教考中心专项技术证书", "物联网",
            "赋能核心发展，铸就技术硬实力",
            "OFCA-OpenHarmony 认证体系由工信部教考中心和开源鸿蒙联合主考。专注于分布式端侧开发、多设备互连、传感器感知系统以及Harmony智能应用全栈编写。是目前极具含金量的开源生态技术硬通货。",
            "工信部教育与考试中心", "大专及以上学历, 掌握基础C++/Java", "鸿蒙应用开发者, 物联网底层研发人员", "¥10.00",
            listOf("GO容器化微服务系统实战", "物联网基础知识")
        ),
        Certificate(
            "C02", "人工智能训练师项目实战证书", "自考", "职业技能等级证书", "人工智能",
            "智能时代，实战引领未来",
            "人工智能训练师证书（三级/高级工）是国家职业大典认定的最新认证。旨在考核学员在机器学习、计算机视觉、知识图谱及海量异构语料语意微调（Fine-Tuning）的工程应用能力。适合准备晋升AI高级训练师的高校与企业师徒。",
            "人社部职业技能鉴定中心 / 远大才华", "中专及以上学历, 1年以上计算机操作经验", "机器学习工程师, AI大模型数据标注员", "¥2980.00",
            listOf("大模型技术原理与最佳实践", "拥抱视觉人工智能——机器视觉")
        ),
        Certificate(
            "C03", "大数据工程技术人员认证", "推荐", "数字技术工程师", "大数据",
            "掌控海量数据，重塑核心洞察",
            "大数据工程技术人员是人社部等五部委最新发布并大力扶持的新型数字技术工程师认证。专注于数据架构设计、大规模分布式数据挖掘、SQL优化、多源日志分析平台以及高并发数据治理体系架构。",
            "中国电子学会 / 数字工程师技术审查委员会", "计算机相关专业本科或2年以上职教本科学历", "大数据开发人员, 数仓架构师, 数据治理技术员", "免费",
            listOf("数据库原理及其应用", "Go容器化微服务系统实战")
        )
    )

    val courses = listOf(
        Course("K01", "物联网基础知识", "物联网", "免费", false, 52, "李志永", "#0D47A1", "简洁易懂，从常识到应用全栈开发。常作为物联网开发敲门砖。",
            listOf("第1章：常识篇-认识智能物联网技术体系", "课时1：学习物联网基础知识（在线视频）", "第2章：巩固篇-物联网物理设备安装与网关连云", "课时2：物联网基础知识（视频录画）", "课时3：物联网基础", "第3章：提升篇-MQTT、CoAP等协议实践应用", "课时4：一文读懂物联网，开启万物互连新纪元")),
        Course("K02", "拥抱视觉人工智能——机器视觉", "人工智能", "免费", false, 32, "庄启成 / 李铭", "#006064", "系统剖析图像采集、特征算子提取以及目标物体高精度抓取流程。",
            listOf("第1章：工业相机成像指标", "第2章：OpenCV传统滤波与边缘检测算法", "第3章：端侧神经网络目标检测模型（YOLO）实操")),
        Course("K03", "大模型技术原理与最佳实践", "人工智能", "免费", false, 31, "游锦 / 李铭", "#311B92", "由浅入深讲解Transformer底层、提示词指令工程以及大语言全闭环调优。",
            listOf("第1章：从注意力机制看LLM", "第2章：大模型多轮微调语意工程（LoRA）", "第3章：工业级大模型多智能体路由配置")),
        Course("K04", "数据库原理及其应用", "大数据", "免费", false, 34, "梁文新", "#1B5E20", "全面讲授SQL精练、主从一致机制及分布式存储架构优化实战。",
            listOf("第1章：关系代数与结构化查询语句", "第2章：数据库锁、ACID特征与崩溃恢复", "第3章：NoSQL、Redis缓存在物联网中的综合实践")),
        Course("K05", "物联网设备安装与维护", "物联网", "¥10.00", true, 34, "钟德裕 / 李志永", "#E65100", "专治设备组网物理瓶颈、故障定位。内含大量实操工具解析。",
            listOf("第1章：传感器接线、电源抗干扰配置", "第2章：RS485、RS232工业串行总线排渣及多重阻抗匹配")),
        Course("K06", "Spring Cloud分布式微服务实务", "其它", "免费", false, 157, "梁文新", "#004D40", "学习微服务注册中心、负载均衡、配置同步、熔断降级等企业核心开发方案。",
            listOf("第1章：Nacos注册中心服务发现", "第2章：Feign微服务网络链及Ribbon负载均衡", "第3章：Sentinel热点流控与熔断降级架构")),
        Course("K07", "Go容器化微服务系统实战", "其它", "¥10.00", true, 89, "李志永 / 王拓", "#006064", "采用Go语言编写工业微服务底座，使用Docker、K8s构建端云自研容器群。",
            listOf("第1章：Go语言协程管道高并发调度", "第2章：Docker构建与轻量镜像分层优化", "第3章：K8s微服务多网配置及健康探针"))
    )

    val classes = listOf(
        ClassSeminar("CS01", "物联网全套学习班", "物联网", "¥100.00", 200, 56, "李志永", "2026-05-15 ~ 2026-08-15", "专为入行物联网打造的快速通关全套班。打通工信部认证与企业岗位能力闭环。涵盖微控制器、鸿蒙端侧、LoRa网关全链路。"),
        ClassSeminar("CS02", "2026物联网技术应用1班", "物联网", "¥1.00", 60, 4, "石老师 / 石武", "2026-04-10 ~ 2026-07-10", "适合准备参加职业技能大赛、技能认定考试的精品精进集训班级。"),
        ClassSeminar("CS03", "钟南山研修班", "其它", "免费", 100, 3, "王拓 / 陈雅", "2026-05-01 ~ 2026-10-01", "面向智慧康养、医学物联网特种设备的综合示范研修班。基础扎实，校企合作推荐。"),
        ClassSeminar("CS04", "单片机技术及应用测试班级", "物联网", "免费", 80, 5, "钟德裕", "2026-03-24 ~ 2026-06-24", "偏向硬件焊接、汇编与C51多传感器混连编程开发。"),
        ClassSeminar("CS05", "人工智能培训班", "人工智能", "免费", 150, 42, "李铭 / 庄启成", "2026-06-01 ~ 2026-09-01", "涵盖机器视觉与自然语言处理的核心讲堂，理论扎实，项目实战案例丰富。")
    )

    val broadcasts = listOf(
        LiveBroadcast("L01", "OpenHarmony 系统原理精讲与应用技术实战培训", "2026-04-29 14:45", "50分钟", "精彩回放", 328, "王水亮", "1.OpenHarmony 架构与组件定义.pdf"),
        LiveBroadcast("L02", "OpenHarmony 系统原理精讲与应用技术实战培训二", "2026-04-30 15:03", "120分钟", "精彩回放", 185, "王拓", "2.设备网连与南向驱动适配.pdf"),
        LiveBroadcast("L03", "精品课程直播讲解 1-3", "2026-04-30 16:28", "300分钟", "精彩回放", 412, "石老师", "3.云端平台数据可视化与控制指令下发.pdf"),
        LiveBroadcast("L04", "大模型数据标注与微调技术前沿分享", "2026-05-28 19:30", "90分钟", "未开始", 0, "李铭", "4.大语言模型调优方案说明.pdf")
    )
}
