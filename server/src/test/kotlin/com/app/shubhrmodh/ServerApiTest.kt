package com.app.shubhrmodh

import io.ktor.client.request.*
import io.ktor.client.statement.*
import io.ktor.http.*
import io.ktor.server.testing.*
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

class ServerApiTest {

    @Test
    fun testRootEndpoint() = testApplication {
        application {
            module()
        }
        val response = client.get("/")
        assertEquals(HttpStatusCode.OK, response.status)
        assertTrue(response.bodyAsText().contains("Shubhr Modh Portfolio Ktor API"))
    }

    @Test
    fun testHealthEndpoint() = testApplication {
        application {
            module()
        }
        val response = client.get("/api/health")
        assertEquals(HttpStatusCode.OK, response.status)
        assertTrue(response.bodyAsText().contains("healthy"))
    }

    @Test
    fun testProjectsEndpoint() = testApplication {
        application {
            module()
        }
        val response = client.get("/api/projects")
        assertEquals(HttpStatusCode.OK, response.status)
        assertTrue(response.bodyAsText().contains("ShopFlow"))
    }

    @Test
    fun testExperienceEndpoint() = testApplication {
        application {
            module()
        }
        val response = client.get("/api/experience")
        assertEquals(HttpStatusCode.OK, response.status)
        assertTrue(response.bodyAsText().contains("Helsy Infotech Pvt Ltd"))
    }

    @Test
    fun testSkillsEndpoint() = testApplication {
        application {
            module()
        }
        val response = client.get("/api/skills")
        assertEquals(HttpStatusCode.OK, response.status)
        assertTrue(response.bodyAsText().contains("Jetpack Compose M3"))
    }

    @Test
    fun testPortfolioEndpoint() = testApplication {
        application {
            module()
        }
        val response = client.get("/api/portfolio")
        assertEquals(HttpStatusCode.OK, response.status)
        assertTrue(response.bodyAsText().contains("Shubhr Modh"))
    }

    @Test
    fun testContactInquiryEndpoint() = testApplication {
        application {
            module()
        }
        val response = client.post("/api/contact") {
            contentType(ContentType.Application.Json)
            setBody("""{"companyName":"Google","contactName":"Recruiter","email":"recruiter@google.com","note":"Senior Android Role"}""")
        }
        assertEquals(HttpStatusCode.OK, response.status)
        assertTrue(response.bodyAsText().contains("success"))
    }
}
