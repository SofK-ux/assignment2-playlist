### Assignment 2: Playlist
## 1. Overview
The program of this assignment has the logic of a music app, where you can create some playlists and add songs by some artists there. There are 3 .java classes - *Artist*, *Song* and *Playlist*. An artist can have several songs, and a song counts its listens and likes. A playlist keeps songs in an order that can be managed in Main.java; you also can add and remove songs from it.

The UML "classes" diagram (made via draw.io):

![Diagram](docs/classes.png)
## 2. Compiling and running
Open a terminal in the src folder in IntelliJ IDEA and compile all Java files by clicking Run button.
### Screenshots
Main Outputs
![Main1](docs/screenshots/main1.png)
![Main2](docs/screenshots/main2.png)

LabTests
![LabTests](docs/screenshots/labtests.png)
## 3. Questions
1. Artist class has constant fields (final keyword) and has no setters, so it cannot be modified when accessing it through its getter. On the other hand, songs is an array of elements of Song data type, and even though it's marked final too, only the array reference can't be changed, not its elements. If getSongs() returned the original songs array, any changes applied to it without add() or remove() would break the playlist's count and order.
2. Aggregation is a type of relationships between classes where one class contains the other, but the contained objects of the second class can exist independently without the container. Here, Song objects are created outside of playlists and can be added to multiple playlists, and if a playlist is deleted, the Song objects still exist.
3. While creating LabTests.java, I tried to check if an invalid artist (null) of an invalid Song object would get default fields, so I added *s3.getArtist() == Artist("Unknown artist", "other", 0)*. This is an incorrect writing, which did not lead me to anything, so I figured the right way would be to check each field of its Artist object separately (s3.getArtist().getName().equals("Unknown artist"), etc.). However, the condition of this check was getting too long, and I also already had a check for an invalid Artist, and I decided to get rid of it.
## 4. AI use
I used **Google Gemini** for explanations. For example, I asked it to tell me about String.format() for *public String duration()* and how I could use it with different data types. I also asked it about commits in GitHub (because who knew I need to commit every little change in my repository, such as changing a variable name inside a method :/ in the end, I did not change it).