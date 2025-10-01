import pandas as pd

data = {
    'ID': [1, 2, 3, 4, 5],
    'Name': ['Car A', 'Car B', 'Car C', 'Car D', 'Car E'],
    'Price': [25000, 30000, 35000, 40000, 45000]
}

# create data frame from the data above
df = pd.DataFrame(data)

# export data frame to excel sheet
df.to_excel('output.xlsx', index=False)