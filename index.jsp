<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Parallel File System Processing Tool</title>

    <style>
        /* Page Background */
        body {
            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
            background: linear-gradient(135deg, #667eea, #764ba2);
            height: 100vh;
            margin: 0;
            display: flex;
            align-items: center;
            justify-content: center;
        }

        /* Container Card */
        .container {
            background: #fff;
            width: 420px;
            padding: 30px 40px;
            border-radius: 15px;
            box-shadow: 0px 4px 20px rgba(0, 0, 0, 0.15);
            animation: fadeIn 1s ease;
        }

        /* Animation */
        @keyframes fadeIn {
            from { opacity: 0; transform: translateY(15px); }
            to { opacity: 1; transform: translateY(0); }
        }

        /* Title */
        h2 {
            text-align: center;
            color: #4a4a4a;
            margin-bottom: 25px;
        }

        /* Labels */
        label {
            font-weight: 600;
            color: #333;
            display: block;
            margin-bottom: 6px;
            margin-top: 15px;
        }

        /* Inputs */
        input[type="text"] {
            width: 100%;
            padding: 10px;
            border: 1px solid #ccc;
            border-radius: 6px;
            font-size: 14px;
            transition: 0.3s;
        }

        input[type="text"]:focus {
            border-color: #667eea;
            outline: none;
            box-shadow: 0 0 5px rgba(102, 126, 234, 0.3);
        }

        /* Radio Buttons */
        .radio-group {
            margin: 10px 0;
        }

        .radio-group label {
            font-weight: normal;
            color: #444;
            display: flex;
            align-items: center;
            gap: 8px;
        }

        /* Submit Button */
        input[type="submit"] {
            width: 100%;
            background: linear-gradient(135deg, #667eea, #764ba2);
            color: #fff;
            border: none;
            padding: 12px;
            border-radius: 6px;
            font-size: 15px;
            font-weight: bold;
            cursor: pointer;
            margin-top: 20px;
            transition: 0.3s ease;
        }

        input[type="submit"]:hover {
            background: linear-gradient(135deg, #5a67d8, #6b46c1);
            transform: scale(1.03);
        }

        /* Note Section */
        small {
            display: block;
            margin-top: 20px;
            text-align: center;
            color: #555;
            font-size: 13px;
        }
    </style>
</head>
<body>
    <div class="container">
        <h2>Parallel File System Processing Tool</h2>

        <form action="FileProcessorServlet" method="post">
            <label>Enter Folder Path (with text files):</label>
            <input type="text" name="folderPath" placeholder="e.g. C:\\ParallelData" required>

            <label>Select Operation:</label>
            <div class="radio-group">
                <label><input type="radio" name="operation" value="wordcount" required> Word Count</label>
                <label><input type="radio" name="operation" value="pattern" required> Pattern Search</label>
                <label><input type="radio" name="operation" value="transform" required> Transformation (Uppercase)</label>
            </div>

            <label>Enter Pattern (for Pattern Search):</label>
            <input type="text" name="pattern" placeholder="Enter search keyword">

            <input type="submit" value="Process Files">
        </form>

        <small><b>Note:</b> Place multiple .txt files inside the specified folder before running.</small>
    </div>
</body>
</html>
