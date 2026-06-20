package com.example

import androidx.compose.animation.*
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay

// Color Scheme Constants for "Bold Typography" design theme
val ThemeBgColor = Color(0xFFF7FBF2)
val BoldPrimaryGreen = Color(0xFF386B41)
val AccentMintGreen = Color(0xFFD7E8D3)
val DarkText = Color(0xFF1A1C19)
val SecondaryText = Color(0xFF424940)
val BorderGrey = Color(0xFFE2E3DD)
val LightGreyHighlight = Color(0xFFF1F3ED)
val CoolLineColor = Color(0xFFBFC9BA)
val WarningOrange = Color(0xFFC67200)
val DangerRed = Color(0xFFBA1A1A)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CricketDashboard(
    viewModel: CricketViewModel,
    modifier: Modifier = Modifier
) {
    val state by viewModel.state.collectAsState()
    val focusManager = LocalFocusManager.current

    // Local states for updating details
    var editMode by remember { mutableStateOf(false) }
    
    var inputB1Name by remember { mutableStateOf(state.batsman1Name) }
    var inputB1Role by remember { mutableStateOf(state.batsman1Role) }
    var inputB1Hand by remember { mutableStateOf(state.batsman1Hand) }
    var inputB1Jersey by remember { mutableStateOf(state.batsman1Jersey) }
    var inputB1Age by remember { mutableStateOf(state.batsman1Age) }
    
    var inputB2Name by remember { mutableStateOf(state.batsman2Name) }
    var inputB2Role by remember { mutableStateOf(state.batsman2Role) }
    var inputB2Hand by remember { mutableStateOf(state.batsman2Hand) }
    var inputB2Jersey by remember { mutableStateOf(state.batsman2Jersey) }
    var inputB2Age by remember { mutableStateOf(state.batsman2Age) }
    
    var inputBowler by remember { mutableStateOf(state.bowlerName) }
    var inputBowlerRole by remember { mutableStateOf(state.bowlerRole) }
    var inputBowlerHand by remember { mutableStateOf(state.bowlerHand) }
    var inputBowlerJersey by remember { mutableStateOf(state.bowlerJersey) }
    var inputBowlerAge by remember { mutableStateOf(state.bowlerAge) }
    
    var inputTarget by remember { mutableStateOf(state.target.toString()) }
    var inputOvers by remember { mutableStateOf(state.totalScheduledOvers.toString()) }
    
    var inputBattingTeam by remember { mutableStateOf(state.battingTeamName) }
    var inputBowlingTeam by remember { mutableStateOf(state.bowlingTeamName) }
    var inputPitch by remember { mutableStateOf(state.pitchType) }
    var inputWeather by remember { mutableStateOf(state.weatherCondition) }

    LaunchedEffect(state) {
        if (!editMode) {
            inputB1Name = state.batsman1Name
            inputB1Role = state.batsman1Role
            inputB1Hand = state.batsman1Hand
            inputB1Jersey = state.batsman1Jersey
            inputB1Age = state.batsman1Age
            
            inputB2Name = state.batsman2Name
            inputB2Role = state.batsman2Role
            inputB2Hand = state.batsman2Hand
            inputB2Jersey = state.batsman2Jersey
            inputB2Age = state.batsman2Age
            
            inputBowler = state.bowlerName
            inputBowlerRole = state.bowlerRole
            inputBowlerHand = state.bowlerHand
            inputBowlerJersey = state.bowlerJersey
            inputBowlerAge = state.bowlerAge
            
            inputTarget = state.target.toString()
            inputOvers = state.totalScheduledOvers.toString()
            inputBattingTeam = state.battingTeamName
            inputBowlingTeam = state.bowlingTeamName
            inputPitch = state.pitchType
            inputWeather = state.weatherCondition
        }
    }

    // Auto Play Simulator State
    var isAutoPlaying by remember { mutableStateOf(false) }
    val commentatorStyles = listOf(
        "Harsha Bhogle (Analytical & Warm)",
        "Tony Greig (Classic Broadcaster)",
        "Danny Morrison (Hyper-Energetic Fan)",
        "Ravi Shastri (Bold & High Pressure)",
        "British Cricket Lord (Sophisticated)"
    )
    var selectedStyleIndex by remember { mutableStateOf(0) }

    // Trigger auto-play loop when active
    LaunchedEffect(isAutoPlaying) {
        if (isAutoPlaying) {
            while (isAutoPlaying && !state.isMatchFinished) {
                delay(4000) // Simulates 1 ball every 4 seconds
                val outcomes = listOf(
                    "0 Runs", "1 Run", "1 Run", "2 Runs", "FOUR", "FOUR", 
                    "SIX", "WICKET", "Wide", "No Ball"
                )
                val randomOutcome = outcomes.random()
                viewModel.deliverBall(randomOutcome)
            }
            if (state.isMatchFinished) {
                isAutoPlaying = false
            }
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        // Custom styled 'PC' square tag as requested by layout
                        Box(
                            modifier = Modifier
                                .size(34.dp)
                                .clip(RoundedCornerShape(8.dp))
                                .background(BoldPrimaryGreen),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = "PC",
                                color = Color.White,
                                fontWeight = FontWeight.Bold,
                                fontSize = 13.sp
                            )
                        }
                        Text(
                            text = "princecricket",
                            fontWeight = FontWeight.Black,
                            color = BoldPrimaryGreen,
                            fontSize = 20.sp,
                            letterSpacing = (-0.5).sp
                        )
                        Spacer(modifier = Modifier.width(2.dp))
                        // Clean micro live pill
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(100.dp))
                                .background(BorderGrey)
                                .padding(horizontal = 8.dp, vertical = 2.dp)
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(6.dp)
                                        .clip(CircleShape)
                                        .background(Color.Red)
                                )
                                Text(
                                    text = "LIVE",
                                    color = SecondaryText,
                                    fontSize = 10.sp,
                                    fontWeight = FontWeight.ExtraBold,
                                    letterSpacing = 0.5.sp
                                )
                            }
                        }
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = ThemeBgColor,
                    titleContentColor = DarkText
                ),
                actions = {
                    IconButton(
                        onClick = { editMode = !editMode },
                        modifier = Modifier.testTag("match_settings_toggle")
                    ) {
                        Icon(
                            imageVector = if (editMode) Icons.Default.Close else Icons.Default.Edit,
                            contentDescription = "Edit details",
                            tint = BoldPrimaryGreen
                        )
                    }
                    IconButton(
                        onClick = {
                            isAutoPlaying = false
                            viewModel.resetMatch()
                        },
                        modifier = Modifier.testTag("reset_button")
                    ) {
                        Icon(
                            imageVector = Icons.Default.Refresh,
                            contentDescription = "Reset match statistics",
                            tint = BoldPrimaryGreen
                        )
                    }
                }
            )
        },
        containerColor = ThemeBgColor
    ) { innerPadding ->
        Column(
            modifier = modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(horizontal = 14.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            
            // HAT 444 GAMING subscribe ❤️ Highlight Banner
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("gaming_subscribe_banner"),
                shape = RoundedCornerShape(12.dp),
                colors = CardDefaults.cardColors(containerColor = DangerRed.copy(alpha = 0.08f)),
                border = BorderStroke(1.dp, DangerRed.copy(alpha = 0.2f))
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 14.dp, vertical = 8.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Center
                ) {
                    Text(
                        text = "HAT 444 GAMING subscribe ❤️",
                        color = DangerRed,
                        fontWeight = FontWeight.Black,
                        fontSize = 13.sp,
                        letterSpacing = 0.5.sp
                    )
                }
            }
            
            // Edit Details Card (collapsible settings panel configuration)
            AnimatedVisibility(
                visible = editMode,
                enter = expandVertically() + fadeIn(),
                exit = shrinkVertically() + fadeOut()
            ) {
                var settingsTab by remember { mutableStateOf(0) }
                val settingsTabs = listOf("MATCH SETUP", "BATTERS", "BOWLER")
                
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("settings_card"),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    shape = RoundedCornerShape(24.dp),
                    border = BorderStroke(1.dp, BorderGrey)
                ) {
                    Column(modifier = Modifier.padding(14.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "Configure Live Match Details",
                                fontWeight = FontWeight.Black,
                                color = BoldPrimaryGreen,
                                fontSize = 16.sp
                            )
                            
                            // Compact custom tab heads
                            Row(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(8.dp))
                                    .background(LightGreyHighlight)
                                    .padding(2.dp),
                                horizontalArrangement = Arrangement.spacedBy(2.dp)
                            ) {
                                settingsTabs.forEachIndexed { idx, tabTitle ->
                                    val isSelected = idx == settingsTab
                                    Box(
                                        modifier = Modifier
                                            .clip(RoundedCornerShape(6.dp))
                                            .background(if (isSelected) BoldPrimaryGreen else Color.Transparent)
                                            .clickable { settingsTab = idx }
                                            .padding(horizontal = 8.dp, vertical = 4.dp)
                                    ) {
                                        Text(
                                            text = tabTitle,
                                            color = if (isSelected) Color.White else SecondaryText,
                                            fontSize = 9.sp,
                                            fontWeight = FontWeight.ExtraBold
                                        )
                                    }
                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(10.dp))

                        when (settingsTab) {
                            0 -> { // MATCH SETUP
                                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                        OutlinedTextField(
                                            value = inputBattingTeam,
                                            onValueChange = { inputBattingTeam = it },
                                            label = { Text("Batting Team", fontSize = 11.sp) },
                                            modifier = Modifier.weight(1f).testTag("input_batting_team"),
                                            colors = OutlinedTextFieldDefaults.colors(
                                                focusedBorderColor = BoldPrimaryGreen,
                                                unfocusedBorderColor = BorderGrey,
                                                focusedLabelColor = BoldPrimaryGreen
                                            ),
                                            singleLine = true
                                        )
                                        OutlinedTextField(
                                            value = inputBowlingTeam,
                                            onValueChange = { inputBowlingTeam = it },
                                            label = { Text("Bowling Team", fontSize = 11.sp) },
                                            modifier = Modifier.weight(1f).testTag("input_bowling_team"),
                                            colors = OutlinedTextFieldDefaults.colors(
                                                focusedBorderColor = BoldPrimaryGreen,
                                                unfocusedBorderColor = BorderGrey,
                                                focusedLabelColor = BoldPrimaryGreen
                                            ),
                                            singleLine = true
                                        )
                                    }

                                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                        OutlinedTextField(
                                            value = inputPitch,
                                            onValueChange = { inputPitch = it },
                                            label = { Text("Pitch Behavior", fontSize = 11.sp) },
                                            modifier = Modifier.weight(1.2f).testTag("input_pitch_type"),
                                            colors = OutlinedTextFieldDefaults.colors(
                                                focusedBorderColor = BoldPrimaryGreen,
                                                unfocusedBorderColor = BorderGrey,
                                                focusedLabelColor = BoldPrimaryGreen
                                            ),
                                            singleLine = true
                                        )
                                        OutlinedTextField(
                                            value = inputWeather,
                                            onValueChange = { inputWeather = it },
                                            label = { Text("Weather Condition", fontSize = 11.sp) },
                                            modifier = Modifier.weight(1f).testTag("input_weather_condition"),
                                            colors = OutlinedTextFieldDefaults.colors(
                                                focusedBorderColor = BoldPrimaryGreen,
                                                unfocusedBorderColor = BorderGrey,
                                                focusedLabelColor = BoldPrimaryGreen
                                            ),
                                            singleLine = true
                                        )
                                    }

                                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                        OutlinedTextField(
                                            value = inputTarget,
                                            onValueChange = { inputTarget = it },
                                            label = { Text("Target Runs", fontSize = 11.sp) },
                                            modifier = Modifier.weight(1f).testTag("input_target_runs"),
                                            colors = OutlinedTextFieldDefaults.colors(
                                                focusedBorderColor = BoldPrimaryGreen,
                                                unfocusedBorderColor = BorderGrey,
                                                focusedLabelColor = BoldPrimaryGreen
                                            ),
                                            singleLine = true
                                        )
                                        OutlinedTextField(
                                            value = inputOvers,
                                            onValueChange = { inputOvers = it },
                                            label = { Text("Format Overs", fontSize = 11.sp) },
                                            modifier = Modifier.weight(1f).testTag("input_max_overs"),
                                            colors = OutlinedTextFieldDefaults.colors(
                                                focusedBorderColor = BoldPrimaryGreen,
                                                unfocusedBorderColor = BorderGrey,
                                                focusedLabelColor = BoldPrimaryGreen
                                            ),
                                            singleLine = true
                                        )
                                    }

                                    Spacer(modifier = Modifier.height(4.dp))
                                    Text(
                                        text = "AI Commentary Broadcaster (Gemini 3.5-flash)",
                                        fontSize = 11.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = SecondaryText
                                    )
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.spacedBy(3.dp)
                                    ) {
                                        commentatorStyles.forEachIndexed { idx, sStyle ->
                                            val selected = idx == selectedStyleIndex
                                            Box(
                                                modifier = Modifier
                                                    .clip(RoundedCornerShape(6.dp))
                                                    .background(if (selected) BoldPrimaryGreen else LightGreyHighlight)
                                                    .clickable {
                                                        selectedStyleIndex = idx
                                                        viewModel.updateCommentaryStyle(sStyle)
                                                    }
                                                    .padding(horizontal = 4.dp, vertical = 6.dp)
                                                    .weight(1f)
                                            ) {
                                                Text(
                                                    text = sStyle.split(" ")[0],
                                                    color = if (selected) Color.White else DarkText,
                                                    fontSize = 8.5.sp,
                                                    fontWeight = FontWeight.Bold,
                                                    textAlign = TextAlign.Center,
                                                    modifier = Modifier.fillMaxWidth()
                                                )
                                            }
                                        }
                                    }
                                }
                            }
                            1 -> { // BATTERS
                                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                    // Batter 1 Profile
                                    Text("STRIKER BATSMAN 1 PROFILE", fontSize = 10.sp, fontWeight = FontWeight.ExtraBold, color = BoldPrimaryGreen)
                                    Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                        OutlinedTextField(
                                            value = inputB1Name,
                                            onValueChange = { inputB1Name = it },
                                            label = { Text("Name", fontSize = 10.sp) },
                                            modifier = Modifier.weight(1.5f).testTag("input_batsman1_name"),
                                            colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = BoldPrimaryGreen),
                                            singleLine = true
                                        )
                                        OutlinedTextField(
                                            value = inputB1Role,
                                            onValueChange = { inputB1Role = it },
                                            label = { Text("Tactical Role", fontSize = 10.sp) },
                                            modifier = Modifier.weight(1.5f).testTag("input_batsman1_role"),
                                            colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = BoldPrimaryGreen),
                                            singleLine = true
                                        )
                                    }
                                    Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                        OutlinedTextField(
                                            value = inputB1Hand,
                                            onValueChange = { inputB1Hand = it },
                                            label = { Text("Batting Style", fontSize = 10.sp) },
                                            modifier = Modifier.weight(1f).testTag("input_batsman1_hand"),
                                            colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = BoldPrimaryGreen),
                                            singleLine = true
                                        )
                                        OutlinedTextField(
                                            value = inputB1Jersey,
                                            onValueChange = { inputB1Jersey = it },
                                            label = { Text("Jersey #", fontSize = 10.sp) },
                                            modifier = Modifier.weight(0.6f).testTag("input_batsman1_jersey"),
                                            colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = BoldPrimaryGreen),
                                            singleLine = true
                                        )
                                        OutlinedTextField(
                                            value = inputB1Age,
                                            onValueChange = { inputB1Age = it },
                                            label = { Text("Age", fontSize = 10.sp) },
                                            modifier = Modifier.weight(0.6f).testTag("input_batsman1_age"),
                                            colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = BoldPrimaryGreen),
                                            singleLine = true
                                        )
                                    }

                                    Divider(color = BorderGrey, thickness = 1.dp, modifier = Modifier.padding(vertical = 4.dp))

                                    // Batter 2 Profile
                                    Text("NON-STRIKER BATSMAN 2 PROFILE", fontSize = 10.sp, fontWeight = FontWeight.ExtraBold, color = BoldPrimaryGreen)
                                    Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                        OutlinedTextField(
                                            value = inputB2Name,
                                            onValueChange = { inputB2Name = it },
                                            label = { Text("Name", fontSize = 10.sp) },
                                            modifier = Modifier.weight(1.5f).testTag("input_batsman2_name"),
                                            colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = BoldPrimaryGreen),
                                            singleLine = true
                                        )
                                        OutlinedTextField(
                                            value = inputB2Role,
                                            onValueChange = { inputB2Role = it },
                                            label = { Text("Tactical Role", fontSize = 10.sp) },
                                            modifier = Modifier.weight(1.5f).testTag("input_batsman2_role"),
                                            colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = BoldPrimaryGreen),
                                            singleLine = true
                                        )
                                    }
                                    Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                        OutlinedTextField(
                                            value = inputB2Hand,
                                            onValueChange = { inputB2Hand = it },
                                            label = { Text("Batting Style", fontSize = 10.sp) },
                                            modifier = Modifier.weight(1f).testTag("input_batsman2_hand"),
                                            colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = BoldPrimaryGreen),
                                            singleLine = true
                                        )
                                        OutlinedTextField(
                                            value = inputB2Jersey,
                                            onValueChange = { inputB2Jersey = it },
                                            label = { Text("Jersey #", fontSize = 10.sp) },
                                            modifier = Modifier.weight(0.6f).testTag("input_batsman2_jersey"),
                                            colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = BoldPrimaryGreen),
                                            singleLine = true
                                        )
                                        OutlinedTextField(
                                            value = inputB2Age,
                                            onValueChange = { inputB2Age = it },
                                            label = { Text("Age", fontSize = 10.sp) },
                                            modifier = Modifier.weight(0.6f).testTag("input_batsman2_age"),
                                            colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = BoldPrimaryGreen),
                                            singleLine = true
                                        )
                                    }
                                }
                            }
                            2 -> { // BOWLER
                                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                    Text("ACTIVE BOWLER PROFILE", fontSize = 10.sp, fontWeight = FontWeight.ExtraBold, color = BoldPrimaryGreen)
                                    Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                        OutlinedTextField(
                                            value = inputBowler,
                                            onValueChange = { inputBowler = it },
                                            label = { Text("Bowler Name", fontSize = 10.sp) },
                                            modifier = Modifier.weight(1.5f).testTag("input_bowler_key"),
                                            colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = BoldPrimaryGreen),
                                            singleLine = true
                                        )
                                        OutlinedTextField(
                                            value = inputBowlerRole,
                                            onValueChange = { inputBowlerRole = it },
                                            label = { Text("Bowling Role", fontSize = 10.sp) },
                                            modifier = Modifier.weight(1.5f).testTag("input_bowler_role"),
                                            colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = BoldPrimaryGreen),
                                            singleLine = true
                                        )
                                    }
                                    Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                        OutlinedTextField(
                                            value = inputBowlerHand,
                                            onValueChange = { inputBowlerHand = it },
                                            label = { Text("Bowling Hand & Style", fontSize = 10.sp) },
                                            modifier = Modifier.weight(1.2f).testTag("input_bowler_hand"),
                                            colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = BoldPrimaryGreen),
                                            singleLine = true
                                        )
                                        OutlinedTextField(
                                            value = inputBowlerJersey,
                                            onValueChange = { inputBowlerJersey = it },
                                            label = { Text("Jersey #", fontSize = 10.sp) },
                                            modifier = Modifier.weight(0.6f).testTag("input_bowler_jersey"),
                                            colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = BoldPrimaryGreen),
                                            singleLine = true
                                        )
                                        OutlinedTextField(
                                            value = inputBowlerAge,
                                            onValueChange = { inputBowlerAge = it },
                                            label = { Text("Age", fontSize = 10.sp) },
                                            modifier = Modifier.weight(0.6f).testTag("input_bowler_age"),
                                            colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = BoldPrimaryGreen),
                                            singleLine = true
                                        )
                                    }
                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(14.dp))

                        Button(
                            onClick = {
                                val tVal = inputTarget.toIntOrNull() ?: 184
                                val oVal = inputOvers.toIntOrNull() ?: 20
                                viewModel.updatePlayerDetails(
                                    batsman1 = inputB1Name,
                                    batsman1Role = inputB1Role,
                                    batsman1Hand = inputB1Hand,
                                    batsman1Jersey = inputB1Jersey,
                                    batsman1Age = inputB1Age,
                                    
                                    batsman2 = inputB2Name,
                                    batsman2Role = inputB2Role,
                                    batsman2Hand = inputB2Hand,
                                    batsman2Jersey = inputB2Jersey,
                                    batsman2Age = inputB2Age,
                                    
                                    bowler = inputBowler,
                                    bowlerRole = inputBowlerRole,
                                    bowlerHand = inputBowlerHand,
                                    bowlerJersey = inputBowlerJersey,
                                    bowlerAge = inputBowlerAge,
                                    
                                    target = tVal,
                                    totalOvers = oVal,
                                    
                                    battingTeam = inputBattingTeam,
                                    bowlingTeam = inputBowlingTeam,
                                    pitch = inputPitch,
                                    weather = inputWeather
                                )
                                focusManager.clearFocus()
                                editMode = false
                            },
                            colors = ButtonDefaults.buttonColors(
                                containerColor = BoldPrimaryGreen,
                                contentColor = Color.White
                            ),
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("save_settings_button")
                        ) {
                            Text("Save Configurations & Real-Time Sync", fontWeight = FontWeight.Black, fontSize = 12.sp)
                        }
                    }
                }
            }

            // Real-Time Score Board Display Area (Accented Mint green matching exact Bold Design Theme)
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("scoreboard_card"),
                shape = RoundedCornerShape(32.dp),
                colors = CardDefaults.cardColors(containerColor = AccentMintGreen),
                elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
            ) {
                Column(
                    modifier = Modifier.padding(18.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    // Match-up Teams, Pitch and Weather Information Bar
                    Row(
                        modifier = Modifier.fillMaxWidth().padding(bottom = 4.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "${state.battingTeamName} vs ${state.bowlingTeamName}",
                            fontWeight = FontWeight.Black,
                            fontSize = 14.sp,
                            color = BoldPrimaryGreen,
                            maxLines = 1
                        )
                        Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                            // Weather Badge
                            Box(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(6.dp))
                                    .background(Color.White.copy(alpha = 0.5f))
                                    .padding(horizontal = 6.dp, vertical = 2.dp)
                            ) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(2.dp)
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.Info,
                                        contentDescription = "Weather condition",
                                        tint = SecondaryText,
                                        modifier = Modifier.size(10.dp)
                                    )
                                    Text(
                                        text = state.weatherCondition,
                                        fontSize = 8.5.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = SecondaryText
                                    )
                                }
                            }
                            // Pitch Badge
                            Box(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(6.dp))
                                    .background(Color.White.copy(alpha = 0.5f))
                                    .padding(horizontal = 6.dp, vertical = 2.dp)
                            ) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(2.dp)
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.LocationOn,
                                        contentDescription = "Pitch behavior",
                                        tint = SecondaryText,
                                        modifier = Modifier.size(10.dp)
                                    )
                                    Text(
                                        text = state.pitchType,
                                        fontSize = 8.5.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = SecondaryText
                                    )
                                }
                            }
                        }
                    }

                    // Soft separating line matching `#BFC9BA` from layout specs
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(1.dp)
                            .background(CoolLineColor.copy(alpha = 0.6f))
                    )

                    // Headline headers with extreme typography contrasts
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column {
                            Text(
                                text = "TARGET CHASE",
                                fontWeight = FontWeight.Bold,
                                fontSize = 11.sp,
                                color = SecondaryText,
                                letterSpacing = 1.5.sp
                            )
                            Text(
                                text = "${state.target}",
                                fontSize = 28.sp,
                                fontWeight = FontWeight.Black,
                                color = DarkText,
                                modifier = Modifier.testTag("target_text")
                            )
                        }

                        Column(horizontalAlignment = Alignment.End) {
                            Text(
                                text = "TOTAL OVERS",
                                fontWeight = FontWeight.Bold,
                                fontSize = 11.sp,
                                color = SecondaryText,
                                letterSpacing = 1.5.sp
                            )
                            Row(verticalAlignment = Alignment.Bottom) {
                                Text(
                                    text = "${state.totalOversFormatted}",
                                    fontSize = 28.sp,
                                    fontWeight = FontWeight.Black,
                                    color = DarkText,
                                    modifier = Modifier.testTag("total_overs_text")
                                )
                                Text(
                                    text = " / ${state.totalScheduledOvers}",
                                    fontSize = 14.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = SecondaryText
                                )
                            }
                        }
                    }

                    // Soft separating line matching `#BFC9BA` from layout specs
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(1.dp)
                            .background(CoolLineColor)
                    )

                    // Large bold Runs & wickets with CRR
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(
                                text = "${state.runs}",
                                fontSize = 58.sp,
                                fontWeight = FontWeight.Black,
                                color = DarkText,
                                letterSpacing = (-2).sp,
                                modifier = Modifier.testTag("runs_text")
                            )
                            Text(
                                text = "/",
                                fontSize = 42.sp,
                                fontWeight = FontWeight.Black,
                                color = SecondaryText,
                                modifier = Modifier.padding(horizontal = 4.dp)
                            )
                            Text(
                                text = "${state.wickets}",
                                fontSize = 58.sp,
                                fontWeight = FontWeight.Black,
                                color = DarkText,
                                modifier = Modifier.testTag("wickets_text")
                            )
                        }

                        // Big prominent bold CRR Badge
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(12.dp))
                                .background(BoldPrimaryGreen)
                                .padding(horizontal = 12.dp, vertical = 6.dp)
                        ) {
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                Text(
                                    text = "CRR",
                                    fontSize = 9.sp,
                                    fontWeight = FontWeight.ExtraBold,
                                    color = ThemeBgColor
                                )
                                Text(
                                    text = String.format("%.2f", state.crr),
                                    fontSize = 16.sp,
                                    fontWeight = FontWeight.Black,
                                    color = Color.White,
                                    modifier = Modifier.testTag("run_rate_text")
                                )
                            }
                        }
                    }

                    // Progress Bar towards Target
                    val progressRatio = (state.runs.toFloat() / state.target.toFloat()).coerceIn(0f, 1f)
                    LinearProgressIndicator(
                        progress = { progressRatio },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(6.dp)
                            .clip(RoundedCornerShape(3.dp)),
                        color = BoldPrimaryGreen,
                        trackColor = CoolLineColor
                    )

                    // Extras split (Wide and No Balls very prominent and cleanly labeled)
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                            Column {
                                Text(
                                    text = "WIDES",
                                    fontSize = 9.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = SecondaryText,
                                    letterSpacing = 1.sp
                                )
                                Text(
                                    text = String.format("%02d", state.wideBallsCount),
                                    fontSize = 15.sp,
                                    fontWeight = FontWeight.Black,
                                    color = DarkText,
                                    modifier = Modifier.testTag("wide_balls_count_text")
                                )
                            }
                            Column {
                                Text(
                                    text = "NO BALLS",
                                    fontSize = 9.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = SecondaryText,
                                    letterSpacing = 1.sp
                                )
                                Text(
                                    text = String.format("%02d", state.noBallsCount),
                                    fontSize = 15.sp,
                                    fontWeight = FontWeight.Black,
                                    color = DarkText,
                                    modifier = Modifier.testTag("no_balls_count_text")
                                )
                            }
                            Column {
                                Text(
                                    text = "EXTRAS",
                                    fontSize = 9.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = SecondaryText,
                                    letterSpacing = 1.sp
                                )
                                Text(
                                    text = String.format("%02d", state.totalExtras),
                                    fontSize = 15.sp,
                                    fontWeight = FontWeight.Black,
                                    color = SecondaryText
                                )
                            }
                        }

                        // Required run rate or dynamic alerts
                        Column(horizontalAlignment = Alignment.End) {
                            Text(
                                text = "REQ. RUN RATE",
                                fontSize = 9.sp,
                                fontWeight = FontWeight.Bold,
                                color = SecondaryText,
                                letterSpacing = 1.sp
                            )
                            Text(
                                text = if (state.rrr > 60.0) "99.9+" else String.format("%.2f", state.rrr),
                                fontSize = 16.sp,
                                fontWeight = FontWeight.Black,
                                color = BoldPrimaryGreen,
                                modifier = Modifier.testTag("req_run_rate_text")
                            )
                        }
                    }

                    // Free Hit Notification Badge
                    if (state.isFreeHit) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(8.dp))
                                .background(WarningOrange)
                                .padding(horizontal = 10.dp, vertical = 4.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = "⚡ FREE HIT ACTIVE! BATSMAN CANNOT BE CAUGHT OUT ⚡",
                                fontSize = 10.sp,
                                color = Color.White,
                                fontWeight = FontWeight.Black,
                                letterSpacing = 0.5.sp
                            )
                        }
                    }

                    // Live score board status ticker
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(12.dp))
                            .background(Color.White)
                            .padding(10.dp)
                    ) {
                        Text(
                            text = state.matchSummary,
                            color = DarkText,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.ExtraBold,
                            textAlign = TextAlign.Center,
                            modifier = Modifier.fillMaxWidth()
                        )
                    }
                }
            }

            // CRICKETERS STRIKE RATE PANEL (Visual styling matching clean, elegant cards with rounded-[32px])
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(32.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                border = BorderStroke(1.dp, BorderGrey)
            ) {
                Column(modifier = Modifier.padding(20.dp)) {
                    // Strike rates block content header
                    val currentStriker = if (state.currentStrikerIs1) state.batsman1Name else state.batsman2Name
                    val currentStrikerRuns = if (state.currentStrikerIs1) state.batsman1Runs else state.batsman2Runs
                    val currentStrikerBalls = if (state.currentStrikerIs1) state.batsman1Balls else state.batsman2Balls
                    val currentStrikerSR = if (currentStrikerBalls > 0) (currentStrikerRuns.toDouble() / currentStrikerBalls * 100.0) else 0.0

                    val currentStrikerRole = if (state.currentStrikerIs1) state.batsman1Role else state.batsman2Role
                    val currentStrikerHand = if (state.currentStrikerIs1) state.batsman1Hand else state.batsman2Hand
                    val currentStrikerJersey = if (state.currentStrikerIs1) state.batsman1Jersey else state.batsman2Jersey
                    val currentStrikerAge = if (state.currentStrikerIs1) state.batsman1Age else state.batsman2Age

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column {
                            Text(
                                text = currentStriker,
                                fontSize = 22.sp,
                                fontWeight = FontWeight.Black,
                                color = DarkText,
                                modifier = Modifier.testTag(if (state.currentStrikerIs1) "batsman1_name_text" else "batsman2_name_text")
                            )
                            Text(
                                text = "STRIKER • #$currentStrikerJersey • Age: $currentStrikerAge",
                                fontSize = 10.sp,
                                fontWeight = FontWeight.ExtraBold,
                                color = BoldPrimaryGreen,
                                letterSpacing = 1.0.sp
                            )
                            Text(
                                text = "$currentStrikerRole ($currentStrikerHand)",
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Bold,
                                color = SecondaryText
                            )
                        }

                        Column(horizontalAlignment = Alignment.End) {
                            Row(verticalAlignment = Alignment.Bottom) {
                                Text(
                                    text = "$currentStrikerRuns",
                                    fontSize = 24.sp,
                                    fontWeight = FontWeight.Black,
                                    color = DarkText
                                )
                                Text(
                                    text = " ($currentStrikerBalls)",
                                    fontSize = 14.sp,
                                    fontWeight = FontWeight.Medium,
                                    color = SecondaryText
                                )
                            }
                            Text(
                                text = "SR: ${String.format("%.1f", currentStrikerSR)}",
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Black,
                                color = SecondaryText,
                                modifier = Modifier.testTag(if (state.currentStrikerIs1) "batsman1_strike_rate" else "batsman2_strike_rate")
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(14.dp))

                    // Grid details block for non-striker and active bowler as requested (uses '#F1F3ED')
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        // Batter 2 stats block
                        val nonStriker = if (state.currentStrikerIs1) state.batsman2Name else state.batsman1Name
                        val nonStrikerRuns = if (state.currentStrikerIs1) state.batsman2Runs else state.batsman1Runs
                        val nonStrikerBalls = if (state.currentStrikerIs1) state.batsman2Balls else state.batsman1Balls
                        val nonStrikerSR = if (nonStrikerBalls > 0) (nonStrikerRuns.toDouble() / nonStrikerBalls * 100.0) else 0.0

                        val nonStrikerRole = if (state.currentStrikerIs1) state.batsman2Role else state.batsman1Role
                        val nonStrikerHand = if (state.currentStrikerIs1) state.batsman2Hand else state.batsman1Hand
                        val nonStrikerJersey = if (state.currentStrikerIs1) state.batsman2Jersey else state.batsman1Jersey
                        val nonStrikerAge = if (state.currentStrikerIs1) state.batsman2Age else state.batsman1Age

                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .clip(RoundedCornerShape(16.dp))
                                .background(LightGreyHighlight)
                                .padding(12.dp)
                        ) {
                            Column {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(
                                        text = "BATTER • #$nonStrikerJersey",
                                        fontSize = 8.sp,
                                        fontWeight = FontWeight.ExtraBold,
                                        color = SecondaryText
                                    )
                                    Text(
                                        text = "$nonStrikerAge yrs",
                                        fontSize = 8.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = SecondaryText
                                    )
                                }
                                Spacer(modifier = Modifier.height(2.dp))
                                Text(
                                    text = nonStriker,
                                    fontSize = 13.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = DarkText,
                                    maxLines = 1,
                                    modifier = Modifier.testTag(if (!state.currentStrikerIs1) "batsman1_name_text" else "batsman2_name_text")
                                )
                                Text(
                                    text = "$nonStrikerRole ($nonStrikerHand)",
                                    fontSize = 8.5.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = SecondaryText,
                                    maxLines = 1
                                )
                                Row(verticalAlignment = Alignment.Bottom) {
                                    Text(
                                        text = "$nonStrikerRuns($nonStrikerBalls)",
                                        fontSize = 14.sp,
                                        fontWeight = FontWeight.Black,
                                        color = DarkText
                                    )
                                    Spacer(modifier = Modifier.width(4.dp))
                                    Text(
                                        text = "SR ${String.format("%.0f", nonStrikerSR)}",
                                        fontSize = 10.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = SecondaryText,
                                        modifier = Modifier.testTag(if (!state.currentStrikerIs1) "batsman1_strike_rate" else "batsman2_strike_rate")
                                    )
                                }
                            }
                        }

                        // Bowler stats block
                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .clip(RoundedCornerShape(16.dp))
                                .background(LightGreyHighlight)
                                .padding(12.dp)
                        ) {
                            Column {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(
                                        text = "BOWLER • #${state.bowlerJersey}",
                                        fontSize = 8.sp,
                                        fontWeight = FontWeight.ExtraBold,
                                        color = SecondaryText
                                    )
                                    Text(
                                        text = "${state.bowlerAge} yrs",
                                        fontSize = 8.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = SecondaryText
                                    )
                                }
                                Spacer(modifier = Modifier.height(2.dp))
                                Text(
                                    text = state.bowlerName,
                                    fontSize = 13.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = DarkText,
                                    maxLines = 1
                                )
                                Text(
                                    text = "${state.bowlerRole} (${state.bowlerHand})",
                                    fontSize = 8.5.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = SecondaryText,
                                    maxLines = 1
                                )
                                val bOvers = state.bowlerOversBowled / 6
                                val bBalls = state.bowlerOversBowled % 6
                                val bEcon = if (state.bowlerOversBowled > 0) (state.bowlerRunsConceded.toDouble() / (state.bowlerOversBowled.toDouble() / 6.0)) else 0.0
                                Row(verticalAlignment = Alignment.Bottom) {
                                    Text(
                                        text = "W:${state.bowlerWickets} (${bOvers}.${bBalls})",
                                        fontSize = 14.sp,
                                        fontWeight = FontWeight.Black,
                                        color = DangerRed
                                    )
                                    Spacer(modifier = Modifier.width(4.dp))
                                    Text(
                                        text = "EC ${String.format("%.1f", bEcon)}",
                                        fontSize = 10.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = SecondaryText
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // SIMULATION CONTROL ACTION BUTTONS OR TROPHY CARD IN MATCH FINISH
            if (state.isMatchFinished) {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("trophy_win_card"),
                    shape = RoundedCornerShape(24.dp),
                    colors = CardDefaults.cardColors(containerColor = AccentMintGreen.copy(alpha = 0.4f)),
                    border = BorderStroke(2.dp, BoldPrimaryGreen)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(20.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(
                            text = "🏆 CHAMPIONS 🏆",
                            fontSize = 26.sp,
                            fontWeight = FontWeight.Black,
                            color = WarningOrange,
                            letterSpacing = 1.sp
                        )
                        
                        Text(
                            text = state.winningTeam,
                            fontSize = 30.sp,
                            fontWeight = FontWeight.Black,
                            color = DarkText,
                            textAlign = TextAlign.Center
                        )
                        
                        Text(
                            text = "Won by ${state.winMargin}! 🎉",
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Black,
                            color = BoldPrimaryGreen,
                            textAlign = TextAlign.Center
                        )
                        
                        Spacer(modifier = Modifier.height(4.dp))
                        
                        Button(
                            onClick = {
                                isAutoPlaying = false
                                viewModel.resetMatch()
                            },
                            colors = ButtonDefaults.buttonColors(containerColor = BoldPrimaryGreen),
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.Refresh,
                                contentDescription = "Play Again",
                                tint = Color.White,
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = "PLAY ANOTHER MATCH",
                                fontWeight = FontWeight.Bold,
                                fontSize = 12.sp,
                                color = Color.White
                            )
                        }
                    }
                }
            } else {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = LightGreyHighlight)
                ) {
                    Column(modifier = Modifier.padding(12.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "LIVE BALL-BY-BALL SIMULATION",
                                fontWeight = FontWeight.ExtraBold,
                                color = BoldPrimaryGreen,
                                fontSize = 11.sp,
                                letterSpacing = 0.5.sp
                            )
                            
                            // Auto-Play Simulator Row Toggles
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                modifier = Modifier.clickable { isAutoPlaying = !isAutoPlaying }
                            ) {
                                Text(
                                    text = if (isAutoPlaying) "SIMULATING MATCH..." else "AUTO-PLAY MATCH",
                                    color = if (isAutoPlaying) BoldPrimaryGreen else SecondaryText,
                                    fontSize = 10.sp,
                                    fontWeight = FontWeight.Bold
                                )
                                Spacer(modifier = Modifier.width(4.dp))
                                Switch(
                                    checked = isAutoPlaying,
                                    onCheckedChange = { isAutoPlaying = it },
                                    modifier = Modifier
                                        .scaleHeightWidth(0.55f)
                                        .testTag("auto_play_switch"),
                                    colors = SwitchDefaults.colors(
                                        checkedThumbColor = Color.White,
                                        checkedTrackColor = BoldPrimaryGreen,
                                        uncheckedThumbColor = Color.LightGray,
                                        uncheckedTrackColor = BorderGrey
                                    )
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(6.dp))

                        // Outcome grids (Row 1)
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            val row1 = listOf("0 Runs", "1 Run", "2 Runs", "3 Runs")
                            row1.forEach { item ->
                                Button(
                                    onClick = {
                                        isAutoPlaying = false
                                        viewModel.deliverBall(item)
                                    },
                                    contentPadding = PaddingValues(horizontal = 4.dp, vertical = 2.dp),
                                    colors = ButtonDefaults.buttonColors(
                                        containerColor = Color.White,
                                        contentColor = DarkText
                                    ),
                                    shape = RoundedCornerShape(8.dp),
                                    border = BorderStroke(1.dp, BorderGrey),
                                    modifier = Modifier
                                        .weight(1f)
                                        .testTag(getBallButtonTag(item))
                                ) {
                                    Text(
                                        text = item.replace(" Runs", "R").replace(" Run", "R"),
                                        fontSize = 11.sp,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(4.dp))

                        // Outcome grids (Row 2: Major outcomes and boundaries)
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            val outcomes = listOf(
                                Pair("FOUR", "FOUR 🏏"),
                                Pair("SIX", "SIX 🔥"),
                                Pair("WICKET", "WKT 🔴"),
                                Pair("Wide", "WD ↔️"),
                                Pair("No Ball", "NB 🚫")
                            )
                            outcomes.forEach { (outcomeId, label) ->
                                val isPrimary = outcomeId == "FOUR" || outcomeId == "SIX"
                                val isWkt = outcomeId == "WICKET"
                                
                                val btnColor = when {
                                    isPrimary -> BoldPrimaryGreen
                                    isWkt -> DangerRed
                                    else -> WarningOrange
                                }
                                
                                Button(
                                    onClick = {
                                        isAutoPlaying = false
                                        viewModel.deliverBall(outcomeId)
                                    },
                                    contentPadding = PaddingValues(horizontal = 2.dp, vertical = 2.dp),
                                    colors = ButtonDefaults.buttonColors(
                                        containerColor = btnColor,
                                        contentColor = Color.White
                                    ),
                                    shape = RoundedCornerShape(8.dp),
                                    modifier = Modifier
                                        .weight(1f)
                                        .testTag(getBallButtonTag(outcomeId))
                                ) {
                                    Text(
                                        text = label,
                                        fontSize = 11.sp,
                                        fontWeight = FontWeight.ExtraBold,
                                        maxLines = 1
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // REAL-TIME COMMMENTARY FEED CONTAINER (Clean, high-contrast Bold layout)
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1.5f)
                    .padding(bottom = 12.dp)
                    .testTag("commentary_card"),
                shape = RoundedCornerShape(32.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                border = BorderStroke(1.dp, BorderGrey)
            ) {
                Column(modifier = Modifier.padding(18.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Live Match Commentary Timeline",
                            fontWeight = FontWeight.Black,
                            color = DarkText,
                            fontSize = 13.sp
                        )
                        
                        if (state.isGeneratingCommentary) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                CircularProgressIndicator(
                                    modifier = Modifier.size(10.dp),
                                    strokeWidth = 1.5.dp,
                                    color = BoldPrimaryGreen
                                )
                                Text(
                                    text = "Gemini writing...",
                                    fontSize = 10.sp,
                                    color = BoldPrimaryGreen,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        } else {
                            Text(
                                text = "Live commentary feeds synced",
                                fontSize = 10.sp,
                                color = SecondaryText,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    if (state.history.isEmpty()) {
                        Box(
                            modifier = Modifier.fillMaxSize(),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = "Deliver a ball above or activate Auto-Play to stream live ball-by-ball commentary generated by Gemini AI!",
                                color = SecondaryText,
                                fontSize = 12.sp,
                                textAlign = TextAlign.Center,
                                modifier = Modifier
                                    .padding(16.dp)
                                    .testTag("empty_history_text")
                            )
                        }
                    } else {
                        LazyColumn(
                            verticalArrangement = Arrangement.spacedBy(8.dp),
                            modifier = Modifier
                                .fillMaxSize()
                                .testTag("commentary_feed")
                        ) {
                            items(state.history, key = { it.id }) { item ->
                                CommentaryRow(item = item)
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun CommentaryRow(item: CommentaryItem) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .background(LightGreyHighlight)
            .padding(12.dp),
        horizontalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        // Over.Ball notation circular badge
        Box(
            modifier = Modifier
                .size(38.dp)
                .clip(CircleShape)
                .background(BoldPrimaryGreen)
                .align(Alignment.CenterVertically),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "${item.over}.${item.ball}",
                fontWeight = FontWeight.Black,
                fontSize = 11.sp,
                color = Color.White
            )
        }

        Column(modifier = Modifier.weight(1f)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Ball event summary
                Text(
                    text = item.summary,
                    fontWeight = FontWeight.Black,
                    fontSize = 12.sp,
                    color = getSummaryLabelColor(item.summary)
                )
                
                // Gemini Badge indicating AI generation
                if (item.isAiGenerated) {
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(6.dp))
                            .background(Color(0xFFFFF2D0))
                            .border(BorderStroke(1.dp, Color(0xFFF0C240)), RoundedCornerShape(6.dp))
                            .padding(horizontal = 6.dp, vertical = 2.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(2.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.Star,
                                contentDescription = "Gemini",
                                tint = WarningOrange,
                                modifier = Modifier.size(10.dp)
                            )
                            Text(
                                text = "Gemini AI",
                                fontSize = 8.sp,
                                color = WarningOrange,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(4.dp))

            // The commentary text style
            Text(
                text = item.text,
                color = DarkText,
                fontSize = 13.sp,
                lineHeight = 18.sp,
                fontWeight = FontWeight.Medium
            )
        }
    }
}

// Utility styling functions
fun getSummaryLabelColor(summary: String): Color {
    return when {
        summary.contains("SIX") -> WarningOrange
        summary.contains("FOUR") -> BoldPrimaryGreen
        summary.contains("OUT") || summary.contains("WICKET") -> DangerRed
        summary.contains("No Ball") || summary.contains("Wide") -> WarningOrange
        else -> DarkText
    }
}

fun getBallButtonTag(outcomeId: String): String {
    return when (outcomeId) {
        "0 Runs" -> "deliver_zero_button"
        "1 Run" -> "deliver_one_button"
        "2 Runs" -> "deliver_two_button"
        "3 Runs" -> "deliver_three_button"
        "FOUR" -> "deliver_four_button"
        "SIX" -> "deliver_six_button"
        "WICKET" -> "deliver_wicket_button"
        "Wide" -> "deliver_wide_button"
        "No Ball" -> "deliver_noball_button"
        else -> "deliver_${outcomeId.lowercase()}_button"
    }
}

fun OrangeRedBorder(): Color = DangerRed

// Custom Modifier extension to scale heights/widths of standard controls like Switch
fun Modifier.scaleHeightWidth(scale: Float): Modifier = this.then(
    Modifier.size(width = (52 * scale).dp, height = (32 * scale).dp)
)
