# Definition for singly-linked list.
# class ListNode(object):
#     def __init__(self, val=0, next=None):
#         self.val = val
#         self.next = next
class Solution(object):
    def addTwoNumbers(self, l1, l2):
        num1 = ""
        num2 = ""
        curr1 = l1
        curr2 = l2

        while (curr1 != None):
            num1 += str(curr1.val)
            curr1 = curr1.next
        

        while (curr2 != None):
            num2 += str(curr2.val)
            curr2 = curr2.next
        

        total = int(num1) + int(num2)
        total = str(total)

        head = ListNode()
        head.val = int(total[0])
        curr = head
        for i in range(1, len(total)):
            curr.next = ListNode(int(total[i]))
            curr = curr.next

        return head
