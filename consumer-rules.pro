# Add project specific ProGuard rules here.
# By default, the flags in this file are appended to flags specified
# in the Android SDK tools proguard configuration.

# Keep data models used via reflection (Jackson)
-keepattributes *Annotation*
-keep class com.akshare.** { *; }

# OkHttp
-dontwarn okhttp3.**
-dontwarn okio.**

# Jackson
-keepattributes Signature
-keepattributes *Annotation*
-keep class com.fasterxml.jackson.** { *; }
-dontwarn com.fasterxml.jackson.databind.**
