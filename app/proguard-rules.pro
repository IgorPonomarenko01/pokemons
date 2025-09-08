-keep class com.example.pokemontestbyponomarenkoigor.** { *; }
-keepclassmembers enum * {
    public static **[] values();
    public static ** valueOf(java.lang.String);
}
-keepclassmembers class ** {
    @kotlin.Metadata *;
}
-keep class retrofit2.** { *; }
-keep class kotlinx.coroutines.** { *; }
-keepclassmembers enum * { *; }
-keep class coil.** { *; }
-keep class com.example.pokemontestbyponomarenkoigor.R$drawable { *; }
-keep class androidx.room.** { *; }
-keep class * extends androidx.room.RoomDatabase
-keep class com.example.pokemontestbyponomarenkoigor.data.main.** { *; }
-keep class com.example.pokemontestbyponomarenkoigor.data.filter.** { *; }
-keep class com.example.pokemontestbyponomarenkoigor.data.sorting.** { *; }
-keep class com.example.pokemontestbyponomarenkoigor.R
-keep class com.example.pokemontestbyponomarenkoigor.R$* {
    <fields>;
}
-keep class com.example.pokemontestbyponomarenkoigor.data.filter.PokType { *; }
-keep class com.example.pokemontestbyponomarenkoigor.data.sorting.SortingType { *; }
-keepattributes Exceptions
-keepattributes InnerClasses