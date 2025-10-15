// const prompt = require('prompt-sync')();
// let num = parseInt(prompt(" Enter a number : "));

// let temp = num;
// let sum = 0;

// while(temp > 0){
//    let digit = temp % 10;
//    sum = sum + digit;
//    temp = Math.floor(temp/10);
// }

// console.log(" sum of digit " + num + " is : " + sum);


const prompt = require("prompt-sync")();

let num = parseInt(prompt(" Enter a number : "));

let temp = num;
let sum = 0;

while(temp > 0){
   let digit = temp % 10;
   if(temp % 2  == 0 ){
      sum += digit;
   }

   temp = Math.floor(temp/10);
}

console.log(" sum of even digit  : " + sum);