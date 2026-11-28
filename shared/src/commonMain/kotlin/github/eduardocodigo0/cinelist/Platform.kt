package github.eduardocodigo0.cinelist

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform