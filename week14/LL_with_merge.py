class Node:
    def __init__(self, data, next=None):
        self.data = data
        self.next = next

    def __repr__(self):
        return f"Node({self.data})"

class LinkedList:
    def __init__(self, items=None):
        self.head = None
        self._size = 0
        if items is not None:
            for item in items[::-1]:
                self.prepend(item)

    def append(self, data):
        """Add data at the end"""
        to_add = Node(data)
        if self.head is None:
            self.head = to_add
        else:
            current = self.head
            while current.next is not None:
                current = current.next
            current.next = to_add
        self._size += 1

    def prepend(self, data):
        """Add data to the front"""
        self.head = Node(data, self.head)
        self._size += 1

    def __len__(self):
        return self._size

    def __iter__(self):
        current = self.head
        while current is not None:
            yield current.data
            current = current.next

    def __str__(self):
        return '[' + ' -> '.join(str(item) for item in self) + ']'

    def sort(self, key=None):
        if key is None:
            key = identity
        self.head = merge_sort(self.head, key)

def identity(x):
    return x

def split(head):
    """Cut the chain into two halves; return (left_head, right_head)"""
    slow = head
    fast = head.next

    while fast is not None and fast.next is not None:
        slow = slow.next
        fast = fast.next.next
    right = slow.next
    slow.next = None
    return head, right

def merge(left, right, key):
    """Merge two sorted chains by relinking nodes; return the new head"""
    temp = Node(None)
    tail = temp
    while(left is not None and right is not None):
        if key(right.data) < key(left.data):
            tail.next = right
            right = right.next
        else:
            tail.next = left
            left = left.next
        tail = tail.next
    tail.next = left if left is not None else right
    return temp.next

def merge_sort(head, key=identity):
    """Sort the chain starting at head and return the new head"""
    if head is None or head.next is None:
        return head
    left, right = split(head)
    left = merge_sort(left, key)
    right = merge_sort(right, key)
    return merge(left, right, key)

class PlainStudent:
    def __init__(self, name, year, gpa):
        self.name = name
        self.year = year
        self.gpa = gpa

    def __eq__(self, other):
        if not isinstance(other, Student):
            return NotImplemented
        return (self.gpa, self.name) == (other.gpa, other.name)

    def __lt__(self, other):
        if not isinstance(other, Student):
            return NotImplemented
        return (self.gpa, self.name) < (other.gpa, other.name)

    def __repr__(self):
        return f"{self.name}({self.year}, {self.gpa})"

class Student:
    def __init__(self):
        pass

def main():
    nums = LinkedList([5, 1, 2, 9, 6])
    nums.sort()
    print(nums)

if __name__== "__main__":
    main()