package com.example.ui

import androidx.compose.animation.*
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.*
import androidx.compose.foundation.lazy.grid.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.MainViewModel
import com.example.data.*
import com.example.ui.theme.*
import kotlinx.coroutines.launch
import kotlin.math.roundToInt

// --- SHARED UI DESIGN COMPONENTS ---

@Composable
fun SectionHeader(
    title: String,
    modifier: Modifier = Modifier,
    trailingText: String = "查看更多 →",
    onTrailingClick: () -> Unit = {}
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = 12.dp, horizontal = 16.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = title,
            style = MaterialTheme.typography.titleMedium.copy(
                fontWeight = FontWeight.Bold,
                color = YuanDaNavy,
                fontSize = 18.sp
            )
        )
        Text(
            text = trailingText,
            style = MaterialTheme.typography.bodySmall.copy(
                color = YuanDaCyan,
                fontWeight = FontWeight.Medium
            ),
            modifier = Modifier
                .minimumInteractiveComponentSize()
                .clickable { onTrailingClick() }
                .padding(4.dp)
        )
    }
}

@Composable
fun GradientBannerWheel(onActionClick: () -> Unit) {
    var activePage by remember { mutableStateOf(0) }
    val banners = listOf(
        Pair("远大才华平台正式上线！", "基于产教融合、技能赋能理念打造的职业技能一站式配套。"),
        Pair("开源鸿蒙OFCA专家特训中", "联手国家工信部教考中心，直通万物互连新纪元！"),
        Pair("人工智能训练师专项课", "人社部认证，含金量十足，高校专属补贴方案上线。")
    )

    LaunchedEffect(Unit) {
        while (true) {
            kotlinx.coroutines.delay(5000)
            activePage = (activePage + 1) % banners.size
        }
    }

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(150.dp)
            .padding(horizontal = 16.dp, vertical = 8.dp)
            .clip(RoundedCornerShape(16.dp))
            .background(
                Brush.linearGradient(
                    colors = listOf(YuanDaBlue, Color(0xFF1E88E5), YuanDaCyan)
                )
            )
            .clickable { onActionClick() }
            .padding(16.dp),
        contentAlignment = Alignment.BottomStart
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(
                    color = Color.White.copy(alpha = 0.2f),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Text(
                        text = "公告推荐",
                        fontSize = 11.sp,
                        color = Color.White,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp),
                        fontWeight = FontWeight.Bold
                    )
                }

                // Page indicator Dots
                Row {
                    banners.indices.forEach { idx ->
                        Box(
                            modifier = Modifier
                                .padding(2.dp)
                                .size(if (idx == activePage) 8.dp else 6.dp)
                                .clip(CircleShape)
                                .background(if (idx == activePage) Color.White else Color.White.copy(alpha = 0.4f))
                        )
                    }
                }
            }

            Column(modifier = Modifier.weight(1f).padding(top = 12.dp)) {
                Text(
                    text = banners[activePage].first,
                    style = MaterialTheme.typography.titleMedium.copy(
                        color = Color.White,
                        fontWeight = FontWeight.Bold,
                        fontSize = 16.sp
                    ),
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = banners[activePage].second,
                    style = MaterialTheme.typography.bodySmall.copy(
                        color = Color.White.copy(alpha = 0.9f),
                        fontSize = 12.sp
                    ),
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }
    }
}

// --- SCREEN 1: LOGIN & ENROLL REGISTER ---

