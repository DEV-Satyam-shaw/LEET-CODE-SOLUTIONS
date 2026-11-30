class Solution:
    def fizzBuzz(self, n: int) -> list[str]:
        ans = []
        i = 1
        while(i <= n):
            if i % 3 == 0 and i % 5 == 0:
                ans.append("FizzBuzz")
            elif i % 3 == 0:
                ans.append("Fizz")
            elif i % 5 == 0:
                ans.append("Buzz")
            else:
                ans.append(str(i))
            i += 1
        return ans
#         class Solution {
#     public List<String> fizzBuzz(int n) {

#         List<String> ans = new ArrayList<>();
#         for(int i = 1; i <= n; i++){
#             if(i % 3 == 0 && i % 5 == 0){
#                 ans.add("FizzBuzz");
#             } else if(i % 3 == 0){
#                 ans.add("Fizz");
#             } else if(i % 5 == 0){
#                 ans.add("Buzz");
#             } else {
#                 and.add()
#             }
#         }
#     }
# }