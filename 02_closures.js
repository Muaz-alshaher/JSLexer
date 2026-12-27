// a function that returns a function: the inner one "remembers" greeting
function createGreeting(greeting) {
    return function(name) {
        return `${greeting} ${name}!`;
    };
}

let sayHello = createGreeting("Hello");
console.log(sayHello("Ben"));

// a counter whose variable nobody can touch from outside
function createCounter() {
    let count = 0;
    return {
        increment: function() { count++; },
        getValue: () => count,
        clear: function() { count = 0; }
    };
}

let counter = createCounter();
counter.increment();
console.log(counter.getValue());

function createFortuneCookies() {
    const fortunes = [
        "A surprise is waiting for you around the corner.",
        'Embrace change; it brings new opportunities.'
    ];
    function rand(max) {
        return Math.floor(Math.random() * max);
    }
    function getAFortune() {
        let i = rand(fortunes.length);
        return fortunes[i];
    }
    return getAFortune;
}

let getFortune = createFortuneCookies();
console.log(`Your Fortune: ${ getFortune() }`);