@Composable
fun LoginScreen(
    viewModel: MainViewModel,
    onLoginSuccess: () -> Unit,
    modifier: Modifier = Modifier
) {
    var phoneNumber by remember { mutableStateOf("") }
    var nickname by remember { mutableStateOf("") }
    var isRegisterMode by remember { mutableStateOf(false) }
    var password by remember { mutableStateOf("") }
    val focusManager = LocalFocusManager.current

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(YuanDaLightBg, Color(0xFFE3F2FD), Color.White)
                )
            )
            .imePadding()
            .verticalScroll(rememberScrollState()),
        contentAlignment = Alignment.Center
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            // Newland Brand header block
            Spacer(modifier = Modifier.height(24.dp))
            Surface(
                modifier = Modifier
                    .size(80.dp)
                    .clip(CircleShape),
                color = YuanDaBlue,
                tonalElevation = 6.dp
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        imageVector = Icons.Default.School,
                        contentDescription = "Logo",
                        tint = Color.White,
                        modifier = Modifier.size(44.dp)
                    )
                }
            }
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                text = "远大才华",
                style = MaterialTheme.typography.headlineMedium.copy(
                    fontWeight = FontWeight.ExtraBold,
                    color = YuanDaBlue,
                    fontSize = 28.sp
                )
            )
            Text(
                text = "职业技能培训与认证 · 一站式服务平台",
                style = MaterialTheme.typography.bodyMedium.copy(
                    color = Color.Gray,
                    fontSize = 14.sp
                ),
                modifier = Modifier.padding(top = 4.dp)
            )

            Spacer(modifier = Modifier.height(36.dp))

            // Credentials Card
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
            ) {
                Column(
                    modifier = Modifier.padding(20.dp)
                ) {
                    Text(
                        text = if (isRegisterMode) "新学员注册" else "手机号密码登录",
                        style = MaterialTheme.typography.titleMedium.copy(
                            fontWeight = FontWeight.Bold,
                            color = YuanDaNavy
                        )
                    )
                    Spacer(modifier = Modifier.height(16.dp))

                    // Phone text field
                    OutlinedTextField(
                        value = phoneNumber,
                        onValueChange = { if (it.length <= 11) phoneNumber = it },
                        label = { Text("请输入手机号码") },
                        leadingIcon = { Icon(Icons.Default.Phone, contentDescription = "phone") },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("username_input")
                            .minimumInteractiveComponentSize(),
                        singleLine = true,
                        shape = RoundedCornerShape(12.dp)
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    if (isRegisterMode) {
                        // User Nickname text field
                        OutlinedTextField(
                            value = nickname,
                            onValueChange = { nickname = it },
                            label = { Text("学员真实姓名") },
                            leadingIcon = { Icon(Icons.Default.Person, contentDescription = "person") },
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("nickname_input")
                                .minimumInteractiveComponentSize(),
                            singleLine = true,
                            shape = RoundedCornerShape(12.dp)
                        )
                        Spacer(modifier = Modifier.height(12.dp))
                    }

                    // Password text field
                    OutlinedTextField(
                        value = password,
                        onValueChange = { password = it },
                        label = { Text("请输入登录密码") },
                        leadingIcon = { Icon(Icons.Default.Lock, contentDescription = "lock") },
                        visualTransformation = PasswordVisualTransformation(),
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("password_input")
                            .minimumInteractiveComponentSize(),
                        singleLine = true,
                        shape = RoundedCornerShape(12.dp)
                    )

                    Spacer(modifier = Modifier.height(24.dp))

                    // Submit Button
                    Button(
                        onClick = {
                            focusManager.clearFocus()
                            if (phoneNumber.isNotEmpty() && password.length >= 4) {
                                val resolvedNick = if (nickname.isEmpty()) "学员_${phoneNumber.takeLast(4)}" else nickname
                                if (isRegisterMode) {
                                    viewModel.register(phoneNumber, resolvedNick)
                                } else {
                                    viewModel.login(phoneNumber, resolvedNick)
                                }
                                onLoginSuccess()
                            }
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = YuanDaBlue),
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(50.dp)
                            .testTag("login_button")
                    ) {
                        Text(
                            text = if (isRegisterMode) "立即注册并登录" else "立即登录",
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    // Toggle Register mode button
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.Center
                    ) {
                        Text(
                            text = if (isRegisterMode) "已有账号？" else "还没有远大才华账号？",
                            style = MaterialTheme.typography.bodySmall.copy(color = Color.Gray)
                        )
                        Text(
                            text = if (isRegisterMode) "选择登录" else "快速注册学员",
                            style = MaterialTheme.typography.bodySmall.copy(
                                color = YuanDaCyan,
                                fontWeight = FontWeight.Bold
                            ),
                            modifier = Modifier
                                .clickable { isRegisterMode = !isRegisterMode }
                                .padding(horizontal = 4.dp)
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(36.dp))
            // Customer service / Hotline footer
            Text(
                text = "学有所成 · 查证通达 · 新大陆合作科研示范",
                fontSize = 12.sp,
                color = Color.Gray.copy(alpha = 0.8f)
            )
            Text(
                text = "咨询服务热线: 400-860-0591",
                fontSize = 12.sp,
                color = YuanDaBlue,
                fontWeight = FontWeight.Medium,
                modifier = Modifier.padding(top = 4.dp)
            )
        }
    }
}

// --- SCREEN 2: HOME TAB (首页) ---

@Composable
fun HomeScreenTab(
    viewModel: MainViewModel,
    onMenuClick: (String) -> Unit,
    onCourseClick: (String) -> Unit,
    onCertClick: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val certificates by viewModel.certificates.collectAsState()
    val courses by viewModel.courses.collectAsState()

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(YuanDaLightBg)
    ) {
        // App top header
        item {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 12.dp, horizontal = 16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = Icons.Default.VerifiedUser,
                    contentDescription = "Newland Emblem",
                    tint = YuanDaBlue,
                    modifier = Modifier.size(28.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "远大才华教育平台",
                    style = MaterialTheme.typography.titleLarge.copy(
                        color = YuanDaBlue,
                        fontWeight = FontWeight.Black,
                        fontSize = 20.sp
                    )
                )
            }
        }

        // Banners
        item {
            GradientBannerWheel(onActionClick = { onMenuClick("course") })
        }

        // Quick Grid Menus (Matched to pdf navigation portal)
        item {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 16.dp, horizontal = 8.dp),
                    horizontalArrangement = Arrangement.SpaceAround
                ) {
                    val menuItems = listOf(
                        Triple("职业认证", Icons.Default.WorkspacePremium, "cert"),
                        Triple("课程学习", Icons.Default.MenuBook, "course"),
                        Triple("班级研修", Icons.Default.Groups, "class"),
                        Triple("证书查询", Icons.Default.Search, "lookup")
                    )
                    menuItems.forEach { (title, icon, action) ->
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            modifier = Modifier
                                .clickable { onMenuClick(action) }
                                .padding(8.dp)
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(48.dp)
                                    .clip(CircleShape)
                                    .background(YuanDaLightBg),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = icon,
                                    contentDescription = title,
                                    tint = YuanDaBlue,
                                    modifier = Modifier.size(24.dp)
                                )
                            }
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                text = title,
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color.DarkGray
                            )
                        }
                    }
                }
            }
        }

        // Hot certificates Section
        item {
            SectionHeader(title = "热门技能测评证书", onTrailingClick = { onMenuClick("cert") })
            LazyRow(
                modifier = Modifier.fillMaxWidth(),
                contentPadding = PaddingValues(horizontal = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(certificates) { cert ->
                    CertificateRowCard(cert = cert, onClick = { onCertClick(cert.id) })
                }
            }
        }

        // Courses Recommendation Section
        item {
            SectionHeader(title = "名校精选好课推荐", onTrailingClick = { onMenuClick("course") })
        }

        items(courses.take(4)) { course ->
            CourseVerticalCard(course = course, onClick = { onCourseClick(course.id) })
        }

        // Training Announcements Section
        item {
            SectionHeader(title = "最新面授及通明开班公告", onTrailingClick = { onMenuClick("lookup") })
        }

        items(viewModel.announcements.take(3)) { announc ->
            AnnouncementHomeCard(announc = announc, onActionClick = { onMenuClick("lookup") })
        }

        // News Section
        item {
            SectionHeader(title = "职教行业新动向与政策新闻", onTrailingClick = { onMenuClick("lookup") })
        }

        items(viewModel.newsList.take(2)) { news ->
            NewsHomeCard(news = news, onActionClick = { onMenuClick("lookup") })
        }

        item {
            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}

@Composable
fun CertificateRowCard(
    cert: Certificate,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .width(260.dp)
            .height(160.dp)
            .clickable { onClick() }
            .testTag("cert_card_${cert.id}"),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        shape = RoundedCornerShape(12.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(14.dp),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Column {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Surface(
                        color = YuanDaBlue,
                        shape = RoundedCornerShape(4.dp)
                    ) {
                        Text(
                            text = cert.field,
                            fontSize = 10.sp,
                            color = Color.White,
                            modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp),
                            fontWeight = FontWeight.Bold
                        )
                    }

                    Text(
                        text = cert.badgeLabel,
                        fontSize = 10.sp,
                        color = Color.Red,
                        fontWeight = FontWeight.Bold
                    )
                }
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = cert.title,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold,
                    color = YuanDaNavy,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
            }

            Column {
                Divider(color = Color.LightGray.copy(alpha = 0.5f))
                Spacer(modifier = Modifier.height(6.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = cert.type,
                        fontSize = 11.sp,
                        color = Color.Gray,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        modifier = Modifier.weight(1f)
                    )
                    Text(
                        text = "查看详情",
                        fontSize = 11.sp,
                        color = YuanDaCyan,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}

@Composable
fun CourseVerticalCard(
    course: Course,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 6.dp)
            .clickable { onClick() }
            .testTag("course_card_${course.id}"),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
        shape = RoundedCornerShape(12.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Simulated Course Cover thumbnail
            Box(
                modifier = Modifier
                    .size(70.dp)
                    .clip(RoundedCornerShape(8.dp))
                    .background(Color(android.graphics.Color.parseColor(course.avatarColorHex))),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = course.field.take(1),
                    color = Color.White,
                    fontWeight = FontWeight.Bold,
                    fontSize = 24.sp
                )
            }

            Spacer(modifier = Modifier.width(12.dp))

            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = course.title,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold,
                    color = YuanDaNavy,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )

                Text(
                    text = "主讲：${course.lecturer} | 领域: ${course.field}",
                    fontSize = 11.sp,
                    color = Color.Gray,
                    modifier = Modifier.padding(top = 4.dp)
                )

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 6.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = if (course.isPaid) "付费微课" else "免费课程",
                        fontSize = 11.sp,
                        color = if (course.isPaid) Pink40 else Color(0xFF2E7D32),
                        fontWeight = FontWeight.Bold
                    )

                    Surface(
                        color = YuanDaLightBg,
                        shape = RoundedCornerShape(4.dp)
                    ) {
                        Text(
                            text = "已报名: ${course.learnerCount}人",
                            fontSize = 10.sp,
                            color = Color.DarkGray,
                            modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun AnnouncementHomeCard(
    announc: TrainingAnnouncement,
    onActionClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 4.dp)
            .clickable { onActionClick() },
        colors = CardDefaults.cardColors(containerColor = Color.White),
        shape = RoundedCornerShape(8.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = Icons.Default.Campaign,
                contentDescription = "bell",
                tint = YuanDaCyan,
                modifier = Modifier.size(24.dp)
            )
            Spacer(modifier = Modifier.width(12.dp))
            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = announc.title,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = Color.Black,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = "开班：${announc.publishDate} | 地点：${announc.location} （${announc.method}）",
                    fontSize = 11.sp,
                    color = Color.Gray
                )
            }
        }
    }
}

