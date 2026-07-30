var images = [
    "spider1.png",
    "spider2.png",
    "spider3.jpg",
    "spider4.jpg",
    "spider5.jpg"
];
var index =0;

document.getElementById("spider").src = images[index];

// setInterval(() => {
//  nextfun();
// }, 1000);

function prevfun(){
   index--;
   if(index< 0 ){
    index = images.length -1;
   }
   document.getElementById("spider").src = images[index];
}
function nextfun(){
   index++;
   if(index >= images.length ){
    index = 0;
   }
   document.getElementById("spider").src = images[index];
}