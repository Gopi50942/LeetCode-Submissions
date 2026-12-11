class Solution:
    def mostWordsFound(self, sentences: List[str]) -> int:
        max_count = 0

        for s in sentences:
            arr = s.split(" ")
            count = len(arr)

            max_count = max(max_count, count)

        return max_count