@Composable
fun NewsHomeCard(
    news: NewsInfo,
    onActionClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 4.dp)
            .clickable { onActionClick() },
        colors = CardDefaults.cardColors(containerColor = Color.White),
        shape = RoundedCornerShape(8.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = "[${news.source}] ${news.title}",
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Bold,
                    color = YuanDaNavy,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier.weight(1f)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Surface(
                    color = Color(0xFFF1F8E9),
                    shape = RoundedCornerShape(4.dp)
                ) {
                    Text(
                        text = news.category,
                        fontSize = 9.sp,
                        color = Color(0xFF558B2F),
                        modifier = Modifier.padding(horizontal = 4.dp, vertical = 1.dp)
                    )
                }
            }
            Text(
                text = news.text,
                fontSize = 11.sp,
                color = Color.Gray,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
                lineHeight = 15.sp,
                modifier = Modifier.padding(top = 4.dp)
            )
        }
    }
}

// --- SCREEN 3: COURSES & CERTS LIST TAB ---

@Composable
fun CoursesCertsTab(
    viewModel: MainViewModel,
    onCourseClick: (String) -> Unit,
    onCertClick: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    var searchQuery by remember { mutableStateOf("") }
    val selectedFilter = remember { mutableStateOf("全部") } // 全部, 物联网, 人工智能, 大数据
    val certificates by viewModel.certificates.collectAsState()
    val courses by viewModel.courses.collectAsState()

    val filteredCerts = certificates.filter {
        (selectedFilter.value == "全部" || it.field == selectedFilter.value) &&
                (searchQuery.trim().isEmpty() || it.title.contains(searchQuery, ignoreCase = true))
    }

    val filteredCourses = courses.filter {
        (selectedFilter.value == "全部" || it.field == selectedFilter.value) &&
                (searchQuery.trim().isEmpty() || it.title.contains(searchQuery, ignoreCase = true))
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(YuanDaLightBg)
    ) {
        // Upper search bar block
        Surface(
            color = Color.White,
            tonalElevation = 1.dp,
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = "职业技能认证学习体系",
                    style = MaterialTheme.typography.titleMedium.copy(
                        fontWeight = FontWeight.Bold,
                        color = YuanDaBlue
                    )
                )
                Spacer(modifier = Modifier.height(10.dp))
                // Search TextField
                OutlinedTextField(
                    value = searchQuery,
                    onValueChange = { searchQuery = it },
                    placeholder = { Text("搜索工信部专项、精选微课程", fontSize = 13.sp) },
                    leadingIcon = { Icon(Icons.Default.Search, contentDescription = "search") },
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("search_field")
                        .minimumInteractiveComponentSize(),
                    singleLine = true,
                    shape = RoundedCornerShape(12.dp)
                )
            }
        }

        // Horizontal tag filters
        val filterOptions = listOf("全部", "物联网", "人工智能", "大数据")
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState())
                .padding(vertical = 12.dp, horizontal = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            filterOptions.forEach { opt ->
                val active = selectedFilter.value == opt
                Surface(
                    color = if (active) YuanDaBlue else Color.White,
                    border = BorderStroke(1.dp, if (active) YuanDaBlue else Color.LightGray),
                    shape = RoundedCornerShape(20.dp),
                    modifier = Modifier.clickable { selectedFilter.value = opt }
                ) {
                    Text(
                        text = opt,
                        color = if (active) Color.White else Color.DarkGray,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(horizontal = 14.dp, vertical = 6.dp)
                    )
                }
            }
        }

        // Combined results lists
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .weight(1f)
        ) {
            // Certificates Section Header
            if (filteredCerts.isNotEmpty()) {
                item {
                    Text(
                        text = "国家职业与专项能力证书 (${filteredCerts.size})",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold,
                        color = YuanDaNavy,
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
                    )
                }

                items(filteredCerts) { cert ->
                    CertificateItemRowCard(cert = cert, onClick = { onCertClick(cert.id) })
                }
            }

            // Courses Section Header
            item {
                Text(
                    text = "系统配套微课/在线课程 (${filteredCourses.size})",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold,
                    color = YuanDaNavy,
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 10.dp)
                )
            }

            if (filteredCourses.isEmpty() && filteredCerts.isEmpty()) {
                item {
                     Box(
                         modifier = Modifier
                             .fillMaxWidth()
                             .padding(48.dp),
                         contentAlignment = Alignment.Center
                     ) {
                         Text("未搜索到匹配的培训课程或证书", color = Color.Gray, fontSize = 14.sp)
                     }
                }
            } else {
                items(filteredCourses) { course ->
                    CourseVerticalCard(course = course, onClick = { onCourseClick(course.id) })
                }
            }

            item {
                Spacer(modifier = Modifier.height(20.dp))
            }
        }
    }
}

