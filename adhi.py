def get_range():
    print("Enter the range to find odd numbers")
    start = int(input("Enter starting number: "))
    end = int(input("Enter ending number: "))
    return start, end


def find_odd_numbers(start, end):
    odd_list = []
    for num in range(start, end + 1):
        if num % 2 != 0:
            odd_list.append(num)
    return odd_list


def display_odd_numbers(odd_list):
    print("\nOdd Numbers are:")
    for num in odd_list:
        print(num, end=" ")
    print()


def count_odd_numbers(odd_list):
    print("\nTotal Odd Numbers:", len(odd_list))


def sum_odd_numbers(odd_list):
    total = sum(odd_list)
    print("Sum of Odd Numbers:", total)


def main():
    print("=== Odd Number Generator Program ===")
    
    start, end = get_range()
    
    if start > end:
        print("Invalid range! Start should be less than end.")
        return
    
    odd_numbers = find_odd_numbers(start, end)
    
    if not odd_numbers:
        print("No odd numbers found in this range.")
    else:
        display_odd_numbers(odd_numbers)
        count_odd_numbers(odd_numbers)
        sum_odd_numbers(odd_numbers)


# Run the program
if __name__ == "__main__":
    main()
