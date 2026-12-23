# Assignment 2. Playlist

Darmen Zhengissov, IT-2605

## 1. What the program does

I made the core of a small music app with three classes: `Artist`, `Song` and `Playlist`. My artist can't be changed after I create it. A song has one artist and counts its plays and likes, and I don't let it get more likes than plays. A playlist keeps songs in an array, and I can add, remove, move and play them. I can put the same song in two playlists, and then its plays go up in both.

![Class diagram](docs/classes.png)

Diagram file for draw.io: [classes.drawio](docs/classes.drawio)

## 2. How to compile and run

You need Java 17 or newer. I run it like this from the project folder:

```
javac -d out src/*.java
java -cp out Main
java -cp out LabTests
```

My Main output:

![Main output, part 1](docs/screenshots/main1.png)
![Main output, part 2](docs/screenshots/main2.png)
![Main output, part 3](docs/screenshots/main3.png)

All 27 of my tests pass:

![Tests, part 1](docs/screenshots/tests1.png)
![Tests, part 2](docs/screenshots/tests2.png)

## 3. Questions

**Why may `getArtist()` return the object itself, while `getSongs()` must return a new array?**

I made all fields in `Artist` final and didn't write any setters, so whoever gets the artist can only read it. An array is different, because anyone who has it can write to its cells. If I returned the real `songs` array, I could write `songs[0] = null` in `Main` and break my playlist, because `count` would stay the same. So I copy the songs into a new array and return that. The songs inside are still the same objects, only the array is new.

**Why is the link between Playlist and Song an aggregation?**

My playlist doesn't create songs. I create them in `Main` and pass them to `add()`. If I remove a song or the whole playlist is gone, the song still exists and can be in another playlist. For example, I have andy warhol in both Night Drive and Blue Mood, and after I remove it from Night Drive it is still in Blue Mood.

**One bug I met and how I fixed it**

I kept forgetting to put `;` at the end of a line, and I made other small syntax mistakes like that. The project didn't compile and Java showed the error `';' expected`. I looked at the file and line number in the message, added the missing `;` and compiled again.

## 4. AI use

None.