@Composable
fun CertificateItemRowCard(
    cert: Certificate,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 6.dp)
            .clickable { onClick() }
            .testTag("cert_card_row_${cert.id}"),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        shape = RoundedCornerShape(12.dp)
    ) {
        Column(
            modifier = Modifier.padding(14.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = cert.type,
                    fontSize = 10.sp,
                    color = YuanDaBlue,
                    fontWeight = FontWeight.Bold
                )

                Surface(
                    color = Color(0xFFFFEBEE),
                    shape = RoundedCornerShape(4.dp)
                ) {
                    Text(
                        text = "辅导价: ${cert.fee}",
                        fontSize = 10.sp,
                        color = Color.Red,
                        modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp),
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = cert.title,
                fontSize = 15.sp,
                fontWeight = FontWeight.Black,
                color = YuanDaNavy
            )

            Text(
                text = cert.sSlogan,
                fontSize = 12.sp,
                color = Color.DarkGray,
                modifier = Modifier.padding(top = 4.dp),
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )

            Divider(modifier = Modifier.padding(vertical = 10.dp), color = Color.LightGray.copy(alpha = 0.4f))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "主考: ${cert.authority}",
                    fontSize = 11.sp,
                    color = Color.Gray
                )

                Text(
                    text = "进入考核报考 →",
                    fontSize = 11.sp,
                    color = YuanDaCyan,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}

// --- SCREEN 4: CLASSES & LIVE ROOMS TAB ---

@Composable
fun ClassesAndLiveTab(
    viewModel: MainViewModel,
    onClassClick: (String) -> Unit,
    onLiveClick: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    var selectedSubTab by remember { mutableStateOf(0) } // 0 = 班级研修, 1 = 直播中心

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(YuanDaLightBg)
    ) {
        // Tab select header
        TabRow(
            selectedTabIndex = selectedSubTab,
            containerColor = Color.White,
            contentColor = YuanDaBlue
        ) {
            Tab(
                selected = selectedSubTab == 0,
                onClick = { selectedSubTab = 0 },
                text = { Text("培训研修班级", fontWeight = FontWeight.Bold, fontSize = 14.sp) },
                modifier = Modifier.minimumInteractiveComponentSize()
            )
            Tab(
                selected = selectedSubTab == 1,
                onClick = { selectedSubTab = 1 },
                text = { Text("教研直播中心", fontWeight = FontWeight.Bold, fontSize = 14.sp) },
                modifier = Modifier.minimumInteractiveComponentSize()
            )
        }

        if (selectedSubTab == 0) {
            // Seminar classes list
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(top = 8.dp)
            ) {
                items(viewModel.classSeminars) { item ->
                    ClassSeminarRowCard(seminar = item, onClick = { onClassClick(item.id) })
                }
            }
        } else {
            // Live broadcast list
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(top = 8.dp)
            ) {
                items(viewModel.liveBroadcasts) { item ->
                    LiveBroadcastRowCard(broadcast = item, onClick = { onLiveClick(item.id) })
                }
            }
        }
    }
}

