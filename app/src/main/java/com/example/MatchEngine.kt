package com.example

import java.util.UUID

data class CommentaryItem(
    val id: String = UUID.randomUUID().toString(),
    val over: Int,
    val ball: Int,
    val summary: String,      // e.g., "1 run", "FOUR", "SIX", "WICKET!"
    val text: String,         // Commentary narrative
    val isAiGenerated: Boolean = false
)

data class BatterStats(
    val name: String,
    val runs: Int = 0,
    val balls: Int = 0,
    val fours: Int = 0,
    val sixes: Int = 0
) {
    val strikeRate: Double
        get() = if (balls > 0) (runs.toDouble() / balls * 100.0) else 0.0
}

data class BowlerStats(
    val name: String,
    val ballsBowled: Int = 0,
    val maidens: Int = 0,
    val runsConceded: Int = 0,
    val wickets: Int = 0
) {
    val oversFormatted: Double
        get() {
            val ov = ballsBowled / 6
            val bl = ballsBowled % 6
            return ov.toDouble() + (bl.toDouble() / 10.0)
        }
    
    val economyRate: Double
        get() = if (ballsBowled > 0) (runsConceded.toDouble() / (ballsBowled.toDouble() / 6.0)) else 0.0
}

data class MatchState(
    val batsman1Name: String = "Prashant 'Prince' Kumar",
    val batsman1Runs: Int = 42,
    val batsman1Balls: Int = 20,
    val batsman1Fours: Int = 4,
    val batsman1Sixes: Int = 2,
    
    val batsman2Name: String = "Aarav Sharma",
    val batsman2Runs: Int = 28,
    val batsman2Balls: Int = 18,
    val batsman2Fours: Int = 2,
    val batsman2Sixes: Int = 1,
    
    val currentStrikerIs1: Boolean = true,
    
    val bowlerName: String = "Jasprit Bumrah",
    val bowlerOversBowled: Int = 20, // 3.2 overs (20 balls)
    val bowlerMaidens: Int = 0,
    val bowlerRunsConceded: Int = 24,
    val bowlerWickets: Int = 1,
    
    val totalScheduledOvers: Int = 20,
    val target: Int = 184,
    val runs: Int = 138,
    val wickets: Int = 3,
    val totalLegalBalls: Int = 86,  // 14.2 overs
    
    val wideBallsCount: Int = 4,
    val noBallsCount: Int = 2,
    val otherExtrasCount: Int = 2,
    
    val isFreeHit: Boolean = false,
    val isMatchFinished: Boolean = false,
    val matchSummary: String = "PrinceCricket live tracker: Prince stands strong!",
    val history: List<CommentaryItem> = emptyList(),
    
    val isGeneratingCommentary: Boolean = false,
    val commentatorStyle: String = "English Professional",

    // Advanced Match Configurations
    val battingTeamName: String = "PRINCE XI",
    val bowlingTeamName: String = "AUSTRALIA XI",
    val pitchType: String = "Hard Flat Road", // "Green Seamer", "Dusty Spinner", "Hard Flat Road", "Damp Sticky"
    val weatherCondition: String = "Sunny & Warm", // "Sunny & Warm", "Overcast & Cool", "Humid & Sticky", "Rainy Drizzle"

    // Advanced Player details beyond just name and stats
    val batsman1Role: String = "Aggressive Opener",
    val batsman1Hand: String = "Right-Handed",
    val batsman1Jersey: String = "45",
    val batsman1Age: String = "26",

    val batsman2Role: String = "Steady Anchor",
    val batsman2Hand: String = "Left-Handed",
    val batsman2Jersey: String = "18",
    val batsman2Age: String = "24",

    val bowlerRole: String = "Yorker/Death Bowler",
    val bowlerHand: String = "Right-Arm Fast",
    val bowlerJersey: String = "93",
    val bowlerAge: String = "30"
) {
    val totalOversFormatted: Double
        get() {
            val ov = totalLegalBalls / 6
            val bl = totalLegalBalls % 6
            return ov.toDouble() + (bl.toDouble() / 10.0)
        }

    val crr: Double
        get() = if (totalLegalBalls > 0) (runs.toDouble() / (totalLegalBalls.toDouble() / 6.0)) else 0.0

    val rrr: Double
        get() {
            val runsNeeded = target - runs
            if (runsNeeded <= 0) return 0.0
            val totalBalls = totalScheduledOvers * 6
            val ballsRemaining = totalBalls - totalLegalBalls
            if (ballsRemaining <= 0) return 99.99
            return (runsNeeded.toDouble() / (ballsRemaining.toDouble() / 6.0))
        }
        
    val totalExtras: Int
        get() = wideBallsCount + noBallsCount + otherExtrasCount

    val activeStrikerName: String
        get() = if (currentStrikerIs1) batsman1Name else batsman2Name

    val activeNonStrikerName: String
        get() = if (currentStrikerIs1) batsman2Name else batsman1Name

    val winningTeam: String
        get() = if (runs >= target) battingTeamName else bowlingTeamName

    val winMargin: String
        get() {
            return if (runs >= target) {
                "${10 - wickets} wickets"
            } else {
                val margin = (target - 1) - runs
                if (margin <= 0) "1 run" else "$margin runs"
            }
        }
}

