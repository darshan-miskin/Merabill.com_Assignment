# Nested Recyclerviews!

A solution project for loading 10,000 total boxes of height & width 32dp, each scrollable row having random count of items between 1 & 100. Each box displaying its index in the 
middle and the next row of boxes will continue to display the indices from the previous row i.e if first row ends with index 85, next row box will start with index 86. 
On click of the box, it will be deleted, if a row has no more boxes left, the row itself will be deleted.

---

<img src="https://raw.githubusercontent.com/darshan-miskin/storage/master/video_nested_recyclerviews.gif" width="250" height="500">

---

## 🚀 Tech Stack

- **Programming Language:** Kotlin
- **UI:** XML
- **Architecture:** MVVM + Clean Architecture
- **Reactive Streams:** Kotlin Flows
- **Async Programming:** Kotlin Coroutines

---

## Architectural Principles

- Single source of truth
- Explicit UI state modeling (Loading / Success / Error)
- Lifecycle-safe Flow collection
- Dependency inversion between different domains

---

## Project Structure

```
  question3/
  ├── data/
  │   ├── model/
  │   └── mapper/
  ├── domain/
  │   ├── utils/
  │   ├── models/
  │   └── MainRepository.kt
  └── presentation/
      ├── model/
      ├── utils/
      ├── mapper/
      └── features/
          ├── mainScreen/
          │   └── adapters/
          └── otherScreen
```

---

## Scenarios Tested

- Flick scroll on high-end devices like Pixel 9 Pro XL, works smooth from the get go.
- Deleted boxes on portrait mode, are also reflected when switched to landscape mode.
- Horizontal scroll state is maintained when scrolling vertically and also during configuration changes like orientation change.
- Clicking too fast i.e deleting boxes by quickly clicking works as expected.

---

### Known issues

- On initial load, there is jank for a few frames. This isn't noticeable but the jank counter increments.
- On low-end devices like One Plus Nord CE 2, there is a noticeable frame drop on the first flick scroll(slow scroll works fine). Once the entire list has been traversed, even flick scroll is smooth and without frame drops.