@Composable
fun ClassSeminarRowCard(
    seminar: ClassSeminar,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 6.dp)
            .clickable { onClick() }
            .testTag("class_seminar_${seminar.id}"),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        shape = RoundedCornerShape(12.dp)
    ) {
        Column(
            modifier = Modifier.padding(14.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(
                    color = Color(0xFFE0F7FA),
                    shape = RoundedCornerShape(4.dp)
                ) {
                    Text(
                        text = seminar.field,
                        fontSize = 10.sp,
                        color = YuanDaCyan,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                    )
                }

                Text(
                    text = seminar.cost,
                    fontSize = 12.sp,
                    color = Color.Red,
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = seminar.title,
                fontSize = 15.sp,
                fontWeight = FontWeight.Bold,
                color = YuanDaNavy
            )

            Text(
                text = "学期：${seminar.dateRange} | 导师: ${seminar.lecturer}",
                fontSize = 11.sp,
                color = Color.Gray,
                modifier = Modifier.padding(top = 4.dp)
            )

            Spacer(modifier = Modifier.height(10.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "班级学员数: ${seminar.learnersCount} / ${seminar.capacity}",
                    fontSize = 12.sp,
                    color = Color.DarkGray
                )

                Surface(
                    color = YuanDaBlue,
                    shape = RoundedCornerShape(6.dp)
                ) {
                    Text(
                        text = "咨询加入",
                        fontSize = 11.sp,
                        color = Color.White,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}

@Composable
fun LiveBroadcastRowCard(
    broadcast: LiveBroadcast,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 6.dp)
            .clickable { onClick() }
            .testTag("live_broadcast_${broadcast.id}"),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        shape = RoundedCornerShape(12.dp)
    ) {
        Column(
            modifier = Modifier.padding(14.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier
                            .size(10.dp)
                            .clip(CircleShape)
                            .background(if (broadcast.status == "正在直播") Color.Red else Color.Gray)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = broadcast.status,
                        fontSize = 11.sp,
                        color = if (broadcast.status == "正在直播") Color.Red else Color.Gray,
                        fontWeight = FontWeight.Bold
                    )
                }

                Text(
                    text = "${broadcast.viewerCount} 人已观摩",
                    fontSize = 10.sp,
                    color = Color.Gray
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = broadcast.title,
                fontSize = 15.sp,
                fontWeight = FontWeight.Bold,
                color = YuanDaNavy
            )

            Text(
                text = "讲师：${broadcast.lecturer} | 授课时长：${broadcast.duration}",
                fontSize = 11.sp,
                color = Color.Gray,
                modifier = Modifier.padding(top = 4.dp)
            )

            Divider(modifier = Modifier.padding(vertical = 12.dp), color = Color.LightGray.copy(alpha = 0.4f))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.Attachment, contentDescription = "file", tint = Color.Gray, modifier = Modifier.size(14.dp))
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(text = "附带教学文档教案", fontSize = 11.sp, color = Color.Gray)
                }

                Text(
                    text = "点击观看回放 →",
                    fontSize = 11.sp,
                    color = YuanDaCyan,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}

// --- SCREEN 5: AI TUTOR & LOOKUP TAB ---

@Composable
fun AiLookupTab(
    viewModel: MainViewModel,
    modifier: Modifier = Modifier
) {
    var selectedSubTab by remember { mutableStateOf(0) } // 0 = AI学导, 1 = 证书查询, 2 = 校企合作

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(YuanDaLightBg)
    ) {
        TabRow(
            selectedTabIndex = selectedSubTab,
            containerColor = Color.White,
            contentColor = YuanDaBlue
        ) {
            Tab(selected = selectedSubTab == 0, onClick = { selectedSubTab = 0 }, text = { Text("AI学业导师", fontSize = 13.sp, fontWeight = FontWeight.Bold) }, modifier = Modifier.minimumInteractiveComponentSize())
            Tab(selected = selectedSubTab == 1, onClick = { selectedSubTab = 1 }, text = { Text("证书校验查询", fontSize = 13.sp, fontWeight = FontWeight.Bold) }, modifier = Modifier.minimumInteractiveComponentSize())
            Tab(selected = selectedSubTab == 2, onClick = { selectedSubTab = 2 }, text = { Text("教企教研合作", fontSize = 13.sp, fontWeight = FontWeight.Bold) }, modifier = Modifier.minimumInteractiveComponentSize())
        }

        when (selectedSubTab) {
            0 -> AiTutorPane(viewModel = viewModel)
            1 -> CertLookupPane(viewModel = viewModel)
            2 -> SchoolCooperationPane(viewModel = viewModel)
        }
    }
}

@Composable
fun AiTutorPane(viewModel: MainViewModel) {
    val messages by viewModel.chatMessages.collectAsState()
    val isThinking by viewModel.isAiThinking.collectAsState()
    var inputText by remember { mutableStateOf("") }
    val listState = rememberLazyListState()
    val coroutineScope = rememberCoroutineScope()

    LaunchedEffect(messages.size) {
        if (messages.isNotEmpty()) {
            listState.animateScrollToItem(messages.size - 1)
        }
    }

    Column(modifier = Modifier.fillMaxSize()) {
        // Welcome Tip
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            colors = CardDefaults.cardColors(containerColor = Color(0xFFE8F5E9)),
            shape = RoundedCornerShape(12.dp)
        ) {
            Column(modifier = Modifier.padding(12.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.SupportAgent, contentDescription = "", tint = Color(0xFF2E7D32))
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(text = "远大才华 AI 学业导师", fontWeight = FontWeight.Bold, color = Color(0xFF1B5E20), fontSize = 13.sp)
                }
                Text(
                    text = "专为物联网、人工智能、大数据学员提供24小时课业咨询服务。任何在看课、考证或选型中的瓶颈都可向我提问。",
                    fontSize = 11.sp,
                    color = Color.DarkGray,
                    modifier = Modifier.padding(top = 4.dp)
                )
            }
        }

        // Messages list
        LazyColumn(
            state = listState,
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            if (messages.isEmpty()) {
                item {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 36.dp)
                    ) {
                        Icon(Icons.Default.HelpOutline, contentDescription = "", tint = Color.LightGray, modifier = Modifier.size(48.dp))
                        Text("暂无聊天记录，点击下方推荐卡片立刻咨询", color = Color.Gray, fontSize = 12.sp, modifier = Modifier.padding(top = 8.dp))
                    }
                }
            }

            items(messages) { msg ->
                val alignEnd = msg.isUser
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = if (alignEnd) Arrangement.End else Arrangement.Start
                ) {
                    Surface(
                        color = if (alignEnd) YuanDaBlue else Color.White,
                        shape = RoundedCornerShape(
                            topStart = 12.dp,
                            topEnd = 12.dp,
                            bottomStart = if (alignEnd) 12.dp else 0.dp,
                            bottomEnd = if (alignEnd) 0.dp else 12.dp
                        ),
                        border = if (alignEnd) null else BorderStroke(1.dp, Color.LightGray.copy(alpha = 0.5f)),
                        modifier = Modifier.widthIn(max = 280.dp)
                    ) {
                        Column(modifier = Modifier.padding(10.dp)) {
                            Text(
                                text = if (alignEnd) "我" else "学业导师",
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Bold,
                                color = if (alignEnd) Color.White.copy(alpha = 0.7f) else YuanDaBlue
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = msg.messageText,
                                fontSize = 13.sp,
                                color = if (alignEnd) Color.White else Color.Black,
                                lineHeight = 18.sp
                            )
                        }
                    }
                }
            }

            if (isThinking) {
                item {
                    Row(horizontalArrangement = Arrangement.Start, modifier = Modifier.fillMaxWidth()) {
                        Surface(
                            color = Color.LightGray.copy(alpha = 0.3f),
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            Text(
                                text = "正在为你推导考点并检索大纲回答...",
                                fontSize = 12.sp,
                                modifier = Modifier.padding(10.dp),
                                color = Color.DarkGray
                            )
                        }
                    }
                }
            }
        }

        // Quick query chips selector
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState())
                .padding(vertical = 8.dp, horizontal = 12.dp),
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            val quickPrompts = listOf(
                "如何报考开源鸿蒙分布式开发技能证书？",
                "请问物联网设备安装方向有哪些主考知识？",
                "大数据与AI训练师证书相比哪个前景更好？",
                "有什么针对在校生的校企合作培训学分政策？"
            )
            quickPrompts.forEach { q ->
                Surface(
                    color = Color.White,
                    border = BorderStroke(1.dp, YuanDaCyan.copy(alpha = 0.5f)),
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier.clickable {
                        viewModel.sendChatMessage(q)
                    }
                ) {
                    Text(
                        text = q,
                        fontSize = 11.sp,
                        color = YuanDaNavy,
                        fontWeight = FontWeight.Medium,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                    )
                }
            }
        }

        // Input bottom bar
        Surface(
            color = Color.White,
            tonalElevation = 2.dp,
            modifier = Modifier.fillMaxWidth()
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(10.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                OutlinedTextField(
                    value = inputText,
                    onValueChange = { inputText = it },
                    placeholder = { Text("说点什么，比如询问鸿蒙考试科目...", fontSize = 12.sp) },
                    modifier = Modifier
                        .weight(1f)
                        .testTag("ai_input_field")
                        .minimumInteractiveComponentSize(),
                    singleLine = true,
                    shape = RoundedCornerShape(20.dp)
                )

                Spacer(modifier = Modifier.width(8.dp))

                Button(
                    onClick = {
                        if (inputText.isNotBlank()) {
                            viewModel.sendChatMessage(inputText)
                            inputText = ""
                        }
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = YuanDaBlue),
                    shape = CircleShape,
                    modifier = Modifier
                        .size(48.dp)
                        .testTag("ai_send_button")
                ) {
                    Box(contentAlignment = Alignment.Center, modifier = Modifier.fillMaxSize()) {
                        Icon(Icons.Default.Send, contentDescription = "send", tint = Color.White, modifier = Modifier.size(16.dp))
                    }
                }
            }
        }
    }
}

