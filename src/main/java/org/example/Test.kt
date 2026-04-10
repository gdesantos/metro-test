package org.example

import dev.zacsweers.metro.AppScope
import dev.zacsweers.metro.ContributesIntoSet
import dev.zacsweers.metro.DependencyGraph
import dev.zacsweers.metro.Inject
import dev.zacsweers.metro.createGraph


interface Plugin

@ContributesIntoSet(AppScope::class)
@Inject
class FirstPlugin : Plugin

@ContributesIntoSet(AppScope::class)
@Inject
class SecondPlugin : Plugin

@DependencyGraph(AppScope::class)
interface TestGraph {
    val firstPlugin: FirstPlugin
    val secondPlugin: SecondPlugin
}

fun main() {
    val graph = createGraph<TestGraph>()
}



