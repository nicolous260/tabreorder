# Loaded by name from assets/xposed_init
-keep class com.nicolous.tabreorder.Hook { *; }
# DexKit uses JNI and reflection
-keep class org.luckypray.dexkit.** { *; }
-keep class com.google.flatbuffers.** { *; }
-dontwarn de.robv.android.xposed.**
-dontwarn kotlin.jvm.internal.SourceDebugExtension