@Composable
fun CertLookupPane(viewModel: MainViewModel) {
    var studentName by remember { mutableStateOf("") }
    var idCard by remember { mutableStateOf("") }
    var certCode by remember { mutableStateOf("") }
    val queryLogs by viewModel.certificateQueryLogs.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {
        // Main Inquiry Form
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
            shape = RoundedCornerShape(12.dp)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = "国家数字技能及新大陆技能证书查询校验",
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Bold,
                    color = YuanDaNavy
                )
                Spacer(modifier = Modifier.height(14.dp))

                OutlinedTextField(
                    value = studentName,
                    onValueChange = { studentName = it },
                    label = { Text("学员真实姓名") },
                    leadingIcon = { Icon(Icons.Default.Person, contentDescription = "") },
                    singleLine = true,
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("lookup_name")
                        .minimumInteractiveComponentSize(),
                    shape = RoundedCornerShape(8.dp)
                )

                Spacer(modifier = Modifier.height(10.dp))

                OutlinedTextField(
                    value = idCard,
                    onValueChange = { idCard = it },
                    label = { Text("学员证件号码 (身份证号)") },
                    leadingIcon = { Icon(Icons.Default.CreditCard, contentDescription = "") },
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("lookup_id")
                        .minimumInteractiveComponentSize(),
                    shape = RoundedCornerShape(8.dp)
                )

                Spacer(modifier = Modifier.height(10.dp))

                OutlinedTextField(
                    value = certCode,
                    onValueChange = { certCode = it },
                    label = { Text("国家/渠道证书十七位编号") },
                    leadingIcon = { Icon(Icons.Default.Book, contentDescription = "") },
                    singleLine = true,
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("lookup_code")
                        .minimumInteractiveComponentSize(),
                    shape = RoundedCornerShape(8.dp)
                )

                Spacer(modifier = Modifier.height(16.dp))

                Button(
                    onClick = {
                        viewModel.lookupCertificate(studentName, idCard, certCode)
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = YuanDaBlue),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp)
                        .testTag("lookup_btn"),
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Text("立即检索库验证书", fontWeight = FontWeight.Bold, color = Color.White)
                }

                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "说明：支持新大陆证书、信息产业部教考、OSTA认证查档。若遇1-3日开网时滞可稍后再试。",
                    fontSize = 10.sp,
                    color = Color.Gray,
                    textAlign = TextAlign.Center
                )
            }
        }

        // Display active query logs (shows successful credential card if found)
        if (queryLogs.isNotEmpty()) {
            Text(
                text = "系统验证及历史档案记录",
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold,
                color = YuanDaNavy,
                modifier = Modifier.padding(top = 20.dp, bottom = 8.dp)
            )

            queryLogs.forEach { log ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = if (log.isSuccess) Color(0xFFF1F8E9) else Color(0xFFFFEBEE)
                    ),
                    border = BorderStroke(1.dp, if (log.isSuccess) Color(0xFF81C784) else Color(0xFFEF5350))
                ) {
                    Column(modifier = Modifier.padding(14.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = if (log.isSuccess) "✓ 校验审核已通过" else "✗ 校对有误",
                                fontWeight = FontWeight.Bold,
                                color = if (log.isSuccess) Color(0xFF2E7D32) else Color(0xFFC62828),
                                fontSize = 13.sp
                            )

                            Text(
                                text = "档案查阅时间: " + java.text.SimpleDateFormat("MM-dd HH:mm", java.util.Locale.CHINA).format(log.queryTime),
                                fontSize = 10.sp,
                                color = Color.Gray
                            )
                        }

                        Spacer(modifier = Modifier.height(8.dp))

                        if (log.isSuccess) {
                            Text(
                                text = "获证人姓名: ${log.name}",
                                fontWeight = FontWeight.SemiBold,
                                fontSize = 12.sp,
                                color = Color.DarkGray
                            )
                            Text(
                                text = "证书名称: ${log.foundTitle}",
                                fontWeight = FontWeight.Bold,
                                fontSize = 14.sp,
                                color = YuanDaNavy,
                                modifier = Modifier.padding(vertical = 2.dp)
                            )
                            Text(
                                text = "证书十七位号: ${log.certNumber}",
                                fontSize = 12.sp,
                                color = Color.DarkGray
                            )
                            Text(
                                text = "颁发和主考机关: ${log.foundAuthority} | 获证日期: ${log.foundDate}",
                                fontSize = 11.sp,
                                color = Color.Gray
                            )
                        } else {
                            Text(text = log.foundTitle, fontSize = 12.sp, color = Color.Black)
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun SchoolCooperationPane(viewModel: MainViewModel) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {
        // Strategic numbers block (Section 3.11 web achieve)
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = YuanDaBlue),
            shape = RoundedCornerShape(12.dp)
        ) {
            Column(modifier = Modifier.padding(20.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                Text("“产教融合 · 高校战略合作” 建设树木", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                Spacer(modifier = Modifier.height(4.dp))
                Text("北京新大陆时代科技与全国高等职校的卓越建设累积", color = Color.White.copy(alpha = 0.8f), fontSize = 11.sp)

                Spacer(modifier = Modifier.height(16.dp))

                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceAround) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text("2000 +", color = YuanDaCyan, fontWeight = FontWeight.Black, fontSize = 20.sp)
                        Text("全国合作院校", color = Color.White, fontSize = 11.sp)
                    }
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text("10000 +", color = YuanDaCyan, fontWeight = FontWeight.Black, fontSize = 20.sp)
                        Text("双师型骨干老师", color = Color.White, fontSize = 11.sp)
                    }
                }
                Spacer(modifier = Modifier.height(12.dp))
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceAround) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text("100 +", color = YuanDaCyan, fontWeight = FontWeight.Black, fontSize = 20.sp)
                        Text("实习实践基地", color = Color.White, fontSize = 11.sp)
                    }
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text("20 万 +", color = YuanDaCyan, fontWeight = FontWeight.Black, fontSize = 20.sp)
                        Text("成功扶持帮扶就业", color = Color.White, fontSize = 11.sp)
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "优秀讲师团风采展示",
            fontSize = 15.sp,
            fontWeight = FontWeight.Bold,
            color = YuanDaNavy,
            modifier = Modifier.padding(bottom = 8.dp)
        )

        // Faculty display
        viewModel.lecturers.forEach { teacher ->
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 4.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White)
            ) {
                Row(
                    modifier = Modifier.padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(54.dp)
                            .clip(CircleShape)
                            .background(Brush.linearGradient(colors = listOf(YuanDaBlue, YuanDaCyan))),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(text = teacher.name.take(1), color = Color.White, fontWeight = FontWeight.Bold, fontSize = 18.sp)
                    }

                    Spacer(modifier = Modifier.width(12.dp))

                    Column(modifier = Modifier.weight(1f)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(text = teacher.name, fontWeight = FontWeight.Bold, color = YuanDaNavy, fontSize = 14.sp)
                            Spacer(modifier = Modifier.width(6.dp))
                            Surface(color = YuanDaLightBg, shape = RoundedCornerShape(4.dp)) {
                                Text(
                                    text = teacher.title,
                                    fontSize = 9.sp,
                                    color = YuanDaBlue,
                                    modifier = Modifier.padding(horizontal = 4.dp, vertical = 2.dp)
                                )
                            }
                        }
                        Text(text = "专攻：${teacher.field}", fontSize = 11.sp, color = Color.DarkGray)
                        Text(text = teacher.bio, fontSize = 11.sp, color = Color.Gray, maxLines = 2, overflow = TextOverflow.Ellipsis)
                    }
                }
            }
        }
    }
}

