from math import log2
from random import randint


INSERTION_SORT_THRESHOLD = 16


def insertionSort(A, left, right):
    for i in range(left + 1, right + 1):
        key = A[i]
        j = i - 1

        while j >= left and A[j] > key:
            A[j + 1] = A[j]
            j -= 1

        A[j + 1] = key


def partition(A, left, right):
    mid = left + (right - left) // 2
    pivot = A[mid]
    A[mid], A[right] = A[right], A[mid]

    store_index = left
    for i in range(left, right):
        if A[i] < pivot:
            A[store_index], A[i] = A[i], A[store_index]
            store_index += 1

    A[store_index], A[right] = A[right], A[store_index]
    return store_index


def heapify(A, start, heap_size, root):
    largest = root
    left = 2 * root + 1
    right = 2 * root + 2

    if left < heap_size and A[start + left] > A[start + largest]:
        largest = left

    if right < heap_size and A[start + right] > A[start + largest]:
        largest = right

    if largest != root:
        A[start + root], A[start + largest] = A[start + largest], A[start + root]
        heapify(A, start, heap_size, largest)


def heapSort(A, left, right):
    heap_size = right - left + 1

    for i in range(heap_size // 2 - 1, -1, -1):
        heapify(A, left, heap_size, i)

    for i in range(heap_size - 1, 0, -1):
        A[left], A[left + i] = A[left + i], A[left]
        heapify(A, left, i, 0)


def introSortUtil(A, left, right, max_depth):
    size = right - left + 1

    if size <= 1:
        return

    if size <= INSERTION_SORT_THRESHOLD:
        insertionSort(A, left, right)
        return

    if max_depth == 0:
        heapSort(A, left, right)
        return

    pivot = partition(A, left, right)
    introSortUtil(A, left, pivot - 1, max_depth - 1)
    introSortUtil(A, pivot + 1, right, max_depth - 1)


def introSort(A):
    if len(A) <= 1:
        return

    max_depth = 2 * int(log2(len(A)))
    introSortUtil(A, 0, len(A) - 1, max_depth)


A = [randint(0, 100) for _ in range(10)]
print(A)
introSort(A)
print(A)
