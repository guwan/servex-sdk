
```text
servex-plugin-sdk/
├── src/main/kotlin/top/knos/servex/plugin/
│   ├── ServexPlugin.kt              # 插件接口
│   ├── AbstractPluginVerticle.kt    # 插件基类
│   ├── PluginManager.kt             # 插件管理器
│   └── PluginRegistry.kt            # 插件注册表
├── src/main/resources/
│   └── META-INF/services/
│       └── io.vertx.core.spi.VerticleFactory
└── build.gradle.kts

```