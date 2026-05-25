package com.example.ui

import androidx.compose.animation.*
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.MainViewModel
import com.example.data.*
import com.example.ui.theme.*

// --- DETAIL SCREEN 1: COURSE DETAILS PAGE ---

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CourseDetailScreen(
    courseId: String,
    viewModel: MainViewModel,
    onBackClick: () -> Unit,
    onStartLesson: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val courses by viewModel.courses.collectAsState()
    val localProgress by viewModel.courseProgresses.collectAsState()
    
    val course = courses.find { it.id == courseId }
    val progress = localProgress[courseId]
    val isEnrolled = progress?.isEnrolled == true
    val isFavorited = progress?.isFavorited == true

    if (course == null) {
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            Text("抱歉，课程找不到了", color = Color.Gray)
        }
        return
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("培训课程详情", fontWeight = FontWeight.Bold, fontSize = 16.sp) },
                navigationIcon = {
                    IconButton(onClick = onBackClick, modifier = Modifier.testTag("course_back")) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "back")
                    }
                },
                actions = {
                    IconButton(
                        onClick = { viewModel.toggleCourseFavorite(course.id) },
                        modifier = Modifier.testTag("course_fav")
                    ) {
                        Icon(
                            imageVector = if (isFavorited) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                            contentDescription = "favorite",
                            tint = if (isFavorited) Color.Red else Color.DarkGray
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.White)
            )
        },
        bottomBar = {
            Surface(
                color = Color.White,
                tonalElevation = 6.dp,
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(14.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text(text = "课程售价", fontSize = 11.sp, color = Color.Gray)
                        Text(
                            text = course.price,
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Black,
                            color = if (course.isPaid) Pink40 else Color(0xFF2E7D32)
                        )
                    }

                    Button(
                        onClick = {
                            if (!isEnrolled) {
                                viewModel.enrollInCourse(course.id)
                            }
                            onStartLesson(course.id)
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = YuanDaBlue),
                        shape = RoundedCornerShape(8.dp),
                        modifier = Modifier
                            .width(180.dp)
                            .height(48.dp)
                            .testTag("course_primary_action")
                    ) {
                        Text(
                            text = if (isEnrolled) "继续研读教程" else "报名加入研修",
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                    }
                }
            }
        },
        modifier = modifier
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .background(YuanDaLightBg)
                .verticalScroll(rememberScrollState())
        ) {
            // Course Header info card
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(140.dp)
                    .background(
                        Brush.verticalGradient(
                            colors = listOf(
                                Color(android.graphics.Color.parseColor(course.avatarColorHex)),
                                YuanDaNavy
                            )
                        )
                    )
                    .padding(16.dp),
                contentAlignment = Alignment.BottomStart
            ) {
                Column {
                    Surface(color = Color.White.copy(alpha = 0.2f), shape = RoundedCornerShape(4.dp)) {
                        Text(
                            text = "精选微课-领域: " + course.field,
                            color = Color.White,
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                        )
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = course.title,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Black,
                        color = Color.White,
                        maxLines = 2
                    )
                }
            }

            // Instructor and Summary Card
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(text = "【课程提要简介】", fontSize = 14.sp, fontWeight = FontWeight.Bold, color = YuanDaNavy)
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = course.summary,
                        fontSize = 12.sp,
                        lineHeight = 18.sp,
                        color = Color.DarkGray
                    )

                    Spacer(modifier = Modifier.height(12.dp))
                    Divider(color = Color.LightGray.copy(alpha = 0.4f))
                    Spacer(modifier = Modifier.height(12.dp))

                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(
                            modifier = Modifier
                                .size(36.dp)
                                .clip(CircleShape)
                                .background(YuanDaCyan),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(text = course.lecturer.take(1), color = Color.White, fontWeight = FontWeight.Bold)
                        }
                        Spacer(modifier = Modifier.width(10.dp))
                        Column {
                            Text(text = "授课导师: ${course.lecturer}", fontSize = 13.sp, fontWeight = FontWeight.Bold, color = YuanDaNavy)
                            Text(text = "远大才华金牌双师认证讲师", fontSize = 10.sp, color = Color.Gray)
                        }
                    }
                }
            }

            // Course Syllabus / Chapters List
            Text(
                text = "系统化研修教学大纲",
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold,
                color = YuanDaNavy,
                modifier = Modifier.padding(start = 16.dp, end = 16.dp, top = 4.dp, bottom = 8.dp)
            )

            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = 16.dp, end = 16.dp, bottom = 32.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White)
            ) {
                Column(modifier = Modifier.padding(12.dp)) {
                    course.chapters.forEachIndexed { index, chapter ->
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable {
                                    if (!isEnrolled) {
                                        viewModel.enrollInCourse(course.id)
                                    }
                                    onStartLesson(course.id)
                                }
                                .padding(vertical = 12.dp, horizontal = 4.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                imageVector = if (chapter.startsWith("课时")) Icons.Default.PlayCircleOutline else Icons.Default.MenuBook,
                                contentDescription = "",
                                tint = if (chapter.startsWith("课时")) YuanDaCyan else YuanDaBlue,
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(modifier = Modifier.width(10.dp))
                            Text(
                                text = chapter,
                                fontSize = 12.sp,
                                fontWeight = if (chapter.startsWith("课时")) FontWeight.Normal else FontWeight.Bold,
                                color = if (chapter.startsWith("课时")) Color.DarkGray else YuanDaNavy,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                                modifier = Modifier.weight(1f)
                            )
                        }
                        if (index < course.chapters.size - 1) {
                            Divider(color = Color.LightGray.copy(alpha = 0.3f))
                        }
                    }
                }
            }
        }
    }
}

