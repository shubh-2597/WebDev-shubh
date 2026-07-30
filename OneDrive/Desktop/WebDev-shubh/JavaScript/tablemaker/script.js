function table(){
    var input_value = document.getElementById("number").value;
    var final_value = "";
    if (input_value == "") {
    alert("Please enter a number.");
    return;
}

    for (var i=0; i<=10; i++){
        final_value = final_value + "<tr><td>" + input_value + "</td><td>" + "x" +"</td><td>" + i + "</td><td>" + "=" +"</td><td>" + (input_value*i) + "</td>" + "</tr>"
    }
    document.getElementById("result").innerHTML = final_value;
}
document.getElementById("table").style.display = "block";