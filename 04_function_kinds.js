// 1) function declaration
function quack(num) {
    for (let i = 0; i < num; i++) {
        console.log("Quack!");
    }
}

// 2) function expression assigned to a variable
let fly = function(num) {
    for (let i = 0; i < num; i++) {
        console.log("Flying!");
    }
};

// 3) anonymous function expression where it is needed
setTimeout(function() {
    console.log("time is up");
}, 600000);

// 4) arrow functions: one parameter, many parameters, expression body, block body
let colas = products.filter((cola) => cola.name.includes("Cola"));
const add = (a, b) => a + b;
const double = x => x * 2;
let midiInterface;
if (midi) {
    midiInterface = (type) => {
        return type;
    };
}
