<!DOCTYPE html>
<html>
<head>
    <meta name="layout" content="main"/>
    <title>Venant Pharmacy</title>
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
                            <li><a href="${ui.pageLink('venantpharmacy', 'medicament/list')}">View All Medicaments</a></li>
                            <li><a href="${ui.pageLink('venantpharmacy', 'medicament/available')}">View Available Medicaments</a></li>
                            <li><a href="${ui.pageLink('venantpharmacy', 'medicament/upload')}">Upload New Item</a></li>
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
                            <li><a href="${ui.pageLink('venantpharmacy', 'stock/check')}">Check Pharmacy Stock</a></li>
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
                            <li><a href="${ui.pageLink('venantpharmacy', 'report/view')}">View Pharmacy Report</a></li>
                        </ul>
                    </div>
                </div>
            </div>
        </div>
    </div>
</body>
</html>