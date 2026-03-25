## 2024-05-19 - Removed System.err.println from InMemoryRoomTypeStore.findRoomType
**Learning:** Found an excessive logging inside a loop which degrades performance and clutters logs.
**Action:** Remove the `System.err.println` call inside `InMemoryRoomTypeStore.findRoomType`.
## 2024-05-19 - Used StringBuilder instead of String Concatenation (+=) in try-catch loops
**Learning:** Sequential String concatenations inside multiple try-catch blocks or loops are highly inefficient in Java due to String immutability, creating excess garbage collection overhead.
**Action:** Use `StringBuilder` for accumulating strings in sequential operations, then use `length() == 0` for checking emptiness and `toString()` to retrieve the final result.