// --- SCREEN 6: PERSONAL CENTER TAB (学习中心 / 我的) ---

@Composable
fun PersonalCenterTab(
    viewModel: MainViewModel,
    onLogoutClick: () -> Unit,
    onCourseClick: (String) -> Unit,
    onCertClick: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val session by viewModel.userSession.collectAsState()
    val localProgress by viewModel.courseProgresses.collectAsState()
    val fullCourses by viewModel.courses.collectAsState()
    val fullCerts by viewModel.certificates.collectAsState()

    // Filter which courses user has enrolled
    val enrolledCourses = fullCourses.filter { course ->
        localProgress[course.id]?.isEnrolled == true
    }

    // Filter which certs user has favorited
    val favedCerts = fullCerts.filter { cert ->
        // Check if any related course is favorited
         cert.coursesInvolved.any { involvedId ->
             val courseId = fullCourses.firstOrNull { it.title == involvedId }?.id ?: "none"
             localProgress[courseId]?.isFavorited == true
         }
    }

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(YuanDaLightBg)
    ) {
        // User Meta Header
        item {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        Brush.verticalGradient(
                            colors = listOf(YuanDaBlue, YuanDaNavy)
                        )
                    )
                    .padding(horizontal = 16.dp, vertical = 24.dp)
            ) {
                Column {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Surface(
                            modifier = Modifier.size(56.dp),
                            shape = CircleShape,
                            color = Color.White
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Icon(Icons.Default.School, contentDescription = "", tint = YuanDaBlue, modifier = Modifier.size(28.dp))
                            }
                        }

                        Spacer(modifier = Modifier.width(14.dp))

                        Column {
                            Text(
                                text = session?.nickName ?: "游客学生",
                                style = MaterialTheme.typography.titleLarge.copy(
                                    fontWeight = FontWeight.Bold,
                                    color = Color.White,
                                    fontSize = 20.sp
                                )
                            )
                            Row(
                                modifier = Modifier.padding(top = 2.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Surface(
                                    color = Color.White.copy(alpha = 0.25f),
                                    shape = RoundedCornerShape(4.dp)
                                ) {
                                    Text(
                                        text = session?.role ?: "基础学员",
                                        fontSize = 10.sp,
                                        color = Color.White,
                                        modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                    )
                                }
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(
                                    text = session?.phoneNumber ?: "135****0000",
                                    fontSize = 11.sp,
                                    color = Color.White.copy(alpha = 0.8f)
                                )
                            }
                        }
                    }

                    // Stat Row
                    Spacer(modifier = Modifier.height(20.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceAround
                    ) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text(text = enrolledCourses.size.toString(), color = Color.White, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                            Text(text = "报名课程", color = Color.White.copy(alpha = 0.7f), fontSize = 11.sp)
                        }
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            val finishedCount = enrolledCourses.count { (localProgress[it.id]?.progressPercent ?: 0f) >= 100f }
                            Text(text = finishedCount.toString(), color = Color.White, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                            Text(text = "完课数目", color = Color.White.copy(alpha = 0.7f), fontSize = 11.sp)
                        }
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            val hours = enrolledCourses.sumOf { (localProgress[it.id]?.progressPercent?.toInt() ?: 0) * 12 / 100 }
                            Text(text = "$hours 学时", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                            Text(text = "已获教研课时", color = Color.White.copy(alpha = 0.7f), fontSize = 11.sp)
                        }
                    }
                }
            }
        }

        // Subtitle: Active Classes progress
        item {
            Text(
                text = "我的课程研发学习进度",
                fontSize = 15.sp,
                fontWeight = FontWeight.Bold,
                color = YuanDaNavy,
                modifier = Modifier.padding(start = 16.dp, end = 16.dp, top = 20.dp, bottom = 8.dp)
            )
        }

        if (enrolledCourses.isEmpty()) {
            item {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White)
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(24.dp)
                    ) {
                        Text("您目前未加入任何研修微课程", color = Color.Gray, fontSize = 13.sp)
                        Spacer(modifier = Modifier.height(10.dp))
                        Button(
                            onClick = { onCourseClick("show_all") },
                            colors = ButtonDefaults.buttonColors(containerColor = YuanDaBlue),
                            shape = RoundedCornerShape(8.dp)
                        ) {
                            Text("去课程库选课", color = Color.White)
                        }
                    }
                }
            }
        } else {
            items(enrolledCourses) { course ->
                val progressVal = localProgress[course.id]?.progressPercent ?: 0f
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 6.dp)
                        .clickable { onCourseClick(course.id) }
                        .testTag("enrolled_course_card_${course.id}"),
                    colors = CardDefaults.cardColors(containerColor = Color.White)
                ) {
                    Column(modifier = Modifier.padding(14.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(text = course.title, fontWeight = FontWeight.Bold, fontSize = 14.sp, color = YuanDaNavy)
                            Surface(
                                color = if (progressVal >= 100f) Color(0xFFE8F5E9) else Color(0xFFFFF3E0),
                                shape = RoundedCornerShape(4.dp)
                            ) {
                                Text(
                                    text = if (progressVal >= 100f) "已结课" else "研修中",
                                    fontSize = 10.sp,
                                    color = if (progressVal >= 100f) Color(0xFF2E7D32) else Color(0xFFE65100),
                                    modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(10.dp))

                        // Progress Indicator
                        Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.fillMaxWidth()) {
                            LinearProgressIndicator(
                                progress = progressVal / 100f,
                                modifier = Modifier
                                    .weight(1f)
                                    .height(6.dp)
                                    .clip(RoundedCornerShape(3.dp)),
                                color = YuanDaBlue,
                                trackColor = Color.LightGray.copy(alpha = 0.4f)
                            )
                            Spacer(modifier = Modifier.width(10.dp))
                            Text(text = "${progressVal.roundToInt()}%", fontSize = 11.sp, color = Color.DarkGray, fontWeight = FontWeight.Bold)
                        }

                        // Learning Controls
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(top = 12.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(text = "讲师: ${course.lecturer}", fontSize = 11.sp, color = Color.Gray)

                            Row {
                                OutlinedButton(
                                    onClick = { viewModel.incrementCourseProgress(course.id, 25f) },
                                    modifier = Modifier
                                        .minimumInteractiveComponentSize()
                                        .height(32.dp),
                                    contentPadding = PaddingValues(horizontal = 8.dp),
                                    shape = RoundedCornerShape(6.dp)
                                ) {
                                    Text("读1课时", fontSize = 10.sp)
                                }
                                Spacer(modifier = Modifier.width(6.dp))
                                Button(
                                    onClick = { onCourseClick(course.id) },
                                    modifier = Modifier
                                        .minimumInteractiveComponentSize()
                                        .height(32.dp),
                                    colors = ButtonDefaults.buttonColors(containerColor = YuanDaCyan),
                                    contentPadding = PaddingValues(horizontal = 8.dp),
                                    shape = RoundedCornerShape(6.dp)
                                ) {
                                    Text("看课件", fontSize = 10.sp, color = Color.White)
                                }
                            }
                        }
                    }
                }
            }
        }

        // Action block: Logout
        item {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(32.dp),
                contentAlignment = Alignment.Center
            ) {
                OutlinedButton(
                    onClick = { onLogoutClick() },
                    colors = ButtonDefaults.outlinedButtonColors(contentColor = Color.Red),
                    border = BorderStroke(1.dp, Color.Red),
                    shape = RoundedCornerShape(10.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp)
                        .testTag("logout_btn")
                ) {
                    Text("安全退出系统", fontSize = 14.sp, fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}
