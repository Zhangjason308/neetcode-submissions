class Solution:
    def groupAnagrams(self, strs: List[str]) -> List[List[str]]:
        # Return a list of lists
        # Each sublist contains the anagrams - order doesn't matter
        # 1. Create a Dictionary key: anagram or sorted string, value: list of strings
        groupAna = {}

        for word in strs:
            ana = "".join(sorted(word))
            if ana in groupAna:
                groupAna[ana].append(word)
            else:
                groupAna[ana] = [word]
        return list(groupAna.values())