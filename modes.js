
// Test 1: DEFAULT_MODE
const name = "Muaz";
let age = 25;
const active = true;

// Test 2: SINGLE_STRING_MODE
const single = 'Hello World';
const escaped = 'It\'s a "beautiful" day';

// Test 3: DOUBLE_STRING_MODE
const double = "Hello World";
const escapedDouble = "He said \"Hello\"";


// Test 5: TEMPLATE_MODE without expressions
const message = `Hello
World
JavaScript`;

// Test 6: TEMPLATE_MODE with one expression
const total = `Total: ${price * quantity}`;

// Test 7: TEMPLATE_MODE with multiple expressions
const info = `Name: ${name}, Age: ${age}`;

// Test 8: TEMPLATE_EXPR_MODE with nested braces
const user = `User: ${{ name: "Ali", profile: { age: 20 } }.name}`;

// Test 9: Nested Template Literals
const nested = `Outer ${`Inner ${name}`} End`;

// Test 10: String inside template expression
const greeting = `Message: ${"Hello" + ' World'}`;

// Test 11: Comment inside template expression
const result = `Result: ${value /* comment */ + 10}`;

// Test 12: Operators inside template expression
const calculation = `Result: ${a >= b && c !== d ? a + b : a - b}`;
