function makeStar(){
    var n = Number(document.getElementById("number").value)
    var output = "";

    for(var i=0; i<n; i++){
    for(var x=1; x<=(n - i - 1); x++){
        output = output + "&nbsp;";
        } 
    for(var x=1; x<=(2*i + 1); x++) {
                output = output + "*";
            }
            output= "<h3>"+output+"<h3/>"; 
            }
    for (let i = n - 2; i >= 0; i--) {

        for (let j = 0; j < n - i - 1; j++) {
            output += "&nbsp;";
        }

        for (let j = 0; j < 2 * i + 1; j++) {
            output = output + "*";  
        }
        output= "<h3>"+output+"<h3/>";
            }  
 document.getElementById("output").innerHTML = output;
        }