async function load(url) {
    const data = await fetch(url);
    return data;
}

const run = async () => await load("x");

class Counter {
    count = 0;
    inc() {
        this.count += 1;
    }
}

try {
    throw new Error("bad");
} catch (e) {
    console.log(-e);
} finally {
    done = true;
}

switch (mode) {
    case 1:
        break;
    default:
        mode = 2;
}

for (const item of items) {
    if (!item) continue;
}

do {
    i--;
} while (i > 0);
let list = [1, 2];
let obj = { a: 1, list };
let text = `hi ${obj.a}`;
let [x, ...rest] = list;
let { a = 5 } = obj;
tag`hello`;