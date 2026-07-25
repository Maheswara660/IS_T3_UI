# Retrofit 2 rules
-keepattributes Signature, InnerClasses, AnnotationDefault, EnclosingMethod
-dontwarn retrofit2.**
-keep class retrofit2.** { *; }
-keepattributes RuntimeVisibleAnnotations, RuntimeVisibleParameterAnnotations

# Gson rules
-keepattributes *Annotation*, Signature, InnerClasses, EnclosingMethod
-dontwarn com.google.gson.**
-keep class com.google.gson.** { *; }
-keep class com.maheswara660.infostream.data.model.** { *; }

# OkHttp 3 rules
-keepattributes Signature, InnerClasses, EnclosingMethod
-dontwarn okhttp3.**
-dontwarn okio.**
-dontwarn javax.annotation.**
-dontwarn org.conscrypt.**
-keep class okhttp3.** { *; }

# Coil rules
-keep class coil.** { *; }
-dontwarn coil.**
