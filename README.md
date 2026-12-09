# Laboratory Discussion

**1. What happens during screen rotation versus pressing the Home button?**

When I rotate the screen, the Activity restarts. When I press the Home button, the app goes to the background. When I open it again, the Activity resumes.

**2. How did Logcat help verify the state order?**

Logcat showed the Activity lifecycle events. It helped me check which methods were called and in what order.

**3. What setup or Gradle sync issues did you encounter?**

I encountered an error with the `zip-cache` folder and a `package R does not exist` error. I fixed the temporary folder issue by closing Android Studio and deleting the temporary files.