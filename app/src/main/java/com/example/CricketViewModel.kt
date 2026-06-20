package com.example

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class CricketViewModel : ViewModel() {
    private val _state = MutableStateFlow(MatchState(history = MatchEngine.getInitialHistory()))
    val state: StateFlow<MatchState> = _state.asStateFlow()

    private val batsmanQueue = listOf(
        "Prince Kumar", "Virat Kohli", "Rohit Sharma", "MS Dhoni", "K.L. Rahul", 
        "Suryakumar Yadav", "Rishabh Pant", "Hardik Pandya", "Shubman Gill", "Y. Jaiswal"
    )
    private var queueIndex = 0

    private fun getNextBatsmanName(active1: String, active2: String): String {
        var candidate = batsmanQueue[queueIndex]
        while (candidate.contains(active1) || active1.contains(candidate) || 
               candidate.contains(active2) || active2.contains(candidate)) {
            queueIndex = (queueIndex + 1) % batsmanQueue.size
            candidate = batsmanQueue[queueIndex]
        }
        queueIndex = (queueIndex + 1) % batsmanQueue.size
        return candidate
    }

    fun updatePlayerDetails(
        batsman1: String,
        batsman1Role: String = "Aggressive Opener",
        batsman1Hand: String = "Right-Handed",
        batsman1Jersey: String = "45",
        batsman1Age: String = "26",
        
        batsman2: String,
        batsman2Role: String = "Steady Anchor",
        batsman2Hand: String = "Left-Handed",
        batsman2Jersey: String = "18",
        batsman2Age: String = "24",
        
        bowler: String,
        bowlerRole: String = "Yorker/Death Bowler",
        bowlerHand: String = "Right-Arm Fast",
        bowlerJersey: String = "93",
        bowlerAge: String = "30",
        
        target: Int,
        totalOvers: Int,
        
        battingTeam: String = "PRINCE XI",
        bowlingTeam: String = "AUSTRALIA XI",
        pitch: String = "Hard Flat Road",
        weather: String = "Sunny & Warm"
    ) {
        _state.update {
            it.copy(
                batsman1Name = batsman1,
                batsman1Role = batsman1Role,
                batsman1Hand = batsman1Hand,
                batsman1Jersey = batsman1Jersey,
                batsman1Age = batsman1Age,
                
                batsman2Name = batsman2,
                batsman2Role = batsman2Role,
                batsman2Hand = batsman2Hand,
                batsman2Jersey = batsman2Jersey,
                batsman2Age = batsman2Age,
                
                bowlerName = bowler,
                bowlerRole = bowlerRole,
                bowlerHand = bowlerHand,
                bowlerJersey = bowlerJersey,
                bowlerAge = bowlerAge,
                
                target = target,
                totalScheduledOvers = totalOvers,
                
                battingTeamName = battingTeam,
                bowlingTeamName = bowlingTeam,
                pitchType = pitch,
                weatherCondition = weather,
                
                matchSummary = "Match configurations & conditions updated! Live feedback active."
            )
        }
    }

    fun updateCommentaryStyle(style: String) {
        _state.update {
            it.copy(commentatorStyle = style)
        }
    }

    fun resetMatch() {
        _state.value = MatchState(
            batsman1Name = "Prashant 'Prince' Kumar",
            batsman1Runs = 42,
            batsman1Balls = 20,
            batsman2Name = "Aarav Sharma",
            batsman2Runs = 28,
            batsman2Balls = 18,
            currentStrikerIs1 = true,
            bowlerName = "Jasprit Bumrah",
            bowlerOversBowled = 20,
            bowlerRunsConceded = 24,
            bowlerWickets = 1,
            runs = 138,
            wickets = 3,
            totalLegalBalls = 86,
            isMatchFinished = false,
            matchSummary = "Match reset! PrinceCricket stands strong.",
            history = MatchEngine.getInitialHistory()
        )
    }

    fun deliverBall(outcome: String) {
        val s = _state.value
        if (s.isMatchFinished) return

        _state.update { it.copy(isGeneratingCommentary = true) }

        var runs = s.runs
        var wickets = s.wickets
        var totalLegalBalls = s.totalLegalBalls

        var b1Runs = s.batsman1Runs
        var b1Balls = s.batsman1Balls
        var b1Fours = s.batsman1Fours
        var b1Sixes = s.batsman1Sixes

        var b2Runs = s.batsman2Runs
        var b2Balls = s.batsman2Balls
        var b2Fours = s.batsman2Fours
        var b2Sixes = s.batsman2Sixes

        var strikerIs1 = s.currentStrikerIs1

        var bowlerBgBalls = s.bowlerOversBowled
        var bowlerRuns = s.bowlerRunsConceded
        var bowlerWkts = s.bowlerWickets

        var wides = s.wideBallsCount
        var noBalls = s.noBallsCount
        val others = s.otherExtrasCount

        var isFreeHit = s.isFreeHit
        var nextFreeHit = false

        var summaryText = ""

        when (outcome) {
            "0 Runs" -> {
                summaryText = "Dot Ball 🔴"
                totalLegalBalls += 1
                bowlerBgBalls += 1
                if (strikerIs1) {
                    b1Balls += 1
                } else {
                    b2Balls += 1
                }
                isFreeHit = false
            }
            "1 Run" -> {
                summaryText = "1 Run"
                totalLegalBalls += 1
                bowlerBgBalls += 1
                runs += 1
                bowlerRuns += 1
                if (strikerIs1) {
                    b1Runs += 1
                    b1Balls += 1
                } else {
                    b2Runs += 1
                    b2Balls += 1
                }
                strikerIs1 = !strikerIs1
                isFreeHit = false
            }
            "2 Runs" -> {
                summaryText = "2 Runs"
                totalLegalBalls += 1
                bowlerBgBalls += 1
                runs += 2
                bowlerRuns += 2
                if (strikerIs1) {
                    b1Runs += 2
                    b1Balls += 1
                } else {
                    b2Runs += 2
                    b2Balls += 1
                }
                isFreeHit = false
            }
            "3 Runs" -> {
                summaryText = "3 Runs"
                totalLegalBalls += 1
                bowlerBgBalls += 1
                runs += 3
                bowlerRuns += 3
                if (strikerIs1) {
                    b1Runs += 3
                    b1Balls += 1
                } else {
                    b2Runs += 3
                    b2Balls += 1
                }
                strikerIs1 = !strikerIs1
                isFreeHit = false
            }
            "FOUR" -> {
                summaryText = "FOUR 🏏"
                totalLegalBalls += 1
                bowlerBgBalls += 1
                runs += 4
                bowlerRuns += 4
                if (strikerIs1) {
                    b1Runs += 4
                    b1Balls += 1
                    b1Fours += 1
                } else {
                    b2Runs += 4
                    b2Balls += 1
                    b2Fours += 1
                }
                isFreeHit = false
            }
            "SIX" -> {
                summaryText = "SIX 🔥"
                totalLegalBalls += 1
                bowlerBgBalls += 1
                runs += 6
                bowlerRuns += 6
                if (strikerIs1) {
                    b1Runs += 6
                    b1Balls += 1
                    b1Sixes += 1
                } else {
                    b2Runs += 6
                    b2Balls += 1
                    b2Sixes += 1
                }
                isFreeHit = false
            }
            "WICKET" -> {
                if (isFreeHit) {
                    summaryText = "No-out (Free Hit!) 🛡️"
                    totalLegalBalls += 1
                    bowlerBgBalls += 1
                    if (strikerIs1) {
                        b1Balls += 1
                    } else {
                        b2Balls += 1
                    }
                    isFreeHit = false
                } else {
                    summaryText = "OUT! 🔴"
                    totalLegalBalls += 1
                    bowlerBgBalls += 1
                    wickets += 1
                    bowlerWkts += 1
                    if (strikerIs1) {
                        b1Balls += 1
                    } else {
                        b2Balls += 1
                    }
                    isFreeHit = false
                }
            }
            "Wide" -> {
                summaryText = "Wide ↔️"
                runs += 1
                bowlerRuns += 1
                wides += 1
                nextFreeHit = isFreeHit
            }
            "No Ball" -> {
                summaryText = "No Ball 🚫"
                runs += 1
                bowlerRuns += 1
                noBalls += 1
                nextFreeHit = true
            }
        }

        var newB1Name = s.batsman1Name
        var newB2Name = s.batsman2Name
        
        if (outcome == "WICKET" && !s.isFreeHit) {
            val freshName = getNextBatsmanName(s.batsman1Name, s.batsman2Name)
            if (strikerIs1) {
                newB1Name = freshName
                b1Runs = 0
                b1Balls = 0
                b1Fours = 0
                b1Sixes = 0
            } else {
                newB2Name = freshName
                b2Runs = 0
                b2Balls = 0
                b2Fours = 0
                b2Sixes = 0
            }
        }

        val isOverCompleted = (outcome != "Wide" && outcome != "No Ball") && (totalLegalBalls % 6 == 0)
        if (isOverCompleted) {
            strikerIs1 = !strikerIs1
        }

        val totalBalls = s.totalScheduledOvers * 6
        val isFinishedWithTarget = runs >= s.target
        val isFinishedWithOvers = totalLegalBalls >= totalBalls
        val isFinishedWithWickets = wickets >= 10

        val finished = isFinishedWithTarget || isFinishedWithOvers || isFinishedWithWickets
        val winStatus = when {
            isFinishedWithTarget -> "🏏 BATTING TEAM WINS! Target chased down successfully."
            isFinishedWithWickets -> "🎳 BOWLING TEAM WINS! All out for $runs runs."
            isFinishedWithOvers -> "🎳 BOWLING TEAM WINS! Overs completed, batting team short of target."
            else -> {
                val ballsRemaining = totalBalls - totalLegalBalls
                "PrinceCricket: ${if (strikerIs1) newB1Name else newB2Name} batting. Need ${(s.target - runs)} runs off ${ballsRemaining / 6}.${ballsRemaining % 6} overs."
            }
        }

        viewModelScope.launch {
            val overNo = totalLegalBalls / 6
            val ballNo = totalLegalBalls % 6

            val commentaryText = GeminiService.generateBallCommentary(
                striker = if (strikerIs1) newB1Name else newB2Name,
                nonStriker = if (strikerIs1) newB2Name else newB1Name,
                bowler = s.bowlerName,
                outcome = outcome,
                totalRuns = runs,
                wickets = wickets,
                overs = (overNo.toDouble() + (ballNo.toDouble() / 10.0)),
                target = s.target,
                isFreeHit = isFreeHit,
                style = s.commentatorStyle,
                
                battingTeamName = s.battingTeamName,
                bowlingTeamName = s.bowlingTeamName,
                pitchType = s.pitchType,
                weatherCondition = s.weatherCondition,
                
                strikerRole = if (strikerIs1) s.batsman1Role else s.batsman2Role,
                strikerHand = if (strikerIs1) s.batsman1Hand else s.batsman2Hand,
                strikerJersey = if (strikerIs1) s.batsman1Jersey else s.batsman2Jersey,
                strikerAge = if (strikerIs1) s.batsman1Age else s.batsman2Age,
                
                nonStrikerRole = if (strikerIs1) s.batsman2Role else s.batsman1Role,
                nonStrikerHand = if (strikerIs1) s.batsman2Hand else s.batsman1Hand,
                nonStrikerJersey = if (strikerIs1) s.batsman2Jersey else s.batsman1Jersey,
                nonStrikerAge = if (strikerIs1) s.batsman2Age else s.batsman1Age,
                
                bowlerRole = s.bowlerRole,
                bowlerHand = s.bowlerHand,
                bowlerJersey = s.bowlerJersey,
                bowlerAge = s.bowlerAge
            )

            val localFallbackText = MatchEngine.generateLocalCommentary(
                if (strikerIs1) newB1Name else newB2Name,
                s.bowlerName,
                outcome,
                isFreeHit
            )

            val isAi = commentaryText.trim() != localFallbackText.trim()

            val newCommentary = CommentaryItem(
                over = overNo,
                ball = ballNo,
                summary = summaryText,
                text = commentaryText,
                isAiGenerated = isAi
            )

            _state.update { currState ->
                val finalWinStatus = when {
                    runs >= currState.target -> "🏏 BATTING TEAM WINS! Target chased down successfully."
                    wickets >= 10 -> "🎳 BOWLING TEAM WINS! All out."
                    totalLegalBalls >= totalBalls -> "🎳 BOWLING TEAM WINS! Overs completed."
                    else -> "Need ${(currState.target - runs)} runs in ${(totalBalls - totalLegalBalls)} balls (CRR: ${String.format("%.2f", (runs.toDouble() / (totalLegalBalls.toDouble() / 6.0)))})"
                }
                
                currState.copy(
                    runs = runs,
                    wickets = wickets,
                    totalLegalBalls = totalLegalBalls,
                    batsman1Name = newB1Name,
                    batsman1Runs = b1Runs,
                    batsman1Balls = b1Balls,
                    batsman1Fours = b1Fours,
                    batsman1Sixes = b1Sixes,
                    batsman2Name = newB2Name,
                    batsman2Runs = b2Runs,
                    batsman2Balls = b2Balls,
                    batsman2Fours = b2Fours,
                    batsman2Sixes = b2Sixes,
                    currentStrikerIs1 = strikerIs1,
                    bowlerOversBowled = bowlerBgBalls,
                    bowlerRunsConceded = bowlerRuns,
                    bowlerWickets = bowlerWkts,
                    wideBallsCount = wides,
                    noBallsCount = noBalls,
                    isFreeHit = nextFreeHit,
                    isMatchFinished = finished,
                    matchSummary = finalWinStatus,
                    history = listOf(newCommentary) + currState.history,
                    isGeneratingCommentary = false
                )
            }
        }
    }
}
