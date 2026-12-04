from collections import deque

def combine_to_linked(asc_list, desc_list):
    # works but can guarentee that you appending > n_prev so better way
    # because always pick the global minimum
    n = []
    min = None

    if(asc_list[0] > desc_list[-1]):
        n.append(desc_list.pop())
    else:
        n.append(asc_list.pop(0))

    while(asc_list and desc_list):
        if(asc_list[0] > desc_list[-1]):
            min = desc_list.pop()
        else:
            min = asc_list.pop(0)

        idx = 0
        while(idx < len(n) and min > n[idx]):
            idx += 1
        n.insert(idx, min)

    if(asc_list):
        while(asc_list):
            min = asc_list.pop()

            idx = 0
            while(idx < len(n) and min > n[idx]):
                idx += 1
            n.insert(idx, min)
    else:
        while(desc_list):
            min = desc_list.pop()

            idx = 0
            while(idx < len(n) and min > n[idx]):
                idx += 1
            n.insert(idx, min)  

    return n

def interweave(a, b, c): # bettew way using queues
    n = []
    joined = [a, b, c]
    i = 0

    while(all(e for e in joined)):
        n.append(joined[i % len(joined)].pop(0))
        i += 1

    for lis in joined:
        if not lis:
            joined.remove(lis)

    while(all(e for e in joined)):
        n.append(joined[i % len(joined)].pop(0))
        i += 1

    for lis in joined:
        if not lis:
            joined.remove(lis)

    n += joined.pop()
    return n

# def interweave(a, b, c):
#   # Wrap in deques to allow efficient O(1) pops from the front
#   # without modifying the original lists passed by the user.
#   queues = [deque(a), deque(b), deque(c)]
#   result = []

#   while queues:
#     # Filter out any lists that have run out of items
#     queues = [q for q in queues if q]
#     if not queues:
#       break

#     # Take one item from each remaining list in round-robin order
#     for q in queues:
#       result.append(q.popleft())

#   return result
    
def main():
    asc_list = [1, 3, 5]
    desc_list = [6, 4, 2]

    print(combine_to_linked(asc_list, desc_list))
    print(interweave([1,2,3], ["a", "b", "c"], ['5', '6', '7']))

if __name__ == "__main__":
    main()