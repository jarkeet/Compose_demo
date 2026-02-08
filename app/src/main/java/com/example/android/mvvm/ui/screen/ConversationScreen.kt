package com.example.android.mvvm.ui.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.foundation.Image
import androidx.compose.ui.Alignment
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.layout.ContentScale
import com.example.android.mvvm.R

@Composable
fun ConversationScreen() {
    val PageBackground = Color(245, 245, 247, 255)
    val WhiteBackground = Color.White
    
    // Header Colors
    val TitleColor = Color(0, 0, 0, 217) // 0.85
    val SubtitleColor = Color(0, 0, 0, 166) // 0.65
    
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(PageBackground)
    ) {
        item {
            // Header Section container (simulating .group_1 top padding/bg)
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(WhiteBackground)
                    .padding(horizontal = 15.dp) // padding: 16px 14px ... 15px
            ) {
                 Spacer(modifier = Modifier.height(60.dp)) // Approximate status bar + spacing


                // Featured Card (block_4)
                FeaturedConversionItem()
                
                Spacer(modifier = Modifier.height(8.dp))

                // Standard List Items (list_3)
                StandardConversationItem(
                    title = "黑色系分析师",
                    subtitle = "【2条】钢铁产业链深度分析",
                    time = "上午9:33",
                    unreadCount = 2,
                    avatarRes = R.drawable.avatar_analyst_1
                )
                
                StandardConversationItem(
                    title = "能源化工专家",
                    subtitle = "原油及化工产业链研究",
                    time = "上午9:33",
                    unreadCount = 0,
                    avatarRes = R.drawable.avatar_analyst_2
                )
                 // Add more items to fill padding if needed
                Spacer(modifier = Modifier.height(300.dp))
            }
        }
    }
}

@Composable
fun FeaturedConversionItem() {
    val CardBackground = Color(248, 248, 250, 255)
    val TitleColor = Color(0, 0, 0, 217) // 0.85
    val DescColor = Color(0, 0, 0, 166) // 0.65
    val TimeColor = Color(0, 0, 0, 115) // 0.45
    val LabelColor = Color(0, 0, 0, 166) // 0.65
    
    // .block_4
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(CardBackground, RoundedCornerShape(12.dp))
    ) {
        Column(
            modifier = Modifier.padding(0.dp,0.dp,16.dp,16.dp)
        ) {

            StandardConversationItem(
                title = "黑色系分析师",
                subtitle = "【2条】钢铁产业链深度分析",
                time = "上午9:33",
                unreadCount = 2,
                avatarRes = R.drawable.avatar_featured
            )


            // Text Content 1: Core Events
            Column (modifier = Modifier
                .padding(start = 16.dp)){
                Row {
                    Text(
                        text = "核心事件：",
                        style = TextStyle(fontSize = 12.sp, color = LabelColor, fontWeight = FontWeight.Medium)
                    )
                     Text(
                        text = "印尼副能源部长正式宣布，取消今年将强制性生物柴油混合比例提高至 50% 的计划...",
                        style = TextStyle(fontSize = 12.sp, color = TimeColor), // Using 0.45 alpha from CSS text_11
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }
            
            Spacer(modifier = Modifier.height(8.dp))
            
            // Text Content 2: Opportunity Interpretation
            Column (modifier = Modifier
                .padding(start = 16.dp)){
                Row {
                    Text(
                        text = "机会解读：",
                        style = TextStyle(fontSize = 12.sp, color = LabelColor, fontWeight = FontWeight.Medium)
                    )
                     Text(
                        text = "短期压制棕榈油价格，但马棕油减产出口改善、印尼 3 月起上调出口税等基本面...",
                        style = TextStyle(fontSize = 12.sp, color = TimeColor),
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }
        }
    }
}

@Composable
fun StandardConversationItem(
    title: String,
    subtitle: String,
    time: String,
    unreadCount: Int,
    avatarRes: Int
) {
    val CardBackground = Color(248, 248, 250, 255)
    val TitleColor = Color(0, 0, 0, 217) // 0.85
    val SubtitleColor = Color(0, 0, 0, 166) // 0.65
    val TimeColor = Color(0, 0, 0, 115) // 0.45
    val RedColor = Color(233, 43, 43, 255)
    
    // .list-items_1-0
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 8.dp)
            .background(CardBackground, RoundedCornerShape(12.dp))
            .padding(0.dp, 0.dp,16.dp,0.dp),
        verticalAlignment = Alignment.Top
    ) {
        // Avatar Part
        Box(contentAlignment = Alignment.Center) {
             // Decoration Background
             Image(
                 painter = painterResource(id = R.drawable.bg_card_decoration),
                 contentDescription = null,
                 modifier = Modifier.size(66.dp)
             )

             // Avatar
             Box {
                 Image(
                     painter = painterResource(id = avatarRes),
                     contentDescription = null,
                     modifier = Modifier.size(40.dp).clip(CircleShape)
                 )
                 if (unreadCount > 0) {
                    Box(
                        modifier = Modifier
                            .size(10.dp)
                            .background(RedColor, CircleShape)
                            .align(Alignment.TopEnd)
                    )
                 }
             }
        }

        Spacer(modifier = Modifier.width(12.dp))
        
        // Content
        Column(modifier = Modifier.weight(1f).align(Alignment.CenterVertically)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                 Text(
                    text = title,
                    style = TextStyle(
                        fontSize = 16.sp,
                        color = TitleColor,
                        fontWeight = FontWeight.Medium
                    )
                )
                Spacer(modifier = Modifier.width(8.dp))
                // Tag Image
                Image(
                    painter = painterResource(id = R.drawable.icon_tag_blue),
                    contentDescription = null,
                     modifier = Modifier.size(width = 34.dp, height = 14.dp)
                )
                Spacer(modifier = Modifier.weight(1f))
                // Time
                Text(
                    text = time,
                    style = TextStyle(fontSize = 12.sp, color = TimeColor)
                )
            }
            Spacer(modifier = Modifier.height(4.dp))
             Text(
                text = subtitle,
                style = TextStyle(fontSize = 12.sp, color = SubtitleColor),
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
        

    }
}

@Preview(showBackground = true)
@Composable
fun ConversationScreenPreview() {
    ConversationScreen()
}
