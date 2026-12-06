class Solution:
    def toHex(self, num: int) -> str:
        if num == 0:
            return "0"
        
        hex_chars = "0123456789abcdef"
        result = []
        
        # Mask to handle 32-bit two's complement representation for negative numbers
        num &= 0xffffffff
        
        while num > 0:
            remainder = num & 0xf  # Equivalent to num % 16
            result.append(hex_chars[remainder])
            num >>= 4              # Equivalent to num // 16
            
        return "".join(reversed(result))