// --- DETAIL SCREEN 2: SIMULATED VIDEO CONTENT PLAYER ---

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun VideoPlayerScreen(
    courseId: String,
    viewModel: MainViewModel,
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val courses by viewModel.courses.collectAsState()
    val localProgress by viewModel.courseProgresses.collectAsState()
    
    val course = courses.find { it.id == courseId }
    val progress = localProgress[courseId]
    var savedNotes by remember(courseId) { mutableStateOf(progress?.userNotes ?: "") }
    var subTabState by remember { mutableStateOf(0) } // 0 = 目录提纲, 1 = 研修随笔, 2 = AI解答

    if (course == null) {
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            Text("抱歉，课程找不到了", color = Color.Gray)
        }
        return
    }

    val progressVal = progress?.progressPercent ?: 0f

     // Save notes helper
    val saveNotesHelper = {
        viewModel.saveCourseNotes(course.id, savedNotes)
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(course.title, maxLines = 1, overflow = TextOverflow.Ellipsis, fontSize = 14.sp, fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = {
                        saveNotesHelper()
                        onBackClick()
                    }, modifier = Modifier.testTag("player_back")) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "back")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.White)
            )
        },
        modifier = modifier
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .background(YuanDaLightBg)
        ) {
            // Animated visual video display screen
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(200.dp)
                    .background(Color.Black)
                    .padding(16.dp),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Box(
                        modifier = Modifier
                            .size(56.dp)
                            .clip(CircleShape)
                            .background(YuanDaBlue.copy(alpha = 0.8f))
                            .clickable {
                                // Increment lesson progress simulation
                                viewModel.incrementCourseProgress(course.id, 25f)
                            },
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.PlayArrow,
                            contentDescription = "play",
                            tint = Color.White,
                            modifier = Modifier.size(36.dp)
                        )
                    }
                    Spacer(modifier = Modifier.height(12.dp))
                    Text(
                        text = "正在播放：《课时一 · 开启万物互连新纪元》",
                        color = Color.White,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "点击播放键模拟听课（自学进度: ${progressVal.toInt()}%，听完累积学时）",
                        color = Color.White.copy(alpha = 0.6f),
                        fontSize = 10.sp,
                        modifier = Modifier.padding(top = 4.dp)
                    )
                }
            }

            // Tabs inside Player view
            TabRow(selectedTabIndex = subTabState, containerColor = Color.White, contentColor = YuanDaBlue) {
                Tab(selected = subTabState == 0, onClick = { subTabState = 0 }, text = { Text("辅导提纲", fontSize = 12.sp, fontWeight = FontWeight.Bold) }, modifier = Modifier.minimumInteractiveComponentSize())
                Tab(selected = subTabState == 1, onClick = { subTabState = 1 }, text = { Text("面授笔记", fontSize = 12.sp, fontWeight = FontWeight.Bold) }, modifier = Modifier.minimumInteractiveComponentSize())
                Tab(selected = subTabState == 2, onClick = { subTabState = 2 }, text = { Text("考纲AI提问", fontSize = 12.sp, fontWeight = FontWeight.Bold) }, modifier = Modifier.minimumInteractiveComponentSize())
            }

            when (subTabState) {
                0 -> {
                    // Syllabus
                    LazyColumn(modifier = Modifier.weight(1f).padding(16.dp)) {
                        items(course.chapters) { chap ->
                            Card(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 4.dp),
                                colors = CardDefaults.cardColors(containerColor = Color.White)
                            ) {
                                Row(
                                    modifier = Modifier
                                        .clickable { viewModel.incrementCourseProgress(course.id, 25f) }
                                        .padding(14.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Icon(Icons.Default.MenuBook, contentDescription = "", tint = YuanDaBlue, modifier = Modifier.size(16.dp))
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Text(text = chap, fontSize = 12.sp, color = YuanDaNavy)
                                }
                            }
                        }
                    }
                }
                1 -> {
                    // Quick notepad with Save trigger
                    Column(modifier = Modifier.weight(1f).padding(16.dp)) {
                        Text(text = "随堂电子研修笔记本", fontSize = 13.sp, fontWeight = FontWeight.Bold, color = YuanDaNavy)
                        Spacer(modifier = Modifier.height(6.dp))
                        OutlinedTextField(
                            value = savedNotes,
                            onValueChange = { savedNotes = it },
                            placeholder = { Text("写下你的面授笔记或课堂小结...", fontSize = 12.sp) },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(160.dp)
                                .testTag("player_notes_field")
                                .minimumInteractiveComponentSize(),
                            shape = RoundedCornerShape(12.dp)
                        )

                        Spacer(modifier = Modifier.height(12.dp))
                        Button(
                            onClick = {
                                saveNotesHelper()
                            },
                            colors = ButtonDefaults.buttonColors(containerColor = YuanDaBlue),
                            shape = RoundedCornerShape(8.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(44.dp)
                                .testTag("player_notes_save")
                        ) {
                            Text("储存到学业空间", color = Color.White, fontWeight = FontWeight.Bold)
                        }
                    }
                }
                2 -> {
                    // AI Quick chat widget mapping automatically to current syllabus point
                    Column(
                        modifier = Modifier
                            .weight(1f)
                            .padding(16.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        Icon(Icons.Default.SupportAgent, contentDescription = "", tint = YuanDaCyan, modifier = Modifier.size(56.dp))
                        Text(
                            text = "遇到课后重点瓶颈？",
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Bold,
                            color = YuanDaNavy,
                            modifier = Modifier.padding(top = 10.dp)
                        )
                        Text(
                            text = "你可以随时在 AI 导师面板询问关于【${course.title}】的历年考纲。系统会自动调入考点，进行量身辅导。",
                            fontSize = 11.sp,
                            color = Color.Gray,
                            textAlign = TextAlign.Center,
                            modifier = Modifier.padding(start = 12.dp, end = 12.dp, top = 4.dp)
                        )
                    }
                }
            }
        }
    }
}

