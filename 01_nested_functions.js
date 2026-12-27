function outerFunction() {
    let outerVariable = "I'm outside!";

    function innerFunction() {
        let innerVariable = "I'm inside!";
        console.log(innerVariable);
        console.log(outerVariable);
    }

    console.log(outerVariable);
    innerFunction();
}
