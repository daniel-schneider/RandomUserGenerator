package com.example.randomusergenerator

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.lifecycleScope
import androidx.navigation.NavArgument
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.rememberNavController
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.randomusergenerator.data.remote.RandomUserService
import com.example.randomusergenerator.data.repository.UserRepository
import com.example.randomusergenerator.ui.detail.DetailRoute
import com.example.randomusergenerator.ui.home.HomeRoute
import com.example.randomusergenerator.ui.theme.RandomUserGeneratorTheme
import kotlinx.coroutines.launch
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    @Inject
    lateinit var repository: UserRepository

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MaterialTheme {
                val nav = rememberNavController()
                NavHost(nav, startDestination = "home") {
                    composable("home") {
                        HomeRoute(onUserClick = { user ->
                            nav.navigate("detail/${encodeUser(user)}")
                        })
                    }
                    composable(
                        route = "detail/{user}",
                        arguments = listOf(navArgument("user") { type = NavType.StringType })
                    ) { backStackEntry ->
                        val json = backStackEntry.arguments?.getString("user").orEmpty()
                        DetailRoute(user = decodeUser(json))
                    }
                }
            }

        }
    }

    private fun encodeUser(u: com.example.randomusergenerator.data.model.User): String =
        java.net.URLEncoder.encode(
            org.json.JSONObject().apply {
                put("fullName", u.fullName)
                put("email", u.email)
                put("phone", u.phone)
                put("city", u.city)
                put("country", u.country)
                put("pictureUrl", u.pictureUrl)
            }.toString(), "UTF-8"
        )

    private fun decodeUser(s: String): com.example.randomusergenerator.data.model.User {
        val o = org.json.JSONObject(java.net.URLDecoder.decode(s, "UTF-8"))
        return com.example.randomusergenerator.data.model.User(
            fullName = o.optString("fullName"),
            email = o.optString("email"),
            phone = o.optString("phone"),
            city = o.optString("city"),
            country = o.optString("country"),
            pictureUrl = o.optString("pictureUrl")
        )
    }

    @Composable
    fun Greeting(name: String, modifier: Modifier = Modifier) {
        Text(
            text = "Hello $name!",
            modifier = modifier
        )
    }

    @Preview(showBackground = true)
    @Composable
    fun GreetingPreview() {
        RandomUserGeneratorTheme {
            Greeting("Android")
        }
    }
}