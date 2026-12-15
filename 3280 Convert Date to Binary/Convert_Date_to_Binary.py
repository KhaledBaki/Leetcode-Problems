class Solution(object):
    def toBinary(self, number):
        result = ""

        while number > 0:
            result += str(number % 2)
            number /= 2

        result = result[::-1]

        return result

    def convertDateToBinary(self, date):
        year = int(date[0:4])
        month = int(date[5:7])
        day = int(date[8:10])
    
        year = self.toBinary(year)
        month = self.toBinary(month)
        day = self.toBinary(day)

        overall = year + "-" + month + "-" + day
        
        return overall
