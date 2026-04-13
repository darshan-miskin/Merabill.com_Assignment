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
          │   ├── cache/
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

## Optimizations

- List of 10,000 boxes are asynchronously created once and then passed down to ViewModel, simulating data from network/db.
- Adapters of child RecyclerViews are created only once and then reused on each onBind() call.
- Ui for both the parent and child RecyclerViews and their items have fixed height, reducing calculations while inflating.
- Instead of using costly xml, layout views of both parent and child RecyclerViews are created programmatically. This further reduces inflation cost as it eliminates xml parsing entirely.
- Layout views, View-Holders and child adapter of RecyclerViews are asynchronously pre-loading and stored in cache even before the list is submitted for inflation. This off loads creation cost while the RecyclerViews are being drawn on screen.


## Important Note

- The jank stat api sometimes increases the counter by 1, even before the list is populated. As from the optimization section above, this signals the jank is probably due to the jank stat api itself.
- On certain low end devices, the first flick scroll causes increase in counter. As measures have been taken to off load heavy and intensive work even before the view is drawn, this signals hardware limitations.