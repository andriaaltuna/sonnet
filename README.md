# Sonnet (standalone Fabric client)
Open the menu with Right Shift. Modules: BaseFinder, SeedESP (slime chunks).
Set the seed in game: /sonnet seed 12345
Build: fill gradle.properties (fabricmc.net/develop, pick 26.2), then `gradle build`; jar in build/libs/.
Or push to GitHub and download the jar from the Actions tab.
Files most likely to need fixes on 26.2: modules/RenderHelper.java, SonnetClient.java.
