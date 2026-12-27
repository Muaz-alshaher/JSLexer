
var s1 = 'single quotes';
var s2 = "double quotes";
var s3 = 'It\'s escaped';
var s4 = "say \"hi\"";
var s5 = 'say "hi"';
var s6 = "it's fine";
var s7 = "back\\slash";
var s8 = 'tab\there\nnewline';
var s9 = "\x41 A \u{1F600}";
var s10 = '';
var s11 = "";
var s12 = "http://example.com";
var s13 = '/* not a comment */';
var s14 = "${not_a_template}";
var s15 = "back`tick";
var s16 = '\0';

var m1 = "first line \
second line";
var m2 = 'a\
b\
c';                                // ONE STRING token over three lines


var name = 10;
var a = 4;
var b = 4;
var c = 4;
var d = 4;
var t1 = `plain template`;
var t2 = ``;
var t3 = `line one
line two
line three`;
var t4 = `hello ${name}!`;
var t5 = `${a}${b}${c}`;
var t6 = `sum: ${1 + 2}, str: ${'x' + "y"}`;
var t7 = `price: $5, brace: {}`;
var t8 = `escaped \` backtick and \${ not an expr }`;
var t9 = `a ${ `b ${ `c ${d}` }` } e`;

var t13 = `back\\slash and \n escape`;


var c1 = 1; // trailing comment
/* block comment on one line */
/* block comment
   over several
   lines */
/** doc comment **/
/**/
/***/
/* // inside block */
// /* inside line comment
var c2 = 2; /* inline */ var c3 = 3;
var c4 = "a" /* between tokens */ + "b";


var n1 = 42;
var n2 = 1_000_000;
var n3 = 3.14;
var n4 = .5;
var n5 = 5.;
var n6 = 1e3;
var n7 = 2.5E-3;
var n8 = 0xFF;
var n9 = 0o17;
var n10 = 0b1010;
var n11 = 123n;
var n12 = 0xFFn;
var n13 = 1_0.0_1;
var n14 = 0;