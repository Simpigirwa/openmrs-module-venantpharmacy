<!DOCTYPE html>
<html>
<head>
    <title>Venant Pharmacy</title>
    <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/moduleResources/venantpharmacy/css/style.css" />
    <style>
        .dashboard {
            display: flex;
            flex-wrap: wrap;
            margin: 20px;
        }
        .col-md-4 {
            width: 33.33%;
            padding: 15px;
            box-sizing: border-box;
        }
        .panel {
            border-radius: 5px;
            box-shadow: 0 1px 3px rgba(0,0,0,0.2);
        }
        .panel-primary {
            border: 1px solid #337ab7;
        }
        .panel-primary .panel-heading {
            background-color: #337ab7;
            color: white;
            padding: 10px;
            border-radius: 5px 5px 0 0;
        }
        .panel-success {
            border: 1px solid #5cb85c;
        }
        .panel-success .panel-heading {
            background-color: #5cb85c;
            color: white;
            padding: 10px;
            border-radius: 5px 5px 0 0;
        }
        .panel-info {
            border: 1px solid #5bc0de;
        }
        .panel-info .panel-heading {
            background-color: #5bc0de;
            color: white;
            padding: 10px;
            border-radius: 5px 5px 0 0;
        }
        .panel-body {
            padding: 15px;
            background-color: #f9f9f9;
        }
        .panel-body ul {
            list-style: none;
            padding: 0;
            margin: 0;
        }
        .panel-body li {
            margin: 10px 0;
        }
        .panel-body a {
            color: #337ab7;
            text-decoration: none;
        }
        .panel-body a:hover {
            text-decoration: underline;
        }
        h1 {
            text-align: center;
            color: #333;
        }
    </style>
</head>
<body>
    <div class="container">
        <h1>Venant Pharmacy Management</h1>
        
        <div class="dashboard">
            <div class="col-md-4">
                <div class="panel panel-primary">
                    <div class="panel-heading">
                        <h3 class="panel-title">Medicament Management</h3>
                    </div>
                    <div class="panel-body">
                        <ul>
                            <li><a href="${pageContext.request.contextPath}/module/venantpharmacy/medicament/list">View All Medicaments</a></li>
                            <li><a href="${pageContext.request.contextPath}/module/venantpharmacy/medicament/available">View Available Medicaments</a></li>
                            <li><a href="${pageContext.request.contextPath}/module/venantpharmacy/medicament/upload">Upload New Item</a></li>
                        </ul>
                    </div>
                </div>
            </div>
            
            <div class="col-md-4">
                <div class="panel panel-success">
                    <div class="panel-heading">
                        <h3 class="panel-title">Stock Management</h3>
                    </div>
                    <div class="panel-body">
                        <ul>
                            <li><a href="${pageContext.request.contextPath}/module/venantpharmacy/stock/check">Check Pharmacy Stock</a></li>
                        </ul>
                    </div>
                </div>
            </div>
            
            <div class="col-md-4">
                <div class="panel panel-info">
                    <div class="panel-heading">
                        <h3 class="panel-title">Reports</h3>
                    </div>
                    <div class="panel-body">
                        <ul>
                            <li><a href="${pageContext.request.contextPath}/module/venantpharmacy/report/view">View Pharmacy Report</a></li>
                        </ul>
                    </div>
                </div>
            </div>
        </div>
    </div>
</body>
</html>