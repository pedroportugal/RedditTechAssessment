This is Technical Assessment for Reddit.

This code implements a simple Rick & Morty Characters App. It contains three basic screens 
1. First screen ios the Splash screen of the app.
2. Second screen displays list of all characters from a remote data source.
3. Third screen displays a given character details.


Project Structure:

This project is composed by 8 modules (besides the App one), split into 4 categories (Core, 
Domain, Data and Presentation):

1. core:navigation module contains all code for basic Screen navigation
2. core:network module contains all code for basic Rest API iteration
3. core:resource module contains all common resources (drawable, values, )
4. core:ui module contains all common ui code (themes and colors, composable widgets and
   abstractions)
5. data:navigation contains all navigation code when it comes to data management. Here, we setup the
   hilt module for dependency injection and implements the App navigator
6. data:character is the data module for Rick & Morty characters feature. It contains the implementation
   of the local  data source and repository. It also contains the hilt module for required dep. injection.
7. domain:character is the domain module for Rick & Morty characters feature. It contains the abstractions
   for the  local data source and repository. It also contains all the data entities and use cases.
8. presentation:character is the presentation layer for Rick & Morty characters feature. It contains
   all the UI stuff. Basically, all Composable, View Models, Screen States and Screen Args, for the
   mentioned feature.

Main Dependencies:

1. Compose
2. Kotlin
3. Hilt
4. Coil
5. Compose Destinations
6. Material 3
7. Splash Screen
8. Retrofit
9. Moshi
10. Paging