object MatchEngine {
    
    fun getInitialHistory(): List<CommentaryItem> {
        return listOf(
            CommentaryItem(
                over = 14, ball = 2,
                summary = "1 Run",
                text = "Bumrah charges in, Prince nudges this short of length delivery into the leg side for a quick single, bringing Sharma on strike."
            ),
            CommentaryItem(
                over = 14, ball = 1,
                summary = "FOUR 🏏",
                text = "CRACKED! Bumrah overpitches outside off and Prince hammers it through extra cover. A magnificent cover drive that races away!"
            ),
            CommentaryItem(
                over = 13, ball = 6,
                summary = "SIX 🔥",
                text = "MASSIVE SHOT! Prince steps out to Ashwin and launches it high over long-on. PrinceCricket crowd is absolutely ecstatic! Max power!"
            ),
            CommentaryItem(
                over = 13, ball = 5,
                summary = "Wide",
                text = "Ashwin tries to pull back his length but sprays it way outside leg stump. Wide signaled by the umpire. Match getting tense."
            )
        )
    }

    fun generateLocalCommentary(
        striker: String,
        bowler: String,
        outcome: String,
        isFreeHit: Boolean
    ): String {
        val comments = when (outcome) {
            "0 Runs" -> listOf(
                "Good length ball from $bowler, pushed back along the ground by $striker. No run.",
                "Short delivery, $striker shoulders arms. Let to pass cleanly through to the keeper.",
                "$bowler bowls a quick yorker, blocked solidly out to mid-off by $striker.",
                "Pitched up, driven straight to the fielder at extra cover by $striker."
            )
            "1 Run" -> listOf(
                "$bowler feeds it short, guided down to third man by $striker for a comfortable single.",
                "Flicked away off the pads by $striker to square leg to rotate the strike.",
                "Driven out to deep mid-wicket, $striker and partner speed across for one.",
                "Direct hit at non-striker's end would have been close, but they scramble home for a single."
            )
            "2 Runs" -> listOf(
                "Superbly placed! $striker clips it between deep mid-wicket and long-on, running hard for two.",
                "Cut away behind point by $striker, sweeper runs around to keep it to a double.",
                "Soft hands from $striker, dropping it into the vacant mid-wicket region and hustling back for the second."
            )
            "3 Runs" -> listOf(
                "Brilliant running! $striker punches it deep down the ground. Strong throw saves a run, they collect three."
            )
            "FOUR" -> listOf(
                "SHOT! $striker leans into the half-volley and drives it elegantly past mid-off for FOUR. Sublime timing!",
                "Incredible batting! $striker pulls that short delivery over squarish mid-wicket. It bounces once and clears the boundary rope!",
                "Slashed away! Outside off, $striker cuts it late past slip. Nobody in the deep will stop that—boundary!"
            )
            "SIX" -> listOf(
                "OH MY WORD! $striker goes down the track and executes a spectacular swing. That is out of the stadium! SIX!",
                "Pure timing! Short ball from $bowler, hook shot and $striker clears deep fine leg. It's high, long, and handsome!",
                "MONSTER HIT! $striker stands tall and targets the cow-corner. That sits midway into the stands, princecricket style!"
            )
            "WICKET" -> if (isFreeHit) {
                listOf("BOWLED HIM! Wait, it is a FREE HIT! $striker can't be out, but they try to steal a run. Direct hit but batsman is safe!")
            } else {
                listOf(
                    "OUT! Oh what a tragic end. $striker looks for a big swipe, gets a leading edge and it is caught easily at mid-on! $bowler strikes!",
                    "GONE! Clean bowled! $bowler delivers a devastating in-swinging yorker that shatters the stumps. $striker has to depart!",
                    "L.B.W.! Plumb! $bowler traps $striker right in front. No hesitation from the umpire, the finger goes up!"
                )
            }
            "Wide" -> listOf(
                "Slightly down leg-side, $bowler sprays the line. Wide ball. Pressure on the bowling team.",
                "Tries a sharp bouncer but it sails way too high. Wides signaled. Extra run for PrinceCricket team."
            )
            "No Ball" -> listOf(
                "Umpire calls a front-foot NO BALL! Extra run, batsman survives, and a FREE HIT is declared for the next delivery!",
                "Overstepped! $bowler steps past the line. No ball. Dynamic opportunity coming up for the batting side."
            )
            else -> listOf(
                "Good delivery by $bowler, match is intensifying as $striker settles in."
            )
        }
        return comments.random()
    }
}
