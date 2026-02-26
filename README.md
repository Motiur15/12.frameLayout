# 12.frameLayout


# 🌸 Flower FrameLayout App

## 📌 Project Overview

This is a simple Android application built using **Java** and **Android Studio**.  
The app demonstrates how to use **FrameLayout** to switch images dynamically when clicked.

Each flower image appears one at a time.  
When the user taps on an image:
- The current image disappears
- The next image appears
- The description text updates
- Background and text color change dynamically

---

## 🚀 Features

- 🌹 Clickable flower images
- 🔄 Image switching using `setVisibility()`
- 📝 Text update from `strings.xml`
- 🎨 Dynamic background & text color from `colors.xml`
- 🔁 Continuous flower cycle (Daisy → Rose)

---

## 🛠️ Tech Stack

- Java
- Android Studio
- FrameLayout
- ImageView
- TextView
- OnClickListener
- Android Resource Management (strings & colors)

---

## 📱 How It Works

1. Multiple `ImageView` elements are stacked inside a `FrameLayout`.
2. Only one image is visible at a time.
3. When clicked:
   - `View.GONE` hides current image
   - `View.VISIBLE` shows next image
   - TextView content updates
   - Background & text color change dynamically
4. The cycle restarts after the last flower.

---

## 📂 Project Structure

MainActivity.java
res/
├── layout/
│ └── activity_main.xml
├── drawable/
│ └── flower images
├── values/
│ ├── strings.xml
│ └── colors.xml


## 🎯 Learning Outcomes

This project helped me understand:

- View visibility control
- Click event handling
- FrameLayout behavior
- Dynamic UI changes
- Resource file usage in Android

---

## 🔮 Future Improvements

- Add smooth transition animations
- Improve UI design
- Convert logic using cleaner structure (switch-case)
- Implement ViewBinding

---

## 👨‍💻 Author

**Md. Motiur Rahman**  
Android Developer (Java)

---

⭐ If you like this project, feel free to star the repository!
