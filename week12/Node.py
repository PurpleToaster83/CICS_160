class Node:
    def __init__(self, val):
        self.value = val
        self.next = None
        # could have a prev pointer

    def __str__(self):
        return str(self.value)

    def __repr__(self):
        return f"Node({self.value})"

node1= Node(2)
node2 = Node(2.0)
node3 = Node(1)
node1.next = node2
node2.next = node3
head = node1
tmp = head

while tmp != None:
    print(repr(tmp) , '-> ', end='')
    tmp = tmp.next
print("None")