// --- DETAIL SCREEN 3: CERTIFICATED SPEC SHEET PAGE ---

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CertDetailScreen(
    certId: String,
    viewModel: MainViewModel,
    onBackClick: () -> Unit,
    onLinkCourseClick: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val certificates by viewModel.certificates.collectAsState()
    val cert = certificates.find { it.id == certId }

    if (cert == null) {
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            Text("抱歉，技能证书信息未找到", color = Color.Gray)
        }
        return
    }

    var selectedSubTab by remember { mutableStateOf(0) } // 0 = 证书简章, 1 = 考纲指南

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("国家职业学业能力认证简章", fontWeight = FontWeight.Bold, fontSize = 15.sp) },
                navigationIcon = {
                    IconButton(onClick = onBackClick, modifier = Modifier.testTag("cert_back")) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "back")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.White)
            )
        },
        bottomBar = {
            Surface(
                color = Color.White,
                tonalElevation = 6.dp,
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(14.dp)
                ) {
                    Button(
                        onClick = { /* Simple registration action mockup */ },
                        colors = ButtonDefaults.buttonColors(containerColor = YuanDaBlue),
                        shape = RoundedCornerShape(8.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(48.dp)
                            .testTag("cert_register_action")
                    ) {
                        Text("立即注册该认证学期", fontWeight = FontWeight.Bold, color = Color.White)
                    }
                }
            }
        },
        modifier = modifier
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .background(YuanDaLightBg)
        ) {
            // Visual Certificate Badge Headers
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        Brush.verticalGradient(
                            colors = listOf(YuanDaNavy, Color(0xFF0F172A))
                        )
                    )
                    .padding(20.dp),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Icon(Icons.Default.WorkspacePremium, contentDescription = "", tint = YuanDaCyan, modifier = Modifier.size(54.dp))
                    Spacer(modifier = Modifier.height(10.dp))
                    Text(
                        text = cert.title,
                        color = Color.White,
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Black,
                        textAlign = TextAlign.Center
                    )
                    Text(
                        text = "主考机关: " + cert.authority + " | 单门辅导: " + cert.fee,
                        color = Color.White.copy(alpha = 0.7f),
                        fontSize = 11.sp,
                        modifier = Modifier.padding(top = 4.dp)
                    )
                }
            }

            // Sub tabs for spec sheet
            TabRow(selectedTabIndex = selectedSubTab, containerColor = Color.White, contentColor = YuanDaBlue) {
                Tab(selected = selectedSubTab == 0, onClick = { selectedSubTab = 0 }, text = { Text("简章详情", fontSize = 12.sp, fontWeight = FontWeight.Bold) }, modifier = Modifier.minimumInteractiveComponentSize())
                Tab(selected = selectedSubTab == 1, onClick = { selectedSubTab = 1 }, text = { Text("考纲条件", fontSize = 12.sp, fontWeight = FontWeight.Bold) }, modifier = Modifier.minimumInteractiveComponentSize())
            }

            when (selectedSubTab) {
                0 -> {
                    // Syllabus and description
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .verticalScroll(rememberScrollState())
                            .padding(16.dp)
                    ) {
                        Card(
                            modifier = Modifier.fillMaxWidth(),
                            colors = CardDefaults.cardColors(containerColor = Color.White)
                        ) {
                            Column(modifier = Modifier.padding(14.dp)) {
                                Text(text = "【证书宣传寄语】", fontSize = 13.sp, fontWeight = FontWeight.Bold, color = YuanDaNavy)
                                Text(text = cert.sSlogan, fontSize = 12.sp, color = YuanDaCyan, modifier = Modifier.padding(top = 4.dp))
                                Spacer(modifier = Modifier.height(10.dp))
                                Text(text = cert.sloganDetail, fontSize = 12.sp, color = Color.DarkGray, lineHeight = 18.sp)
                            }
                        }

                        Spacer(modifier = Modifier.height(16.dp))

                        // Involved Courses link buttons (No dead end)
                        Text(text = "推荐关联辅导研修课程（点击跳转）", fontSize = 13.sp, fontWeight = FontWeight.Bold, color = YuanDaNavy, modifier = Modifier.padding(bottom = 6.dp))
                        
                        cert.coursesInvolved.forEach { courseTitle ->
                            Card(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 4.dp)
                                    .clickable {
                                        val matchedId = MockDataProvider.courses.find { it.title == courseTitle }?.id ?: "none"
                                        if (matchedId != "none") onLinkCourseClick(matchedId)
                                    },
                                colors = CardDefaults.cardColors(containerColor = Color.White)
                            ) {
                                Row(
                                    modifier = Modifier.padding(12.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        Icon(Icons.Default.Link, contentDescription = "", tint = YuanDaCyan, modifier = Modifier.size(16.dp))
                                        Spacer(modifier = Modifier.width(8.dp))
                                        Text(text = courseTitle, fontSize = 12.sp, fontWeight = FontWeight.Bold, color = YuanDaNavy)
                                    }

                                    Text(text = "看考纲课件 →", fontSize = 10.sp, color = YuanDaCyan)
                                }
                            }
                        }
                    }
                }
                1 -> {
                    // Application condition rules (suitable audience)
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .verticalScroll(rememberScrollState())
                            .padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Card(colors = CardDefaults.cardColors(containerColor = Color.White), modifier = Modifier.fillMaxWidth()) {
                            Column(modifier = Modifier.padding(14.dp)) {
                                Text(text = "【报考基本要求】", fontWeight = FontWeight.Bold, color = YuanDaNavy, fontSize = 13.sp)
                                Text(text = cert.condition, fontSize = 12.sp, color = Color.DarkGray, modifier = Modifier.padding(top = 4.dp))
                            }
                        }

                        Card(colors = CardDefaults.cardColors(containerColor = Color.White), modifier = Modifier.fillMaxWidth()) {
                            Column(modifier = Modifier.padding(14.dp)) {
                                Text(text = "【推荐适合人群】", fontWeight = FontWeight.Bold, color = YuanDaNavy, fontSize = 13.sp)
                                Text(text = cert.suitableFor, fontSize = 12.sp, color = Color.DarkGray, modifier = Modifier.padding(top = 4.dp))
                            }
                        }

                        Card(colors = CardDefaults.cardColors(containerColor = Color.White), modifier = Modifier.fillMaxWidth()) {
                            Column(modifier = Modifier.padding(14.dp)) {
                                Text(text = "【统一测评安排】", fontWeight = FontWeight.Bold, color = YuanDaNavy, fontSize = 13.sp)
                                Text(text = cert.examTime, fontSize = 12.sp, color = Color.DarkGray, modifier = Modifier.padding(top = 4.dp))
                            }
                        }
                    }
                }
            }
        }
    }
}

