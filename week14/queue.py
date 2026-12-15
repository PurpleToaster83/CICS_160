class Queue:
    def __init__(self):
        self.coll = list()

    def push(self, item):
        self.coll.append(item)

    def peak(self):
        return self.coll[0]

    def pop(self):
        return self.coll.pop(0)

    def is_empty(self):
        return not len(self.coll)