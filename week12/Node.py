class Node:
    def __init__(self, val, prev=None, next=None):
        self.value = val
        self.next = next
        self.prev = prev

    def __str__(self):
        return str(self.value)

    def __repr__(self):
        return f"Node({self.value})"

    def get_val(self):
        return self.val

    def get_next(self):
        return self.next

    def get_prev(self):
        return self.prev

    def set_next(self, new_next):
        self.next = new_next

    def set_prev(self, new_prev):
        self.prev = new_prev

    def set_val(self, new_val):
        self.val = new_val

    def __eq__(self, other):
        return (self.val == other.get_val())

def print_ll(start):
    tmp = start
    while tmp != None:
        print(repr(tmp), "-> ", end='')
        tmp = tmp.next
    print('None')

def search(start:Node, target):
    i = 0
    while start != None:
        if(start.value == target):
            return i
        i += 1
        start = start.next
    raise ValueError

def search_better(start:Node, target):
    while start != None:
        if(start.value is target): # is uses strict comparison
            return start
        start = start.next
    raise ValueError("target was not contained within the list")

def search_even_better(start:Node, target):
    while start != None:
        if(isinstance(start.value, type(target)) and start.value == target):
            return start
        start = start.next
    raise ValueError("target was not contained within the list")

def remove(start, val_to_remove):
    '''remove returns the new start of the list'''
    if(start == None):
        return None
    # node_to_remove = search_even_better(start, val_to_remove)
    if(start.value == val_to_remove):
        # do something special if remove first item
        start = start.next
        return start
    else: # it's not the first item
        tr = start
        found = False
        while start.next != None and not found:
            if(start.next.value == val_to_remove):
                found = True
            else:
                start = start.next
        if not found:
            raise ValueError("Item not found in list")
    to_remove = start.next
    start.next = start.next.next
    to_remove.next = None
    return tr

nodeA= Node([2])
nodeB = Node([2.0])
nodeC = Node([1])
nodeD = Node([5])
nodeA.next = nodeB
nodeB.next = nodeC
nodeC.next = nodeD
head = nodeA
tmp = head
print_ll(head)
head = remove(head, [5])
print_ll(head)
# print(repr(search_even_better(head, [2.0])))
