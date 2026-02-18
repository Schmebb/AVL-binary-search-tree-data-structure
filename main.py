import matplotlib.pyplot as plt

data = []
with open("points.txt", "r") as file:
    for line in file:

        numbers = list(map(float, line.split("\t")))  # Convert split strings to integers


        if len(numbers) == 5:  # Ensure exactly 4 numbers are read
            a, b, c, d, e = numbers
            #print(a, b, c, d)  # Process the numbers as needed
            num = [a, b, c, d, e]
            #print(num)
            data.append(num)



# x and y values for the first graph
xNumber = []
yNumberInsertOp = []
yNumberSearchOp = []
yAveInsertOp = []
yPredictedSearch = []
for i in range(0, len(data)):
    xNumber.append(data[i][3])  #adds 5,50,500,..
    yNumberInsertOp.append(data[i][0]) #6,218,38..
    yNumberSearchOp.append(data[i][1]) #1387,29175
    yAveInsertOp.append(data[i][2]) #11,3904  nlog(n)
    yPredictedSearch.append(data[i][4])  #log(n)

plt.subplot(1,2,1)
plt.plot(xNumber, yNumberInsertOp,label="Actual Insert")
plt.plot(xNumber, yAveInsertOp, label="Theoretical Insert")
plt.xlabel('n')
plt.ylabel('number of comparisons')
plt.title('Insert Comparisons')

plt.legend()

plt.subplot(1, 2, 2)
plt.plot(xNumber, yNumberSearchOp, label="Actual Search")
plt.plot(xNumber, yPredictedSearch, label="Theoretical Search")

plt.xlabel('n')
plt.ylabel('number of comparisons')
plt.title('Search Comparisons')

plt.legend()

plt.tight_layout()  # adjust layout to prevent overlap
plt.savefig("output.png")  # Saves the graph as an image file


