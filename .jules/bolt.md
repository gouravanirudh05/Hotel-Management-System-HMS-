## 2024-05-19 - Removed System.err.println from InMemoryRoomTypeStore.findRoomType
**Learning:** Found an excessive logging inside a loop which degrades performance and clutters logs.
**Action:** Remove the `System.err.println` call inside `InMemoryRoomTypeStore.findRoomType`.
