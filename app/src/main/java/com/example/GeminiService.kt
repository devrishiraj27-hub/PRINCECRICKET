package com.example

import android.util.Log
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.RequestBody.Companion.toRequestBody
import org.json.JSONArray
import org.json.JSONObject
import java.util.concurrent.TimeUnit

object GeminiService {
    private const val TAG = "GeminiService"
    
    private val client = OkHttpClient.Builder()
        .connectTimeout(15, TimeUnit.SECONDS)
        .readTimeout(15, TimeUnit.SECONDS)
        .writeTimeout(15, TimeUnit.SECONDS)
        .build()

    private const val BASE_URL = "https://generativelanguage.googleapis.com/v1beta/models/gemini-3.5-flash:generateContent"

    suspend fun generateBallCommentary(
        striker: String,
        nonStriker: String,
        bowler: String,
        outcome: String,
        totalRuns: Int,
        wickets: Int,
        overs: Double,
        target: Int,
        isFreeHit: Boolean,
        style: String = "Classic Sports Commentary",
        
        // Advanced contextual settings
        battingTeamName: String = "PRINCE XI",
        bowlingTeamName: String = "AUSTRALIA XI",
        pitchType: String = "Hard Flat Road",
        weatherCondition: String = "Sunny & Warm",
        
        strikerRole: String = "Aggressive Opener",
        strikerHand: String = "Right-Handed",
        strikerJersey: String = "45",
        strikerAge: String = "26",
        
        nonStrikerRole: String = "Steady Anchor",
        nonStrikerHand: String = "Left-Handed",
        nonStrikerJersey: String = "18",
        nonStrikerAge: String = "24",
        
        bowlerRole: String = "Yorker/Death Bowler",
        bowlerHand: String = "Right-Arm Fast",
        bowlerJersey: String = "93",
        bowlerAge: String = "30"
    ): String = withContext(Dispatchers.IO) {
        // Retrieve API key from BuildConfig. 
        val apiKey = try {
            BuildConfig.GEMINI_API_KEY
        } catch (e: Exception) {
            Log.e(TAG, "Failed to read GEMINI_API_KEY from BuildConfig: ${e.message}")
            ""
        }

        if (apiKey.isEmpty() || apiKey == "MY_GEMINI_API_KEY") {
            Log.w(TAG, "Gemini API key is empty or placeholder. Falling back to offline engine.")
            return@withContext MatchEngine.generateLocalCommentary(striker, bowler, outcome, isFreeHit)
        }

        val prompt = """
            You are a charismatic, expert cricket match commentator in the style of "$style".
            Generate a single-sentence or double-sentence energetic ball-by-ball commentary for a delivered ball.
            
            Match Context:
            - Live Match-up: $battingTeamName vs $bowlingTeamName
            - Match Venue Conditions: Pitch behaves as a [$pitchType] under a [$weatherCondition] atmosphere.
            
            In Play:
            - Striker batsman on strike: $striker (Hand: $strikerHand, Role: $strikerRole, Jersey: #$strikerJersey, Age: $strikerAge yrs)
            - Non-striker partner: $nonStriker (Hand: $nonStrikerHand, Role: $nonStrikerRole, Jersey: #$nonStrikerJersey, Age: $nonStrikerAge yrs)
            - Bowler steaming in: $bowler (Style: $bowlerHand, Role: $bowlerRole, Jersey: #$bowlerJersey, Age: $bowlerAge yrs)
            
            Current Action:
            - Delivered ball outcome: $outcome ${if (isFreeHit) "(Note: FREE HIT is ACTIVE on this ball!)" else ""}
            - Live Scorecard: $totalRuns runs for $wickets wickets, in $overs overs. (Target to win: $target runs)
            - Application Context: PrinceCricket live integration platform
            
            Utilize the pitch behaviors, weather context, batsman handedness/roles, bowler jersey, or team rivalries if possible to create a spectacular professional broadcast. Speak directly and with immense hype. Do NOT output any introductory text, markdown headers, bolding of names, metadata, asterisks, or JSON. Output ONLY the commentary text itself.
        """.trimIndent()

        try {
            val jsonBody = JSONObject().apply {
                val contentsArr = JSONArray().apply {
                    val contentObj = JSONObject().apply {
                        val partsArr = JSONArray().apply {
                            val partObj = JSONObject().apply {
                                put("text", prompt)
                            }
                            put(partObj)
                        }
                        put("parts", partsArr)
                    }
                    put(contentObj)
                }
                put("contents", contentsArr)
                
                // Add generationConfig for temperature and format
                val genConfig = JSONObject().apply {
                    put("temperature", 0.85)
                }
                put("generationConfig", genConfig)
            }

            val mediaType = "application/json".toMediaType()
            val requestBody = jsonBody.toString().toRequestBody(mediaType)

            val url = "$BASE_URL?key=$apiKey"
            val request = Request.Builder()
                .url(url)
                .post(requestBody)
                .addHeader("Content-Type", "application/json")
                .build()

            client.newCall(request).execute().use { response ->
                if (!response.isSuccessful) {
                    Log.e(TAG, "API request failed with code: ${response.code}. Falling back.")
                    return@withContext MatchEngine.generateLocalCommentary(striker, bowler, outcome, isFreeHit)
                }

                val responseBodyStr = response.body?.string() ?: ""
                if (responseBodyStr.trim().isEmpty()) {
                    return@withContext MatchEngine.generateLocalCommentary(striker, bowler, outcome, isFreeHit)
                }

                val jsonResponse = JSONObject(responseBodyStr)
                val candidates = jsonResponse.optJSONArray("candidates")
                if (candidates != null && candidates.length() > 0) {
                    val firstCandidate = candidates.getJSONObject(0)
                    val content = firstCandidate.optJSONObject("content")
                    if (content != null) {
                        val parts = content.optJSONArray("parts")
                        if (parts != null && parts.length() > 0) {
                            val textValue = parts.getJSONObject(0).optString("text")
                            if (textValue.trim().isNotEmpty()) {
                                return@withContext textValue.trim().replace("*", "") // Strip asterisk formatting
                            }
                        }
                    }
                }
                
                Log.w(TAG, "Could not parse JSON response field structure correctly. Falling back.")
                MatchEngine.generateLocalCommentary(striker, bowler, outcome, isFreeHit)
            }
        } catch (e: Exception) {
            Log.e(TAG, "Unexpected error in Gemini commentary generation: ${e.message}", e)
            MatchEngine.generateLocalCommentary(striker, bowler, outcome, isFreeHit)
        }
    }
}
