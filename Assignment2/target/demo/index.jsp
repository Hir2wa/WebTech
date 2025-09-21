<!DOCTYPE html>
<html lang="en">
  <head>
    <meta charset="UTF-8" />
    <meta name="viewport" content="width=device-width, initial-scale=1.0" />
    <title>Advanced Calculator</title>
    <style>
      body {
        font-family: Arial, sans-serif;
        margin: 20px;
      }
      form {
        max-width: 300px;
      }
      label,
      input {
        display: block;
        margin-bottom: 10px;
      }
      input[type="number"] {
        width: 100%;
        padding: 5px;
      }
      input[type="submit"] {
        padding: 10px 20px;
        background-color: #007bff;
        color: white;
        border: none;
        cursor: pointer;
      }
      input[type="submit"]:hover {
        background-color: #0056b3;
      }
    </style>
  </head>
  <body>
    <h1>Advanced Calculator</h1>
    <form action="CalculatorServlet" method="post">
      <label for="firstNumber">First Number:</label>
      <input type="number" id="firstNumber" name="firstNumber" required />

      <label for="secondNumber">Second Number:</label>
      <input type="number" id="secondNumber" name="secondNumber" required />

      <label for="age">Age:</label>
      <input type="number" id="age" name="age" required />

      <input type="submit" value="Calculate" />
    </form>
  </body>
</html>
