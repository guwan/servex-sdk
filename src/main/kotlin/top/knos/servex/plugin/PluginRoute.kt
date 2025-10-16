package top.knos.servex.top.knos.servex.plugin

import io.vertx.core.Handler
import io.vertx.ext.web.RoutingContext

// 2. 插件路由信息
data class PluginRoute(
    val path: String,
    val method: String = "GET",
    val handler: Handler<RoutingContext>,
    val description: String = ""
)