// --- DETAIL SCREEN 4: VIRTUAL LIVE BROADCAST CLASSROOM ROOM ---

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LiveBroadcastRoomScreen(
    liveId: String,
    viewModel: MainViewModel,
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val live = viewModel.liveBroadcasts.find { it.id == liveId }
    if (live == null) {
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            Text("抱歉，直播课堂无法访问", color = Color.Gray)
        }
        return
    }

    var chatText by remember { mutableStateOf("") }
    val mockChats = remember {
        mutableStateListOf(
            Pair("助教老师", "欢迎各位新大陆合作高校学员进入，本次直播重点是Harmony南向适配。"),
            Pair("陈亮 (物联网学员)", "老师，工信部的OFCA证书这次新大陆全包吗？"),
            Pair("谢丽 (教师)", "听说这次有实战开发，能提供具体的工程包吗？"),
            Pair("王老师", "是的，课程结束后教案和物联拓扑包会在课件处供下载。")
        )
    }

    var isRaisedHand by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(live.title, maxLines = 1, overflow = TextOverflow.Ellipsis, fontSize = 13.sp, fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = onBackClick, modifier = Modifier.testTag("live_back")) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "back")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.White)
            )
        },
        modifier = modifier
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .background(YuanDaLightBg)
        ) {
            // Simulated Screen Share window block (matched to pdf live room figure)
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(210.dp)
                    .background(Color(0xFF1E293B)),
                contentAlignment = Alignment.Center
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier.padding(16.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(130.dp)
                            .clip(RoundedCornerShape(8.dp))
                            .background(Color(0xFF334155))
                            .border(BorderStroke(2.dp, YuanDaCyan)),
                        contentAlignment = Alignment.Center
                    ) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Icon(Icons.Default.Tv, contentDescription = "", tint = Color.White, modifier = Modifier.size(36.dp))
                            Text(
                                text = "正在观摩课案投屏讲演栏目：《${live.documentTitle}》",
                                color = Color.White,
                                fontSize = 10.sp,
                                modifier = Modifier.padding(top = 4.dp),
                                textAlign = TextAlign.Center
                            )
                        }
                    }

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 8.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(text = "讲师：${live.lecturer}（线上授课中）", fontSize = 10.sp, color = Color.White)
                        
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(
                                text = if (isRaisedHand) "✋ 正在举手连麦申请" else "举手发言",
                                fontSize = 10.sp,
                                color = if (isRaisedHand) YuanDaCyan else Color.White,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier
                                    .clickable { isRaisedHand = !isRaisedHand }
                                    .padding(horizontal = 6.dp, vertical = 2.dp)
                            )
                        }
                    }
                }
            }

            // Chat area Section
            Text(
                text = "随堂教研讨论专区",
                fontSize = 12.sp,
                fontWeight = FontWeight.Bold,
                color = YuanDaNavy,
                modifier = Modifier.padding(12.dp)
            )

            LazyColumn(
                modifier = Modifier
                    .weight(1f)
                    .padding(horizontal = 12.dp)
                    .fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                items(mockChats) { (name, text) ->
                    Card(
                        colors = CardDefaults.cardColors(
                            containerColor = if (name.contains("老师")) Color(0xFFF1F8E9) else Color.White
                        ),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(modifier = Modifier.padding(8.dp)) {
                            Text(
                                text = name,
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold,
                                color = if (name.contains("老师")) Color(0xFF2E7D32) else YuanDaBlue
                            )
                            Text(text = text, fontSize = 11.sp, color = Color.Black, modifier = Modifier.padding(top = 2.dp))
                        }
                    }
                }
            }

            // Input chatting bar
            Surface(
                color = Color.White,
                tonalElevation = 4.dp,
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    OutlinedTextField(
                        value = chatText,
                        onValueChange = { chatText = it },
                        placeholder = { Text("参与课堂讨论，说两句...", fontSize = 12.sp) },
                        modifier = Modifier
                            .weight(1f)
                            .testTag("classroom_chat_input")
                            .minimumInteractiveComponentSize(),
                        singleLine = true,
                        shape = RoundedCornerShape(12.dp)
                    )

                    Spacer(modifier = Modifier.width(6.dp))

                    Button(
                        onClick = {
                            if (chatText.isNotBlank()) {
                                mockChats.add(Pair("学员_${(10..99).random()}", chatText))
                                chatText = ""
                            }
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = YuanDaBlue),
                        shape = RoundedCornerShape(8.dp),
                        modifier = Modifier.testTag("classroom_send")
                    ) {
                        Text("发送", fontSize = 12.sp, color = Color.White)
                    }
                }
            }
        }
    }
}
