import retrofit2.Call
import retrofit2.http.Body
import retrofit2.http.Headers
import retrofit2.http.POST

data class AIRequest(
    val prompt: String,
    val temperature: Double = 0.7,
    val maxOutputTokens: Int = 256
)



data class Candidate(
    val content: String
)

interface GoogleAIService {
    @Headers(
        "Authorization: Bearer AIzaSyCIRMd3QNNDmj2sIdzznoMc4Ef7OmIjORE",
        "Content-Type: application/json"
    )
    @POST("v1beta/projects/76598246705/models/gemini-2.5-flash:generateText")
    fun generateText(@Body request: AIRequest): Call<AIResponse>
}
