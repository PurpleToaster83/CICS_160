class Stack:
    def __init__(self):
        self.coll = list()

    def push(self, item):
        self.coll.append(item)

    def peak(self):
        return self.coll[-1]

    def pop(self):
        return self.coll.pop()

    def is_empty(self):
        return not len(self.coll)