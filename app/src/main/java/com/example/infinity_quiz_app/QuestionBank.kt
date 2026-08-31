package com.example.infinity_quiz_app

object QuestionBank {

    private val allQuestions = listOf(
        Question(
            topic = "Java",
            difficulty = "Easy",
            question = "Which keyword declares a Java class?",
            options = listOf(
                "class",
                "struct",
                "define",
                "module"
            ),
            correctAnswer = "class"
        ),

        Question(
            topic = "Java",
            difficulty = "Easy",
            question = "Which method starts a Java application?",
            options = listOf(
                "public static void main(String[] args)",
                "start()",
                "run()",
                "init()"
            ),
            correctAnswer = "public static void main(String[] args)"
        ),

        Question(
            topic = "Java",
            difficulty = "Easy",
            question = "Which keyword creates an object?",
            options = listOf(
                "new",
                "create",
                "make",
                "object"
            ),
            correctAnswer = "new"
        ),

        Question(
            topic = "Java",
            difficulty = "Easy",
            question = "Which type stores true or false?",
            options = listOf(
                "boolean",
                "bit",
                "bool",
                "logical"
            ),
            correctAnswer = "boolean"
        ),

        Question(
            topic = "Java",
            difficulty = "Easy",
            question = "Which keyword extends a class?",
            options = listOf(
                "extends",
                "inherits",
                "implements",
                "super"
            ),
            correctAnswer = "extends"
        ),

        Question(
            topic = "Java",
            difficulty = "Easy",
            question = "Which keyword implements an interface?",
            options = listOf(
                "implements",
                "extends",
                "inherits",
                "interface"
            ),
            correctAnswer = "implements"
        ),

        Question(
            topic = "Java",
            difficulty = "Easy",
            question = "Which keyword refers to the current object?",
            options = listOf(
                "this",
                "self",
                "current",
                "object"
            ),
            correctAnswer = "this"
        ),

        Question(
            topic = "Java",
            difficulty = "Easy",
            question = "Which keyword refers to the parent object context?",
            options = listOf(
                "super",
                "parent",
                "base",
                "extends"
            ),
            correctAnswer = "super"
        ),

        Question(
            topic = "Java",
            difficulty = "Easy",
            question = "Which type stores whole numbers?",
            options = listOf(
                "int",
                "float",
                "char",
                "boolean"
            ),
            correctAnswer = "int"
        ),

        Question(
            topic = "Java",
            difficulty = "Easy",
            question = "Which type stores one character?",
            options = listOf(
                "char",
                "String",
                "byte",
                "text"
            ),
            correctAnswer = "char"
        ),

        Question(
            topic = "Java",
            difficulty = "Easy",
            question = "Which type stores text?",
            options = listOf(
                "String",
                "char",
                "text",
                "stringType"
            ),
            correctAnswer = "String"
        ),

        Question(
            topic = "Java",
            difficulty = "Easy",
            question = "Which keyword makes a variable non-reassignable?",
            options = listOf(
                "final",
                "const",
                "fixed",
                "static"
            ),
            correctAnswer = "final"
        ),

        Question(
            topic = "Java",
            difficulty = "Easy",
            question = "Which modifier allows access from any class?",
            options = listOf(
                "public",
                "private",
                "protected",
                "internal"
            ),
            correctAnswer = "public"
        ),

        Question(
            topic = "Java",
            difficulty = "Easy",
            question = "Which modifier restricts access to the declaring class?",
            options = listOf(
                "private",
                "public",
                "protected",
                "internal"
            ),
            correctAnswer = "private"
        ),

        Question(
            topic = "Java",
            difficulty = "Easy",
            question = "Which keyword defines a class member shared by the class?",
            options = listOf(
                "static",
                "shared",
                "global",
                "class"
            ),
            correctAnswer = "static"
        ),

        Question(
            topic = "Java",
            difficulty = "Easy",
            question = "Which operator adds numbers?",
            options = listOf(
                "+",
                "&",
                "*",
                "%"
            ),
            correctAnswer = "+"
        ),

        Question(
            topic = "Java",
            difficulty = "Easy",
            question = "Which operator compares primitive equality?",
            options = listOf(
                "==",
                "=",
                "===",
                "equals"
            ),
            correctAnswer = "=="
        ),

        Question(
            topic = "Java",
            difficulty = "Easy",
            question = "Which statement makes a decision?",
            options = listOf(
                "if",
                "for",
                "import",
                "package"
            ),
            correctAnswer = "if"
        ),

        Question(
            topic = "Java",
            difficulty = "Easy",
            question = "Which loop is commonly used with a counter?",
            options = listOf(
                "for",
                "if",
                "switch",
                "try"
            ),
            correctAnswer = "for"
        ),

        Question(
            topic = "Java",
            difficulty = "Easy",
            question = "Which keyword exits a loop?",
            options = listOf(
                "break",
                "stop",
                "exit",
                "leave"
            ),
            correctAnswer = "break"
        ),

        Question(
            topic = "Java",
            difficulty = "Easy",
            question = "Which keyword skips the current loop iteration?",
            options = listOf(
                "continue",
                "skip",
                "next",
                "pass"
            ),
            correctAnswer = "continue"
        ),

        Question(
            topic = "Java",
            difficulty = "Easy",
            question = "Which keyword begins exception handling?",
            options = listOf(
                "try",
                "catch",
                "throw",
                "handle"
            ),
            correctAnswer = "try"
        ),

        Question(
            topic = "Java",
            difficulty = "Easy",
            question = "Which keyword catches an exception?",
            options = listOf(
                "catch",
                "try",
                "throw",
                "except"
            ),
            correctAnswer = "catch"
        ),

        Question(
            topic = "Java",
            difficulty = "Easy",
            question = "Which package contains ArrayList?",
            options = listOf(
                "java.util",
                "java.io",
                "java.lang",
                "java.net"
            ),
            correctAnswer = "java.util"
        ),

        Question(
            topic = "Java",
            difficulty = "Easy",
            question = "Which class is the root of Java's class hierarchy?",
            options = listOf(
                "Object",
                "Class",
                "Root",
                "Base"
            ),
            correctAnswer = "Object"
        ),

        Question(
            topic = "Java",
            difficulty = "Medium",
            question = "Which collection allows duplicates and preserves insertion order?",
            options = listOf(
                "ArrayList",
                "HashSet",
                "TreeSet",
                "HashMap"
            ),
            correctAnswer = "ArrayList"
        ),

        Question(
            topic = "Java",
            difficulty = "Medium",
            question = "Which collection stores unique elements?",
            options = listOf(
                "HashSet",
                "ArrayList",
                "LinkedList",
                "HashMap"
            ),
            correctAnswer = "HashSet"
        ),

        Question(
            topic = "Java",
            difficulty = "Medium",
            question = "Which interface represents key-value mappings?",
            options = listOf(
                "Map",
                "List",
                "Set",
                "Queue"
            ),
            correctAnswer = "Map"
        ),

        Question(
            topic = "Java",
            difficulty = "Medium",
            question = "Which map keeps keys sorted?",
            options = listOf(
                "TreeMap",
                "HashMap",
                "ArrayList",
                "HashSet"
            ),
            correctAnswer = "TreeMap"
        ),

        Question(
            topic = "Java",
            difficulty = "Medium",
            question = "What is method overloading?",
            options = listOf(
                "Same name with different parameter lists",
                "Replacing a parent method",
                "Hiding a field",
                "Creating threads"
            ),
            correctAnswer = "Same name with different parameter lists"
        ),

        Question(
            topic = "Java",
            difficulty = "Medium",
            question = "What is method overriding?",
            options = listOf(
                "Subclass provides a new implementation of an inherited method",
                "Same method with different parameters",
                "Hiding a field",
                "Overloading constructors"
            ),
            correctAnswer = "Subclass provides a new implementation of an inherited method"
        ),

        Question(
            topic = "Java",
            difficulty = "Medium",
            question = "Which keyword prevents class inheritance?",
            options = listOf(
                "final",
                "abstract",
                "private",
                "static"
            ),
            correctAnswer = "final"
        ),

        Question(
            topic = "Java",
            difficulty = "Medium",
            question = "Which keyword declares an abstract class?",
            options = listOf(
                "abstract",
                "virtual",
                "base",
                "interface"
            ),
            correctAnswer = "abstract"
        ),

        Question(
            topic = "Java",
            difficulty = "Medium",
            question = "Which interface represents a task returning no result?",
            options = listOf(
                "Runnable",
                "Callable",
                "Supplier",
                "Consumer"
            ),
            correctAnswer = "Runnable"
        ),

        Question(
            topic = "Java",
            difficulty = "Medium",
            question = "Which interface represents a task that returns a result?",
            options = listOf(
                "Callable",
                "Runnable",
                "Consumer",
                "Predicate"
            ),
            correctAnswer = "Callable"
        ),

        Question(
            topic = "Java",
            difficulty = "Medium",
            question = "Which class builds mutable character sequences?",
            options = listOf(
                "StringBuilder",
                "String",
                "CharBuffer",
                "Character"
            ),
            correctAnswer = "StringBuilder"
        ),

        Question(
            topic = "Java",
            difficulty = "Medium",
            question = "Which exception is unchecked?",
            options = listOf(
                "NullPointerException",
                "IOException",
                "SQLException",
                "ClassNotFoundException"
            ),
            correctAnswer = "NullPointerException"
        ),

        Question(
            topic = "Java",
            difficulty = "Medium",
            question = "Which block normally runs after try/catch?",
            options = listOf(
                "finally",
                "after",
                "cleanup",
                "finalize"
            ),
            correctAnswer = "finally"
        ),

        Question(
            topic = "Java",
            difficulty = "Medium",
            question = "Which keyword declares exceptions in a method signature?",
            options = listOf(
                "throws",
                "throw",
                "catch",
                "raise"
            ),
            correctAnswer = "throws"
        ),

        Question(
            topic = "Java",
            difficulty = "Medium",
            question = "Which keyword actually throws an exception?",
            options = listOf(
                "throw",
                "throws",
                "catch",
                "raise"
            ),
            correctAnswer = "throw"
        ),

        Question(
            topic = "Java",
            difficulty = "Medium",
            question = "Which interface is a parent of Collection?",
            options = listOf(
                "Iterable",
                "Iterator",
                "Serializable",
                "Cloneable"
            ),
            correctAnswer = "Iterable"
        ),

        Question(
            topic = "Java",
            difficulty = "Medium",
            question = "Which interface traverses collection elements?",
            options = listOf(
                "Iterator",
                "Iterable",
                "Scanner",
                "Stream"
            ),
            correctAnswer = "Iterator"
        ),

        Question(
            topic = "Java",
            difficulty = "Medium",
            question = "Which functional interface returns a boolean?",
            options = listOf(
                "Predicate",
                "Function",
                "Consumer",
                "Supplier"
            ),
            correctAnswer = "Predicate"
        ),

        Question(
            topic = "Java",
            difficulty = "Medium",
            question = "Which functional interface accepts one value and returns a value?",
            options = listOf(
                "Function",
                "Consumer",
                "Predicate",
                "Supplier"
            ),
            correctAnswer = "Function"
        ),

        Question(
            topic = "Java",
            difficulty = "Medium",
            question = "Which functional interface accepts a value and returns nothing?",
            options = listOf(
                "Consumer",
                "Supplier",
                "Function",
                "Predicate"
            ),
            correctAnswer = "Consumer"
        ),

        Question(
            topic = "Java",
            difficulty = "Medium",
            question = "Which functional interface supplies a value without input?",
            options = listOf(
                "Supplier",
                "Consumer",
                "Function",
                "Predicate"
            ),
            correctAnswer = "Supplier"
        ),

        Question(
            topic = "Java",
            difficulty = "Medium",
            question = "What does Optional represent?",
            options = listOf(
                "A value that may be absent",
                "A thread",
                "A file",
                "A database"
            ),
            correctAnswer = "A value that may be absent"
        ),

        Question(
            topic = "Java",
            difficulty = "Medium",
            question = "Which stream operation transforms elements?",
            options = listOf(
                "map",
                "filter",
                "reduce",
                "collect"
            ),
            correctAnswer = "map"
        ),

        Question(
            topic = "Java",
            difficulty = "Medium",
            question = "Which stream operation keeps matching elements?",
            options = listOf(
                "filter",
                "map",
                "peek",
                "flatMap"
            ),
            correctAnswer = "filter"
        ),

        Question(
            topic = "Java",
            difficulty = "Medium",
            question = "Which stream operation combines elements into one result?",
            options = listOf(
                "reduce",
                "map",
                "filter",
                "peek"
            ),
            correctAnswer = "reduce"
        ),

        Question(
            topic = "Java",
            difficulty = "Hard",
            question = "Where are ordinary Java objects allocated?",
            options = listOf(
                "Heap",
                "Stack",
                "Register",
                "Code cache"
            ),
            correctAnswer = "Heap"
        ),

        Question(
            topic = "Java",
            difficulty = "Hard",
            question = "Where are method call frames stored?",
            options = listOf(
                "Stack",
                "Heap",
                "Metaspace",
                "Code cache"
            ),
            correctAnswer = "Stack"
        ),

        Question(
            topic = "Java",
            difficulty = "Hard",
            question = "What is garbage collection?",
            options = listOf(
                "Automatic reclamation of unreachable objects",
                "Bytecode compilation",
                "Thread creation",
                "Class loading"
            ),
            correctAnswer = "Automatic reclamation of unreachable objects"
        ),

        Question(
            topic = "Java",
            difficulty = "Hard",
            question = "What does synchronized provide?",
            options = listOf(
                "Mutual exclusion and memory visibility guarantees",
                "Serialization",
                "Database locking",
                "Garbage collection"
            ),
            correctAnswer = "Mutual exclusion and memory visibility guarantees"
        ),

        Question(
            topic = "Java",
            difficulty = "Hard",
            question = "Which keyword affects visibility of field reads/writes between threads?",
            options = listOf(
                "volatile",
                "transient",
                "native",
                "finalize"
            ),
            correctAnswer = "volatile"
        ),

        Question(
            topic = "Java",
            difficulty = "Hard",
            question = "What is a race condition?",
            options = listOf(
                "A result depends on timing of concurrent operations",
                "A syntax error",
                "A memory allocation",
                "A compile warning"
            ),
            correctAnswer = "A result depends on timing of concurrent operations"
        ),

        Question(
            topic = "Java",
            difficulty = "Hard",
            question = "What is deadlock?",
            options = listOf(
                "Threads wait indefinitely for resources held by each other",
                "A normal thread finish",
                "A JVM restart",
                "A GC cycle"
            ),
            correctAnswer = "Threads wait indefinitely for resources held by each other"
        ),

        Question(
            topic = "Java",
            difficulty = "Hard",
            question = "Which service manages reusable thread pools?",
            options = listOf(
                "ExecutorService",
                "ThreadService",
                "RunnablePool",
                "TaskExecutorOnly"
            ),
            correctAnswer = "ExecutorService"
        ),

        Question(
            topic = "Java",
            difficulty = "Hard",
            question = "What does Future represent?",
            options = listOf(
                "A result that may become available later",
                "A lock",
                "A class loader",
                "A memory region"
            ),
            correctAnswer = "A result that may become available later"
        ),

        Question(
            topic = "Java",
            difficulty = "Hard",
            question = "What is CompletableFuture useful for?",
            options = listOf(
                "Composing asynchronous computations",
                "Allocating memory",
                "Loading classes",
                "Defining annotations"
            ),
            correctAnswer = "Composing asynchronous computations"
        ),

        Question(
            topic = "Java",
            difficulty = "Hard",
            question = "What is JIT compilation?",
            options = listOf(
                "Compiling hot bytecode to native code at runtime",
                "Compiling source only",
                "Converting Java to HTML",
                "Encrypting bytecode"
            ),
            correctAnswer = "Compiling hot bytecode to native code at runtime"
        ),

        Question(
            topic = "Java",
            difficulty = "Hard",
            question = "What is class loading?",
            options = listOf(
                "Loading class definitions into the JVM",
                "Creating tables",
                "Starting threads",
                "Allocating all objects"
            ),
            correctAnswer = "Loading class definitions into the JVM"
        ),

        Question(
            topic = "Java",
            difficulty = "Hard",
            question = "What does type erasure affect?",
            options = listOf(
                "Generic type information at runtime",
                "Primitive arithmetic",
                "Thread scheduling",
                "Exception syntax"
            ),
            correctAnswer = "Generic type information at runtime"
        ),

        Question(
            topic = "Java",
            difficulty = "Hard",
            question = "What is a bounded type parameter?",
            options = listOf(
                "A generic type restricted by a bound",
                "A fixed array",
                "A final class",
                "A private method"
            ),
            correctAnswer = "A generic type restricted by a bound"
        ),

        Question(
            topic = "Java",
            difficulty = "Hard",
            question = "What does PECS mean?",
            options = listOf(
                "Producer Extends Consumer Super",
                "Private Extends Class Static",
                "Producer Encapsulation Consumer Static",
                "Package Extends Consumer Scope"
            ),
            correctAnswer = "Producer Extends Consumer Super"
        ),

        Question(
            topic = "Java",
            difficulty = "Hard",
            question = "Which collection supports concurrent key-value access?",
            options = listOf(
                "ConcurrentHashMap",
                "ArrayList",
                "TreeSet",
                "StringBuilder"
            ),
            correctAnswer = "ConcurrentHashMap"
        ),

        Question(
            topic = "Java",
            difficulty = "Hard",
            question = "What is CopyOnWriteArrayList suited for?",
            options = listOf(
                "Many reads with relatively few writes",
                "Heavy writes",
                "Sorted key lookup",
                "Primitive arithmetic"
            ),
            correctAnswer = "Many reads with relatively few writes"
        ),

        Question(
            topic = "Java",
            difficulty = "Hard",
            question = "Which interface supports try-with-resources?",
            options = listOf(
                "AutoCloseable",
                "Disposable",
                "Resource",
                "ClosableOnly"
            ),
            correctAnswer = "AutoCloseable"
        ),

        Question(
            topic = "Java",
            difficulty = "Hard",
            question = "What is an immutable object?",
            options = listOf(
                "An object whose observable state cannot change after construction",
                "An object that cannot be allocated",
                "A private object",
                "A static object"
            ),
            correctAnswer = "An object whose observable state cannot change after construction"
        ),

        Question(
            topic = "Java",
            difficulty = "Hard",
            question = "What is reflection?",
            options = listOf(
                "Inspecting and interacting with types at runtime",
                "Compiling source",
                "Managing HTTP",
                "Scheduling threads"
            ),
            correctAnswer = "Inspecting and interacting with types at runtime"
        ),

        Question(
            topic = "Java",
            difficulty = "Hard",
            question = "What is a checked exception?",
            options = listOf(
                "An exception that must be caught or declared",
                "Any RuntimeException",
                "A warning",
                "A syntax error"
            ),
            correctAnswer = "An exception that must be caught or declared"
        ),

        Question(
            topic = "Java",
            difficulty = "Hard",
            question = "What is the Java Memory Model about?",
            options = listOf(
                "Rules for visibility and ordering between threads",
                "GC only",
                "File storage",
                "Network packets"
            ),
            correctAnswer = "Rules for visibility and ordering between threads"
        ),

        Question(
            topic = "Java",
            difficulty = "Hard",
            question = "What is a daemon thread?",
            options = listOf(
                "A thread that does not keep the JVM alive by itself",
                "A thread with high priority",
                "A system thread only",
                "A thread that cannot stop"
            ),
            correctAnswer = "A thread that does not keep the JVM alive by itself"
        ),

        Question(
            topic = "Java",
            difficulty = "Hard",
            question = "What is a record primarily for?",
            options = listOf(
                "Concise declaration of transparent data-carrying classes",
                "Thread management",
                "Database connections",
                "Exception handling"
            ),
            correctAnswer = "Concise declaration of transparent data-carrying classes"
        ),

        Question(
            topic = "Java",
            difficulty = "Hard",
            question = "What is an annotation?",
            options = listOf(
                "Metadata attached to program elements",
                "A thread",
                "A collection",
                "A primitive type"
            ),
            correctAnswer = "Metadata attached to program elements"
        ),

        Question(
            topic = "JavaScript",
            difficulty = "Easy",
            question = "Which keyword declares a block-scoped variable?",
            options = listOf(
                "let",
                "var",
                "define",
                "variable"
            ),
            correctAnswer = "let"
        ),

        Question(
            topic = "JavaScript",
            difficulty = "Easy",
            question = "Which keyword declares a constant binding?",
            options = listOf(
                "const",
                "constant",
                "final",
                "fixed"
            ),
            correctAnswer = "const"
        ),

        Question(
            topic = "JavaScript",
            difficulty = "Easy",
            question = "Which operator checks strict equality?",
            options = listOf(
                "===",
                "==",
                "=",
                "=>"
            ),
            correctAnswer = "==="
        ),

        Question(
            topic = "JavaScript",
            difficulty = "Easy",
            question = "Which method adds an array item at the end?",
            options = listOf(
                "push()",
                "add()",
                "append()",
                "insert()"
            ),
            correctAnswer = "push()"
        ),

        Question(
            topic = "JavaScript",
            difficulty = "Easy",
            question = "Which method removes the last array item?",
            options = listOf(
                "pop()",
                "remove()",
                "delete()",
                "shiftLast()"
            ),
            correctAnswer = "pop()"
        ),

        Question(
            topic = "JavaScript",
            difficulty = "Easy",
            question = "Which method removes the first array item?",
            options = listOf(
                "shift()",
                "pop()",
                "removeFirst()",
                "deleteFirst()"
            ),
            correctAnswer = "shift()"
        ),

        Question(
            topic = "JavaScript",
            difficulty = "Easy",
            question = "Which method adds an item at the beginning?",
            options = listOf(
                "unshift()",
                "prepend()",
                "addFirst()",
                "pushFirst()"
            ),
            correctAnswer = "unshift()"
        ),

        Question(
            topic = "JavaScript",
            difficulty = "Easy",
            question = "Which value means intentional absence?",
            options = listOf(
                "null",
                "undefined",
                "empty",
                "none"
            ),
            correctAnswer = "null"
        ),

        Question(
            topic = "JavaScript",
            difficulty = "Easy",
            question = "Which function parses JSON text?",
            options = listOf(
                "JSON.parse()",
                "JSON.stringify()",
                "JSON.decode()",
                "JSON.object()"
            ),
            correctAnswer = "JSON.parse()"
        ),

        Question(
            topic = "JavaScript",
            difficulty = "Easy",
            question = "Which function creates JSON text?",
            options = listOf(
                "JSON.stringify()",
                "JSON.parse()",
                "JSON.encode()",
                "JSON.text()"
            ),
            correctAnswer = "JSON.stringify()"
        ),

        Question(
            topic = "JavaScript",
            difficulty = "Easy",
            question = "Which operator is logical AND?",
            options = listOf(
                "&&",
                "||",
                "!",
                "&"
            ),
            correctAnswer = "&&"
        ),

        Question(
            topic = "JavaScript",
            difficulty = "Easy",
            question = "Which operator is logical OR?",
            options = listOf(
                "||",
                "&&",
                "!",
                "|"
            ),
            correctAnswer = "||"
        ),

        Question(
            topic = "JavaScript",
            difficulty = "Easy",
            question = "Which operator is logical NOT?",
            options = listOf(
                "!",
                "not",
                "~",
                "!!"
            ),
            correctAnswer = "!"
        ),

        Question(
            topic = "JavaScript",
            difficulty = "Easy",
            question = "Which syntax creates an arrow function?",
            options = listOf(
                "=>",
                "->",
                "::",
                "function=>"
            ),
            correctAnswer = "=>"
        ),

        Question(
            topic = "JavaScript",
            difficulty = "Easy",
            question = "Which property gives an array length?",
            options = listOf(
                "length",
                "size",
                "count",
                "items"
            ),
            correctAnswer = "length"
        ),

        Question(
            topic = "JavaScript",
            difficulty = "Easy",
            question = "Which method transforms every array element?",
            options = listOf(
                "map()",
                "filter()",
                "reduce()",
                "each()"
            ),
            correctAnswer = "map()"
        ),

        Question(
            topic = "JavaScript",
            difficulty = "Easy",
            question = "Which method keeps matching array elements?",
            options = listOf(
                "filter()",
                "map()",
                "where()",
                "select()"
            ),
            correctAnswer = "filter()"
        ),

        Question(
            topic = "JavaScript",
            difficulty = "Easy",
            question = "Which method finds the first matching element?",
            options = listOf(
                "find()",
                "search()",
                "lookup()",
                "first()"
            ),
            correctAnswer = "find()"
        ),

        Question(
            topic = "JavaScript",
            difficulty = "Easy",
            question = "Which keyword exits a function with a value?",
            options = listOf(
                "return",
                "break",
                "exit",
                "yield"
            ),
            correctAnswer = "return"
        ),

        Question(
            topic = "JavaScript",
            difficulty = "Easy",
            question = "Which construct handles exceptions?",
            options = listOf(
                "try...catch",
                "if...error",
                "handle...except",
                "error...catch"
            ),
            correctAnswer = "try...catch"
        ),

        Question(
            topic = "JavaScript",
            difficulty = "Easy",
            question = "Which API stores string key-value pairs locally?",
            options = listOf(
                "localStorage",
                "localStore",
                "sessionDB",
                "browserStorage"
            ),
            correctAnswer = "localStorage"
        ),

        Question(
            topic = "JavaScript",
            difficulty = "Easy",
            question = "What represents the global object across environments?",
            options = listOf(
                "globalThis",
                "root",
                "globalObject",
                "windowOnly"
            ),
            correctAnswer = "globalThis"
        ),

        Question(
            topic = "JavaScript",
            difficulty = "Easy",
            question = "Which quotes create template literals?",
            options = listOf(
                "Backticks",
                "Single quotes",
                "Double quotes",
                "Brackets"
            ),
            correctAnswer = "Backticks"
        ),

        Question(
            topic = "JavaScript",
            difficulty = "Easy",
            question = "Which method joins array elements into a string?",
            options = listOf(
                "join()",
                "merge()",
                "concatText()",
                "combine()"
            ),
            correctAnswer = "join()"
        ),

        Question(
            topic = "JavaScript",
            difficulty = "Easy",
            question = "Which method reverses an array in place?",
            options = listOf(
                "reverse()",
                "flip()",
                "backward()",
                "invert()"
            ),
            correctAnswer = "reverse()"
        ),

        Question(
            topic = "JavaScript",
            difficulty = "Medium",
            question = "What is a closure?",
            options = listOf(
                "A function retaining access to its lexical environment",
                "A closed tab",
                "A private class",
                "A loop"
            ),
            correctAnswer = "A function retaining access to its lexical environment"
        ),

        Question(
            topic = "JavaScript",
            difficulty = "Medium",
            question = "What does destructuring do?",
            options = listOf(
                "Extracts values from arrays or objects",
                "Deletes properties",
                "Creates promises",
                "Converts JSON"
            ),
            correctAnswer = "Extracts values from arrays or objects"
        ),

        Question(
            topic = "JavaScript",
            difficulty = "Medium",
            question = "What is the spread syntax?",
            options = listOf(
                "...",
                "=>",
                "??",
                "**"
            ),
            correctAnswer = "..."
        ),

        Question(
            topic = "JavaScript",
            difficulty = "Medium",
            question = "What is optional chaining syntax?",
            options = listOf(
                "?.",
                "??",
                "::",
                "!!"
            ),
            correctAnswer = "?."
        ),

        Question(
            topic = "JavaScript",
            difficulty = "Medium",
            question = "What is nullish coalescing syntax?",
            options = listOf(
                "??",
                "||",
                "&&",
                "?:"
            ),
            correctAnswer = "??"
        ),

        Question(
            topic = "JavaScript",
            difficulty = "Medium",
            question = "What does reduce() commonly return?",
            options = listOf(
                "One accumulated value",
                "A DOM node",
                "A Promise only",
                "A class"
            ),
            correctAnswer = "One accumulated value"
        ),

        Question(
            topic = "JavaScript",
            difficulty = "Medium",
            question = "What is a Promise?",
            options = listOf(
                "An object representing eventual completion or failure",
                "A loop",
                "A module",
                "A DOM element"
            ),
            correctAnswer = "An object representing eventual completion or failure"
        ),

        Question(
            topic = "JavaScript",
            difficulty = "Medium",
            question = "Which keyword waits for a Promise?",
            options = listOf(
                "await",
                "pause",
                "wait",
                "yieldOnly"
            ),
            correctAnswer = "await"
        ),

        Question(
            topic = "JavaScript",
            difficulty = "Medium",
            question = "Which keyword marks a function asynchronous?",
            options = listOf(
                "async",
                "promise",
                "defer",
                "future"
            ),
            correctAnswer = "async"
        ),

        Question(
            topic = "JavaScript",
            difficulty = "Medium",
            question = "What does Promise.all() do?",
            options = listOf(
                "Waits for all input promises to fulfill or rejects on failure",
                "Runs only the first",
                "Cancels all",
                "Converts to callbacks"
            ),
            correctAnswer = "Waits for all input promises to fulfill or rejects on failure"
        ),

        Question(
            topic = "JavaScript",
            difficulty = "Medium",
            question = "What does Promise.race() settle with?",
            options = listOf(
                "The first input promise to settle",
                "The last promise",
                "All fulfilled promises",
                "Only rejections"
            ),
            correctAnswer = "The first input promise to settle"
        ),

        Question(
            topic = "JavaScript",
            difficulty = "Medium",
            question = "What does Object.keys() return?",
            options = listOf(
                "Own enumerable property names",
                "Values only",
                "Symbols only",
                "A Promise"
            ),
            correctAnswer = "Own enumerable property names"
        ),

        Question(
            topic = "JavaScript",
            difficulty = "Medium",
            question = "What does Object.values() return?",
            options = listOf(
                "Own enumerable property values",
                "Keys only",
                "Descriptors only",
                "A Map"
            ),
            correctAnswer = "Own enumerable property values"
        ),

        Question(
            topic = "JavaScript",
            difficulty = "Medium",
            question = "What does Object.entries() return?",
            options = listOf(
                "Key-value pairs",
                "Keys only",
                "Values only",
                "A Set"
            ),
            correctAnswer = "Key-value pairs"
        ),

        Question(
            topic = "JavaScript",
            difficulty = "Medium",
            question = "What does Array.isArray() check?",
            options = listOf(
                "Whether a value is an array",
                "Whether it is iterable",
                "Whether it is frozen",
                "Whether it is numeric"
            ),
            correctAnswer = "Whether a value is an array"
        ),

        Question(
            topic = "JavaScript",
            difficulty = "Medium",
            question = "What does typeof null return?",
            options = listOf(
                "object",
                "null",
                "undefined",
                "NullType"
            ),
            correctAnswer = "object"
        ),

        Question(
            topic = "JavaScript",
            difficulty = "Medium",
            question = "What is event delegation?",
            options = listOf(
                "Handling descendant events through a common ancestor",
                "Copying events",
                "Removing listeners",
                "Creating events only"
            ),
            correctAnswer = "Handling descendant events through a common ancestor"
        ),

        Question(
            topic = "JavaScript",
            difficulty = "Medium",
            question = "What does addEventListener() do?",
            options = listOf(
                "Registers an event listener",
                "Dispatches an event",
                "Removes an event",
                "Creates a node"
            ),
            correctAnswer = "Registers an event listener"
        ),

        Question(
            topic = "JavaScript",
            difficulty = "Medium",
            question = "What does preventDefault() do?",
            options = listOf(
                "Prevents the default action of a cancelable event",
                "Stops all JS",
                "Removes the event",
                "Stops propagation only"
            ),
            correctAnswer = "Prevents the default action of a cancelable event"
        ),

        Question(
            topic = "JavaScript",
            difficulty = "Medium",
            question = "What does stopPropagation() do?",
            options = listOf(
                "Stops further event propagation",
                "Prevents default behavior",
                "Removes listener",
                "Cancels Promise"
            ),
            correctAnswer = "Stops further event propagation"
        ),

        Question(
            topic = "JavaScript",
            difficulty = "Medium",
            question = "What is a module?",
            options = listOf(
                "A separately scoped reusable unit of code",
                "A CSS selector",
                "A DOM node",
                "A database"
            ),
            correctAnswer = "A separately scoped reusable unit of code"
        ),

        Question(
            topic = "JavaScript",
            difficulty = "Medium",
            question = "What does export do?",
            options = listOf(
                "Makes module bindings available to other modules",
                "Runs a function",
                "Creates a package",
                "Imports JSON"
            ),
            correctAnswer = "Makes module bindings available to other modules"
        ),

        Question(
            topic = "JavaScript",
            difficulty = "Medium",
            question = "What does import do?",
            options = listOf(
                "Brings exported bindings into a module",
                "Exports variables",
                "Creates a closure",
                "Starts a server"
            ),
            correctAnswer = "Brings exported bindings into a module"
        ),

        Question(
            topic = "JavaScript",
            difficulty = "Medium",
            question = "What is the DOM?",
            options = listOf(
                "A programming representation of an HTML document",
                "A compiler",
                "A database",
                "A CSS framework"
            ),
            correctAnswer = "A programming representation of an HTML document"
        ),

        Question(
            topic = "JavaScript",
            difficulty = "Medium",
            question = "What is JSON?",
            options = listOf(
                "A text format for structured data",
                "A runtime",
                "A CSS syntax",
                "A database engine"
            ),
            correctAnswer = "A text format for structured data"
        ),

        Question(
            topic = "JavaScript",
            difficulty = "Hard",
            question = "What does the event loop coordinate?",
            options = listOf(
                "Queued asynchronous work with JavaScript execution",
                "CSS compilation",
                "Database tables",
                "Pixel rendering"
            ),
            correctAnswer = "Queued asynchronous work with JavaScript execution"
        ),

        Question(
            topic = "JavaScript",
            difficulty = "Hard",
            question = "What is the temporal dead zone?",
            options = listOf(
                "The period before a let or const binding is initialized",
                "A timer delay",
                "A Promise state",
                "A GC phase"
            ),
            correctAnswer = "The period before a let or const binding is initialized"
        ),

        Question(
            topic = "JavaScript",
            difficulty = "Hard",
            question = "What is prototypal inheritance?",
            options = listOf(
                "Objects inherit through prototype chains",
                "Classes inherit CSS",
                "Functions inherit HTML",
                "Arrays inherit databases"
            ),
            correctAnswer = "Objects inherit through prototype chains"
        ),

        Question(
            topic = "JavaScript",
            difficulty = "Hard",
            question = "What does bind() return?",
            options = listOf(
                "A new function with bound this and optional arguments",
                "A Promise",
                "An object copy",
                "A class"
            ),
            correctAnswer = "A new function with bound this and optional arguments"
        ),

        Question(
            topic = "JavaScript",
            difficulty = "Hard",
            question = "What is memoization?",
            options = listOf(
                "Caching results for repeated inputs",
                "Removing cache",
                "Creating closures",
                "Sorting arrays"
            ),
            correctAnswer = "Caching results for repeated inputs"
        ),

        Question(
            topic = "JavaScript",
            difficulty = "Hard",
            question = "What is debouncing?",
            options = listOf(
                "Waiting for activity to stop before invoking",
                "Fixed-rate execution",
                "Cancelling every event",
                "Blocking the loop"
            ),
            correctAnswer = "Waiting for activity to stop before invoking"
        ),

        Question(
            topic = "JavaScript",
            difficulty = "Hard",
            question = "What is throttling?",
            options = listOf(
                "Limiting how often a function executes",
                "Waiting forever",
                "Caching all results",
                "Removing listeners"
            ),
            correctAnswer = "Limiting how often a function executes"
        ),

        Question(
            topic = "JavaScript",
            difficulty = "Hard",
            question = "What is a microtask?",
            options = listOf(
                "A job processed at microtask checkpoints",
                "A DOM element",
                "A socket",
                "A CSS rule"
            ),
            correctAnswer = "A job processed at microtask checkpoints"
        ),

        Question(
            topic = "JavaScript",
            difficulty = "Hard",
            question = "Which is commonly a microtask source?",
            options = listOf(
                "Promise reaction",
                "setTimeout callback",
                "setInterval callback",
                "click task"
            ),
            correctAnswer = "Promise reaction"
        ),

        Question(
            topic = "JavaScript",
            difficulty = "Hard",
            question = "What is lexical scope?",
            options = listOf(
                "Scope determined by where code is written",
                "Runtime clicks",
                "Global scope only",
                "Database scope"
            ),
            correctAnswer = "Scope determined by where code is written"
        ),

        Question(
            topic = "JavaScript",
            difficulty = "Hard",
            question = "What is the call stack?",
            options = listOf(
                "A stack of active execution contexts",
                "A DOM tree",
                "A Promise queue",
                "A module registry"
            ),
            correctAnswer = "A stack of active execution contexts"
        ),

        Question(
            topic = "JavaScript",
            difficulty = "Hard",
            question = "What is a generator function?",
            options = listOf(
                "A function that can pause and resume with yield",
                "Always a Promise",
                "A constructor only",
                "A DOM callback"
            ),
            correctAnswer = "A function that can pause and resume with yield"
        ),

        Question(
            topic = "JavaScript",
            difficulty = "Hard",
            question = "What does yield do?",
            options = listOf(
                "Pauses a generator and supplies an iterator value",
                "Ends the program",
                "Creates a Promise",
                "Throws automatically"
            ),
            correctAnswer = "Pauses a generator and supplies an iterator value"
        ),

        Question(
            topic = "JavaScript",
            difficulty = "Hard",
            question = "What is an async iterator?",
            options = listOf(
                "An iterator whose next results are promises",
                "Only strings",
                "A sync generator",
                "A DOM iterator"
            ),
            correctAnswer = "An iterator whose next results are promises"
        ),

        Question(
            topic = "JavaScript",
            difficulty = "Hard",
            question = "What does for await...of consume?",
            options = listOf(
                "Async iterables",
                "Only arrays",
                "Only promises",
                "Only strings"
            ),
            correctAnswer = "Async iterables"
        ),

        Question(
            topic = "JavaScript",
            difficulty = "Hard",
            question = "What is a WeakMap useful for?",
            options = listOf(
                "Associating values with object keys without preventing key GC",
                "Primitive keys only",
                "Sorting objects",
                "Serializing JSON"
            ),
            correctAnswer = "Associating values with object keys without preventing key GC"
        ),

        Question(
            topic = "JavaScript",
            difficulty = "Hard",
            question = "What is a WeakSet useful for?",
            options = listOf(
                "Tracking objects without preventing their garbage collection",
                "Storing numbers",
                "Sorting arrays",
                "Serializing objects"
            ),
            correctAnswer = "Tracking objects without preventing their garbage collection"
        ),

        Question(
            topic = "JavaScript",
            difficulty = "Hard",
            question = "What does Object.freeze() do?",
            options = listOf(
                "Shallowly prevents extensions and changes to own properties",
                "Deep-freezes nested objects",
                "Converts to JSON",
                "Deletes properties"
            ),
            correctAnswer = "Shallowly prevents extensions and changes to own properties"
        ),

        Question(
            topic = "JavaScript",
            difficulty = "Hard",
            question = "What is a Proxy?",
            options = listOf(
                "An object that intercepts operations on another object",
                "A Promise wrapper",
                "A DOM node",
                "A module loader"
            ),
            correctAnswer = "An object that intercepts operations on another object"
        ),

        Question(
            topic = "JavaScript",
            difficulty = "Hard",
            question = "What is Reflect?",
            options = listOf(
                "An API for standard object operations",
                "Networking API",
                "CSS API",
                "Database API"
            ),
            correctAnswer = "An API for standard object operations"
        ),

        Question(
            topic = "JavaScript",
            difficulty = "Hard",
            question = "What is tree shaking?",
            options = listOf(
                "Removing unused exports during bundling",
                "Sorting a DOM tree",
                "Deleting runtime objects",
                "Compressing JSON"
            ),
            correctAnswer = "Removing unused exports during bundling"
        ),

        Question(
            topic = "JavaScript",
            difficulty = "Hard",
            question = "What is code splitting?",
            options = listOf(
                "Dividing code into separately loadable chunks",
                "Splitting strings",
                "Dividing CSS selectors",
                "Creating repositories"
            ),
            correctAnswer = "Dividing code into separately loadable chunks"
        ),

        Question(
            topic = "JavaScript",
            difficulty = "Hard",
            question = "What is structured cloning?",
            options = listOf(
                "A standardized way to deep-copy many structured values",
                "Shallow assignment",
                "JSON-only parsing",
                "Prototype mutation"
            ),
            correctAnswer = "A standardized way to deep-copy many structured values"
        ),

        Question(
            topic = "JavaScript",
            difficulty = "Hard",
            question = "What is a race condition?",
            options = listOf(
                "Correctness depends on timing of concurrent operations",
                "Syntax error",
                "Memory leak only",
                "Network protocol"
            ),
            correctAnswer = "Correctness depends on timing of concurrent operations"
        ),

        Question(
            topic = "JavaScript",
            difficulty = "Hard",
            question = "What is lexical `this` in an arrow function?",
            options = listOf(
                "It is taken from the surrounding lexical scope",
                "It is dynamically rebound",
                "It is always global",
                "It is always undefined"
            ),
            correctAnswer = "It is taken from the surrounding lexical scope"
        ),

        Question(
            topic = "TypeScript",
            difficulty = "Easy",
            question = "What is TypeScript?",
            options = listOf(
                "A typed superset of JavaScript",
                "A database",
                "A CSS framework",
                "A browser"
            ),
            correctAnswer = "A typed superset of JavaScript"
        ),

        Question(
            topic = "TypeScript",
            difficulty = "Easy",
            question = "Common TypeScript file extension?",
            options = listOf(
                ".ts",
                ".js",
                ".type",
                ".tsxjs"
            ),
            correctAnswer = ".ts"
        ),

        Question(
            topic = "TypeScript",
            difficulty = "Easy",
            question = "TypeScript with JSX commonly uses?",
            options = listOf(
                ".tsx",
                ".jsx",
                ".tsjsx",
                ".tsxjs"
            ),
            correctAnswer = ".tsx"
        ),

        Question(
            topic = "TypeScript",
            difficulty = "Easy",
            question = "Keyword for a type alias?",
            options = listOf(
                "type",
                "alias",
                "typedef",
                "shape"
            ),
            correctAnswer = "type"
        ),

        Question(
            topic = "TypeScript",
            difficulty = "Easy",
            question = "Keyword for an interface?",
            options = listOf(
                "interface",
                "contract",
                "shape",
                "struct"
            ),
            correctAnswer = "interface"
        ),

        Question(
            topic = "TypeScript",
            difficulty = "Easy",
            question = "Type for text?",
            options = listOf(
                "string",
                "text",
                "StringType",
                "char"
            ),
            correctAnswer = "string"
        ),

        Question(
            topic = "TypeScript",
            difficulty = "Easy",
            question = "Type for true or false?",
            options = listOf(
                "boolean",
                "bool",
                "bit",
                "logical"
            ),
            correctAnswer = "boolean"
        ),

        Question(
            topic = "TypeScript",
            difficulty = "Easy",
            question = "Type for numeric values?",
            options = listOf(
                "number",
                "numeric",
                "int",
                "float"
            ),
            correctAnswer = "number"
        ),

        Question(
            topic = "TypeScript",
            difficulty = "Easy",
            question = "Type for an array of strings?",
            options = listOf(
                "string[]",
                "array<string>",
                "strings",
                "StringList"
            ),
            correctAnswer = "string[]"
        ),

        Question(
            topic = "TypeScript",
            difficulty = "Easy",
            question = "Operator for union types?",
            options = listOf(
                "|",
                "&",
                "||",
                "+"
            ),
            correctAnswer = "|"
        ),

        Question(
            topic = "TypeScript",
            difficulty = "Easy",
            question = "Operator for intersection types?",
            options = listOf(
                "&",
                "|",
                "&&",
                "+&"
            ),
            correctAnswer = "&"
        ),

        Question(
            topic = "TypeScript",
            difficulty = "Easy",
            question = "Modifier for a readonly property?",
            options = listOf(
                "readonly",
                "fixed",
                "const",
                "immutable"
            ),
            correctAnswer = "readonly"
        ),

        Question(
            topic = "TypeScript",
            difficulty = "Easy",
            question = "Type accepting almost anything while disabling checks?",
            options = listOf(
                "any",
                "unknown",
                "never",
                "void"
            ),
            correctAnswer = "any"
        ),

        Question(
            topic = "TypeScript",
            difficulty = "Easy",
            question = "Safer type for an unknown value?",
            options = listOf(
                "unknown",
                "any",
                "never",
                "object"
            ),
            correctAnswer = "unknown"
        ),

        Question(
            topic = "TypeScript",
            difficulty = "Easy",
            question = "Type for impossible values?",
            options = listOf(
                "never",
                "void",
                "null",
                "unknown"
            ),
            correctAnswer = "never"
        ),

        Question(
            topic = "TypeScript",
            difficulty = "Easy",
            question = "Type often used for no useful return value?",
            options = listOf(
                "void",
                "none",
                "empty",
                "null"
            ),
            correctAnswer = "void"
        ),

        Question(
            topic = "TypeScript",
            difficulty = "Easy",
            question = "Utility type making properties optional?",
            options = listOf(
                "Partial",
                "Optional",
                "Maybe",
                "Loose"
            ),
            correctAnswer = "Partial"
        ),

        Question(
            topic = "TypeScript",
            difficulty = "Easy",
            question = "Utility type making properties required?",
            options = listOf(
                "Required",
                "Complete",
                "Mandatory",
                "Strict"
            ),
            correctAnswer = "Required"
        ),

        Question(
            topic = "TypeScript",
            difficulty = "Easy",
            question = "Utility type selecting properties?",
            options = listOf(
                "Pick",
                "Select",
                "Choose",
                "Fields"
            ),
            correctAnswer = "Pick"
        ),

        Question(
            topic = "TypeScript",
            difficulty = "Easy",
            question = "Utility type removing properties?",
            options = listOf(
                "Omit",
                "Remove",
                "ExcludeKeys",
                "Without"
            ),
            correctAnswer = "Omit"
        ),

        Question(
            topic = "TypeScript",
            difficulty = "Easy",
            question = "Syntax for an optional property?",
            options = listOf(
                "name?: string",
                "name!: string",
                "optional name: string",
                "name?:= string"
            ),
            correctAnswer = "name?: string"
        ),

        Question(
            topic = "TypeScript",
            difficulty = "Easy",
            question = "Syntax for a typed parameter?",
            options = listOf(
                "(age: number)",
                "(number age)",
                "(age -> number)",
                "(age :: number)"
            ),
            correctAnswer = "(age: number)"
        ),

        Question(
            topic = "TypeScript",
            difficulty = "Easy",
            question = "Syntax for a return type?",
            options = listOf(
                "(): string",
                "() -> string",
                "():> string",
                "return string"
            ),
            correctAnswer = "(): string"
        ),

        Question(
            topic = "TypeScript",
            difficulty = "Easy",
            question = "Generic parameter syntax?",
            options = listOf(
                "<T>",
                "generic<T>",
                "type<T>",
                "gen<T>"
            ),
            correctAnswer = "<T>"
        ),

        Question(
            topic = "TypeScript",
            difficulty = "Easy",
            question = "What does `as` commonly provide?",
            options = listOf(
                "A type assertion",
                "A runtime cast",
                "A database query",
                "A module import"
            ),
            correctAnswer = "A type assertion"
        ),

        Question(
            topic = "TypeScript",
            difficulty = "Medium",
            question = "What is a discriminated union?",
            options = listOf(
                "A union sharing a literal discriminator property",
                "A string union only",
                "A class hierarchy",
                "A tuple"
            ),
            correctAnswer = "A union sharing a literal discriminator property"
        ),

        Question(
            topic = "TypeScript",
            difficulty = "Medium",
            question = "What is type narrowing?",
            options = listOf(
                "Refining a broad type using control-flow checks",
                "Compiling code",
                "Removing interfaces",
                "Runtime validation"
            ),
            correctAnswer = "Refining a broad type using control-flow checks"
        ),

        Question(
            topic = "TypeScript",
            difficulty = "Medium",
            question = "Which operator performs typeof narrowing?",
            options = listOf(
                "typeof",
                "typeOfOnly",
                "instance",
                "checkType"
            ),
            correctAnswer = "typeof"
        ),

        Question(
            topic = "TypeScript",
            difficulty = "Medium",
            question = "Which operator checks class instances?",
            options = listOf(
                "instanceof",
                "isInstance",
                "instance",
                "typeis"
            ),
            correctAnswer = "instanceof"
        ),

        Question(
            topic = "TypeScript",
            difficulty = "Medium",
            question = "What is a type predicate?",
            options = listOf(
                "A return type that informs the compiler about narrowing",
                "A runtime exception",
                "A generic alias",
                "A decorator"
            ),
            correctAnswer = "A return type that informs the compiler about narrowing"
        ),

        Question(
            topic = "TypeScript",
            difficulty = "Medium",
            question = "What is a tuple?",
            options = listOf(
                "An array with fixed positions and known types",
                "A class",
                "A union",
                "A Map"
            ),
            correctAnswer = "An array with fixed positions and known types"
        ),

        Question(
            topic = "TypeScript",
            difficulty = "Medium",
            question = "What does keyof produce?",
            options = listOf(
                "A union of known property keys",
                "Object values",
                "A runtime array",
                "A class"
            ),
            correctAnswer = "A union of known property keys"
        ),

        Question(
            topic = "TypeScript",
            difficulty = "Medium",
            question = "What does `typeof value` do in a type position?",
            options = listOf(
                "Obtains the type of a value",
                "Runs the value",
                "Checks equality",
                "Creates a union"
            ),
            correctAnswer = "Obtains the type of a value"
        ),

        Question(
            topic = "TypeScript",
            difficulty = "Medium",
            question = "What is indexed access type syntax?",
            options = listOf(
                "T[K]",
                "T<K>",
                "T.K",
                "T::K"
            ),
            correctAnswer = "T[K]"
        ),

        Question(
            topic = "TypeScript",
            difficulty = "Medium",
            question = "What does Record<K,T> describe?",
            options = listOf(
                "An object type with keys K and values T",
                "A database record",
                "A tuple",
                "A class"
            ),
            correctAnswer = "An object type with keys K and values T"
        ),

        Question(
            topic = "TypeScript",
            difficulty = "Medium",
            question = "What does Exclude<T,U> do?",
            options = listOf(
                "Removes from T members assignable to U",
                "Adds U",
                "Makes optional",
                "Makes readonly"
            ),
            correctAnswer = "Removes from T members assignable to U"
        ),

        Question(
            topic = "TypeScript",
            difficulty = "Medium",
            question = "What does Extract<T,U> do?",
            options = listOf(
                "Keeps from T members assignable to U",
                "Removes U",
                "Creates tuple",
                "Makes nullable"
            ),
            correctAnswer = "Keeps from T members assignable to U"
        ),

        Question(
            topic = "TypeScript",
            difficulty = "Medium",
            question = "What does ReturnType<T> obtain?",
            options = listOf(
                "A function's return type",
                "Parameters",
                "Keys",
                "Promise state"
            ),
            correctAnswer = "A function's return type"
        ),

        Question(
            topic = "TypeScript",
            difficulty = "Medium",
            question = "What does Parameters<T> obtain?",
            options = listOf(
                "A tuple of parameter types",
                "Return type",
                "Object keys",
                "Generic defaults"
            ),
            correctAnswer = "A tuple of parameter types"
        ),

        Question(
            topic = "TypeScript",
            difficulty = "Medium",
            question = "What does Awaited<T> model?",
            options = listOf(
                "The recursively unwrapped value of a promise-like type",
                "A runtime wait",
                "A callback",
                "A timeout"
            ),
            correctAnswer = "The recursively unwrapped value of a promise-like type"
        ),

        Question(
            topic = "TypeScript",
            difficulty = "Medium",
            question = "What is structural typing?",
            options = listOf(
                "Compatibility based on members",
                "Class names only",
                "Runtime duck typing only",
                "Prototype inheritance"
            ),
            correctAnswer = "Compatibility based on members"
        ),

        Question(
            topic = "TypeScript",
            difficulty = "Medium",
            question = "What are overload signatures for?",
            options = listOf(
                "Describing multiple call signatures for one implementation",
                "Creating runtime copies",
                "Making async functions",
                "Creating generics"
            ),
            correctAnswer = "Describing multiple call signatures for one implementation"
        ),

        Question(
            topic = "TypeScript",
            difficulty = "Medium",
            question = "What is an enum?",
            options = listOf(
                "A set of named constants",
                "A generic",
                "A tuple",
                "A namespace only"
            ),
            correctAnswer = "A set of named constants"
        ),

        Question(
            topic = "TypeScript",
            difficulty = "Medium",
            question = "What does strictNullChecks do?",
            options = listOf(
                "Treats null and undefined as distinct types",
                "Disables strict checks",
                "Removes unions",
                "Makes all values nullable"
            ),
            correctAnswer = "Treats null and undefined as distinct types"
        ),

        Question(
            topic = "TypeScript",
            difficulty = "Medium",
            question = "What does noImplicitAny detect?",
            options = listOf(
                "Implicit any types",
                "Explicit any",
                "All null values",
                "All generics"
            ),
            correctAnswer = "Implicit any types"
        ),

        Question(
            topic = "TypeScript",
            difficulty = "Medium",
            question = "What is declaration merging?",
            options = listOf(
                "Combining compatible declarations with the same name",
                "Merging JS files",
                "Combining arrays",
                "Joining promises"
            ),
            correctAnswer = "Combining compatible declarations with the same name"
        ),

        Question(
            topic = "TypeScript",
            difficulty = "Medium",
            question = "What is module augmentation?",
            options = listOf(
                "Adding declarations to an existing module",
                "Changing runtime code",
                "Creating a registry",
                "Replacing JS"
            ),
            correctAnswer = "Adding declarations to an existing module"
        ),

        Question(
            topic = "TypeScript",
            difficulty = "Medium",
            question = "What does `as const` preserve?",
            options = listOf(
                "Literal types and readonly properties",
                "Runtime immutability",
                "Deep cloning",
                "No type checking"
            ),
            correctAnswer = "Literal types and readonly properties"
        ),

        Question(
            topic = "TypeScript",
            difficulty = "Medium",
            question = "What is a generic constraint?",
            options = listOf(
                "A requirement limiting what types a type parameter can accept",
                "A runtime check",
                "A database rule",
                "A class instance"
            ),
            correctAnswer = "A requirement limiting what types a type parameter can accept"
        ),

        Question(
            topic = "TypeScript",
            difficulty = "Medium",
            question = "What does `in` do in a type guard?",
            options = listOf(
                "Checks for a property and can narrow unions",
                "Iterates a type",
                "Creates an interface",
                "Imports a module"
            ),
            correctAnswer = "Checks for a property and can narrow unions"
        ),

        Question(
            topic = "TypeScript",
            difficulty = "Hard",
            question = "What is a conditional type?",
            options = listOf(
                "A type selected using a condition such as T extends U ? X : Y",
                "A runtime if",
                "A mapped type only",
                "A tuple"
            ),
            correctAnswer = "A type selected using a condition such as T extends U ? X : Y"
        ),

        Question(
            topic = "TypeScript",
            difficulty = "Hard",
            question = "What is a mapped type?",
            options = listOf(
                "A type that transforms properties of another type",
                "A runtime Map",
                "A database type",
                "A decorator"
            ),
            correctAnswer = "A type that transforms properties of another type"
        ),

        Question(
            topic = "TypeScript",
            difficulty = "Hard",
            question = "What is a template literal type?",
            options = listOf(
                "A type composed from string literal types",
                "A runtime template engine",
                "A JSX string",
                "A regex"
            ),
            correctAnswer = "A type composed from string literal types"
        ),

        Question(
            topic = "TypeScript",
            difficulty = "Hard",
            question = "What does infer do in a conditional type?",
            options = listOf(
                "Introduces a type variable for inference",
                "Runs a check",
                "Creates a generic function",
                "Imports a type"
            ),
            correctAnswer = "Introduces a type variable for inference"
        ),

        Question(
            topic = "TypeScript",
            difficulty = "Hard",
            question = "What is distributive conditional typing?",
            options = listOf(
                "A conditional type distributing over a naked type-parameter union",
                "A runtime loop",
                "A mapped type only",
                "A tuple transformation"
            ),
            correctAnswer = "A conditional type distributing over a naked type-parameter union"
        ),

        Question(
            topic = "TypeScript",
            difficulty = "Hard",
            question = "Why use recursive type aliases?",
            options = listOf(
                "To model recursive structures such as trees",
                "To run recursion",
                "To create runtime classes",
                "To call APIs"
            ),
            correctAnswer = "To model recursive structures such as trees"
        ),

        Question(
            topic = "TypeScript",
            difficulty = "Hard",
            question = "What does `satisfies` check?",
            options = listOf(
                "That an expression conforms while preserving specific inference",
                "A runtime validation",
                "A cast that erases checking",
                "A generic constraint only"
            ),
            correctAnswer = "That an expression conforms while preserving specific inference"
        ),

        Question(
            topic = "TypeScript",
            difficulty = "Hard",
            question = "What is a .d.ts file?",
            options = listOf(
                "A declaration file describing types without implementations",
                "A database file",
                "Compiled JS",
                "A source map"
            ),
            correctAnswer = "A declaration file describing types without implementations"
        ),

        Question(
            topic = "TypeScript",
            difficulty = "Hard",
            question = "What is module resolution?",
            options = listOf(
                "How TypeScript finds the target of an import",
                "How JS executes",
                "How npm installs",
                "How CSS loads"
            ),
            correctAnswer = "How TypeScript finds the target of an import"
        ),

        Question(
            topic = "TypeScript",
            difficulty = "Hard",
            question = "What does tsconfig `paths` configure?",
            options = listOf(
                "Compile-time module path aliases",
                "Runtime DNS",
                "HTTP routes",
                "Source maps only"
            ),
            correctAnswer = "Compile-time module path aliases"
        ),

        Question(
            topic = "TypeScript",
            difficulty = "Hard",
            question = "What does baseUrl influence?",
            options = listOf(
                "The base directory for non-relative module resolution",
                "JS target",
                "Package version",
                "Runtime port"
            ),
            correctAnswer = "The base directory for non-relative module resolution"
        ),

        Question(
            topic = "TypeScript",
            difficulty = "Hard",
            question = "What does noUncheckedIndexedAccess add?",
            options = listOf(
                "Possible undefined to unchecked indexed access",
                "Disables arrays",
                "Makes readonly",
                "Removes index signatures"
            ),
            correctAnswer = "Possible undefined to unchecked indexed access"
        ),

        Question(
            topic = "TypeScript",
            difficulty = "Hard",
            question = "What does exactOptionalPropertyTypes distinguish?",
            options = listOf(
                "Omitted optional properties from explicit undefined in relevant cases",
                "All properties required",
                "No optional properties",
                "Runtime behavior"
            ),
            correctAnswer = "Omitted optional properties from explicit undefined in relevant cases"
        ),

        Question(
            topic = "TypeScript",
            difficulty = "Hard",
            question = "What does useUnknownInCatchVariables do?",
            options = listOf(
                "Makes catch variables unknown by default",
                "Makes them never",
                "Makes exceptions strings",
                "Disables catch"
            ),
            correctAnswer = "Makes catch variables unknown by default"
        ),

        Question(
            topic = "TypeScript",
            difficulty = "Hard",
            question = "What is an assertion signature?",
            options = listOf(
                "A signature telling the compiler an assertion holds after return",
                "A decorator",
                "A generic constraint",
                "A module export"
            ),
            correctAnswer = "A signature telling the compiler an assertion holds after return"
        ),

        Question(
            topic = "TypeScript",
            difficulty = "Hard",
            question = "What is a branded type pattern?",
            options = listOf(
                "A nominal-like marker added to structurally similar values",
                "A CSS class",
                "A runtime enum",
                "A generic array"
            ),
            correctAnswer = "A nominal-like marker added to structurally similar values"
        ),

        Question(
            topic = "TypeScript",
            difficulty = "Hard",
            question = "What is variance about?",
            options = listOf(
                "Subtyping relationships of generic type parameters",
                "Array sorting",
                "Module loading",
                "Decorator execution"
            ),
            correctAnswer = "Subtyping relationships of generic type parameters"
        ),

        Question(
            topic = "TypeScript",
            difficulty = "Hard",
            question = "Why is unknown safer than any?",
            options = listOf(
                "It requires narrowing before most operations",
                "It is faster",
                "It cannot hold objects",
                "It disables checks"
            ),
            correctAnswer = "It requires narrowing before most operations"
        ),

        Question(
            topic = "TypeScript",
            difficulty = "Hard",
            question = "Why can any be dangerous?",
            options = listOf(
                "It bypasses compile-time type safety",
                "It is slower",
                "It prevents compilation",
                "It cannot hold objects"
            ),
            correctAnswer = "It bypasses compile-time type safety"
        ),

        Question(
            topic = "TypeScript",
            difficulty = "Hard",
            question = "How is never useful for exhaustiveness?",
            options = listOf(
                "It represents an unreachable branch after union cases are handled",
                "It stores null",
                "It creates exceptions",
                "It means any"
            ),
            correctAnswer = "It represents an unreachable branch after union cases are handled"
        ),

        Question(
            topic = "TypeScript",
            difficulty = "Hard",
            question = "What is a const type parameter?",
            options = listOf(
                "A generic parameter that favors preserving literal inference",
                "A runtime constant",
                "A readonly variable",
                "An enum parameter"
            ),
            correctAnswer = "A generic parameter that favors preserving literal inference"
        ),

        Question(
            topic = "TypeScript",
            difficulty = "Hard",
            question = "What is declaration emit?",
            options = listOf(
                "Generating declaration files from typed source",
                "Generating CSS",
                "Bundling HTML",
                "Running tests"
            ),
            correctAnswer = "Generating declaration files from typed source"
        ),

        Question(
            topic = "TypeScript",
            difficulty = "Hard",
            question = "What is a namespace?",
            options = listOf(
                "A construct for organizing names in a scope",
                "A package manager",
                "A runtime server",
                "A Promise"
            ),
            correctAnswer = "A construct for organizing names in a scope"
        ),

        Question(
            topic = "TypeScript",
            difficulty = "Hard",
            question = "What is type compatibility based on in structural typing?",
            options = listOf(
                "The shape of members",
                "Class name only",
                "File name",
                "Runtime address"
            ),
            correctAnswer = "The shape of members"
        ),

        Question(
            topic = "TypeScript",
            difficulty = "Hard",
            question = "What is a generic?",
            options = listOf(
                "A reusable type or function parameterized by types",
                "A runtime class",
                "A database",
                "A CSS rule"
            ),
            correctAnswer = "A reusable type or function parameterized by types"
        ),

        Question(
            topic = "React.js",
            difficulty = "Easy",
            question = "What is React primarily used for?",
            options = listOf(
                "Building user interfaces",
                "Managing databases",
                "Compiling Java",
                "Running SQL"
            ),
            correctAnswer = "Building user interfaces"
        ),

        Question(
            topic = "React.js",
            difficulty = "Easy",
            question = "What is a React component?",
            options = listOf(
                "A reusable piece of UI logic and rendering",
                "A database table",
                "A CSS file",
                "A server process"
            ),
            correctAnswer = "A reusable piece of UI logic and rendering"
        ),

        Question(
            topic = "React.js",
            difficulty = "Easy",
            question = "What syntax is commonly used with React UI?",
            options = listOf(
                "JSX",
                "JSQL",
                "JXML",
                "JTemplate"
            ),
            correctAnswer = "JSX"
        ),

        Question(
            topic = "React.js",
            difficulty = "Easy",
            question = "Which hook manages local state?",
            options = listOf(
                "useState",
                "useValue",
                "useData",
                "useLocal"
            ),
            correctAnswer = "useState"
        ),

        Question(
            topic = "React.js",
            difficulty = "Easy",
            question = "Which hook performs side effects?",
            options = listOf(
                "useEffect",
                "useSideEffect",
                "useAction",
                "useAsync"
            ),
            correctAnswer = "useEffect"
        ),

        Question(
            topic = "React.js",
            difficulty = "Easy",
            question = "What are props?",
            options = listOf(
                "Inputs passed from parent to child",
                "Global variables",
                "CSS properties",
                "Database fields"
            ),
            correctAnswer = "Inputs passed from parent to child"
        ),

        Question(
            topic = "React.js",
            difficulty = "Easy",
            question = "Should a child mutate props?",
            options = listOf(
                "No",
                "Yes",
                "Only strings",
                "Only arrays"
            ),
            correctAnswer = "No"
        ),

        Question(
            topic = "React.js",
            difficulty = "Easy",
            question = "What is state?",
            options = listOf(
                "Data managed by a component that can trigger updates",
                "A CSS class",
                "A route",
                "A package"
            ),
            correctAnswer = "Data managed by a component that can trigger updates"
        ),

        Question(
            topic = "React.js",
            difficulty = "Easy",
            question = "Which hook stores a mutable ref?",
            options = listOf(
                "useRef",
                "useMutable",
                "useValueRef",
                "useCache"
            ),
            correctAnswer = "useRef"
        ),

        Question(
            topic = "React.js",
            difficulty = "Easy",
            question = "Which hook reads context?",
            options = listOf(
                "useContext",
                "useProvider",
                "useGlobal",
                "useShare"
            ),
            correctAnswer = "useContext"
        ),

        Question(
            topic = "React.js",
            difficulty = "Easy",
            question = "Why are list keys used?",
            options = listOf(
                "To identify list items between renders",
                "For styling",
                "For fetching",
                "For state"
            ),
            correctAnswer = "To identify list items between renders"
        ),

        Question(
            topic = "React.js",
            difficulty = "Easy",
            question = "What prop renders nested children?",
            options = listOf(
                "children",
                "content",
                "slots",
                "body"
            ),
            correctAnswer = "children"
        ),

        Question(
            topic = "React.js",
            difficulty = "Easy",
            question = "What is conditional rendering?",
            options = listOf(
                "Rendering UI based on a condition",
                "Rendering only CSS",
                "Server-only rendering",
                "No components"
            ),
            correctAnswer = "Rendering UI based on a condition"
        ),

        Question(
            topic = "React.js",
            difficulty = "Easy",
            question = "What is a controlled input?",
            options = listOf(
                "Its value is driven by React state",
                "CSS controls it",
                "It is disabled",
                "It is server-only"
            ),
            correctAnswer = "Its value is driven by React state"
        ),

        Question(
            topic = "React.js",
            difficulty = "Easy",
            question = "Which event is common for input changes?",
            options = listOf(
                "onChange",
                "onInputText",
                "onModify",
                "onValue"
            ),
            correctAnswer = "onChange"
        ),

        Question(
            topic = "React.js",
            difficulty = "Easy",
            question = "Which hook memoizes a computed value?",
            options = listOf(
                "useMemo",
                "useCompute",
                "useCacheValue",
                "useRemember"
            ),
            correctAnswer = "useMemo"
        ),

        Question(
            topic = "React.js",
            difficulty = "Easy",
            question = "Which hook memoizes a function reference?",
            options = listOf(
                "useCallback",
                "useFunctionMemo",
                "useHandler",
                "useFn"
            ),
            correctAnswer = "useCallback"
        ),

        Question(
            topic = "React.js",
            difficulty = "Easy",
            question = "Which API creates a React root?",
            options = listOf(
                "createRoot",
                "renderApp",
                "mountReact",
                "startRoot"
            ),
            correctAnswer = "createRoot"
        ),

        Question(
            topic = "React.js",
            difficulty = "Easy",
            question = "What does Fragment avoid?",
            options = listOf(
                "An unnecessary wrapper DOM element",
                "Hooks",
                "State",
                "JSX"
            ),
            correctAnswer = "An unnecessary wrapper DOM element"
        ),

        Question(
            topic = "React.js",
            difficulty = "Easy",
            question = "What is lifting state up?",
            options = listOf(
                "Moving shared state to a common parent",
                "Moving state to CSS",
                "Deleting state",
                "Creating a database"
            ),
            correctAnswer = "Moving shared state to a common parent"
        ),

        Question(
            topic = "React.js",
            difficulty = "Easy",
            question = "What is a custom hook?",
            options = listOf(
                "A reusable function that uses hooks",
                "A class component",
                "A CSS utility",
                "A browser API"
            ),
            correctAnswer = "A reusable function that uses hooks"
        ),

        Question(
            topic = "React.js",
            difficulty = "Easy",
            question = "What prefix do custom hooks conventionally use?",
            options = listOf(
                "use",
                "hook",
                "react",
                "custom"
            ),
            correctAnswer = "use"
        ),

        Question(
            topic = "React.js",
            difficulty = "Easy",
            question = "What is Strict Mode mainly for in development?",
            options = listOf(
                "Highlighting potential problems",
                "Making production faster",
                "Disabling effects",
                "Adding CSS"
            ),
            correctAnswer = "Highlighting potential problems"
        ),

        Question(
            topic = "React.js",
            difficulty = "Easy",
            question = "What is a re-render?",
            options = listOf(
                "React running component logic again for updated UI",
                "Browser reload",
                "Reinstalling React",
                "Restarting server"
            ),
            correctAnswer = "React running component logic again for updated UI"
        ),

        Question(
            topic = "React.js",
            difficulty = "Easy",
            question = "What is JSX?",
            options = listOf(
                "Syntax that describes UI elements in JavaScript",
                "A database query",
                "A CSS language",
                "A server protocol"
            ),
            correctAnswer = "Syntax that describes UI elements in JavaScript"
        ),

        Question(
            topic = "React.js",
            difficulty = "Medium",
            question = "What is reconciliation?",
            options = listOf(
                "Determining UI changes between renders",
                "Database synchronization",
                "CSS compilation",
                "Network retry"
            ),
            correctAnswer = "Determining UI changes between renders"
        ),

        Question(
            topic = "React.js",
            difficulty = "Medium",
            question = "What is the virtual DOM?",
            options = listOf(
                "An in-memory representation used in rendering",
                "A browser database",
                "A real DOM replacement",
                "A CSS tree"
            ),
            correctAnswer = "An in-memory representation used in rendering"
        ),

        Question(
            topic = "React.js",
            difficulty = "Medium",
            question = "Why are stable keys important?",
            options = listOf(
                "They preserve item identity across changes",
                "Faster CSS",
                "API routes",
                "Prevent all renders"
            ),
            correctAnswer = "They preserve item identity across changes"
        ),

        Question(
            topic = "React.js",
            difficulty = "Medium",
            question = "What is a stale closure?",
            options = listOf(
                "A callback capturing an older render value",
                "A closed component",
                "A removed node",
                "A failed request"
            ),
            correctAnswer = "A callback capturing an older render value"
        ),

        Question(
            topic = "React.js",
            difficulty = "Medium",
            question = "Why use functional state updates?",
            options = listOf(
                "They derive next state from previous state safely",
                "Disable batching",
                "Avoid all renders",
                "Replace props"
            ),
            correctAnswer = "They derive next state from previous state safely"
        ),

        Question(
            topic = "React.js",
            difficulty = "Medium",
            question = "What is automatic batching?",
            options = listOf(
                "Grouping supported state updates into fewer renders",
                "Batching API requests only",
                "Combining components",
                "Bundling CSS"
            ),
            correctAnswer = "Grouping supported state updates into fewer renders"
        ),

        Question(
            topic = "React.js",
            difficulty = "Medium",
            question = "What controls effect re-runs?",
            options = listOf(
                "Its dependency array",
                "Component name",
                "CSS",
                "Allowed props"
            ),
            correctAnswer = "Its dependency array"
        ),

        Question(
            topic = "React.js",
            difficulty = "Medium",
            question = "What does effect cleanup do?",
            options = listOf(
                "Cleans subscriptions, timers, and resources",
                "Deletes state",
                "Removes props",
                "Unmounts app"
            ),
            correctAnswer = "Cleans subscriptions, timers, and resources"
        ),

        Question(
            topic = "React.js",
            difficulty = "Medium",
            question = "What is useLayoutEffect for?",
            options = listOf(
                "Synchronous effects after DOM mutation before paint",
                "Server data only",
                "Global state",
                "CSS compilation"
            ),
            correctAnswer = "Synchronous effects after DOM mutation before paint"
        ),

        Question(
            topic = "React.js",
            difficulty = "Medium",
            question = "What is Context useful for?",
            options = listOf(
                "Passing values through a tree without manual prop threading",
                "Replacing all state",
                "Database access",
                "Routing only"
            ),
            correctAnswer = "Passing values through a tree without manual prop threading"
        ),

        Question(
            topic = "React.js",
            difficulty = "Medium",
            question = "What is a reducer?",
            options = listOf(
                "A function calculating next state from state and action",
                "A component",
                "A hook",
                "A DOM API"
            ),
            correctAnswer = "A function calculating next state from state and action"
        ),

        Question(
            topic = "React.js",
            difficulty = "Medium",
            question = "Which hook uses a reducer?",
            options = listOf(
                "useReducer",
                "useReduceState",
                "useActionReducer",
                "useStateReducer"
            ),
            correctAnswer = "useReducer"
        ),

        Question(
            topic = "React.js",
            difficulty = "Medium",
            question = "What is a ref useful for?",
            options = listOf(
                "Referencing DOM nodes or mutable values",
                "Replacing state",
                "Routing",
                "Fetching CSS"
            ),
            correctAnswer = "Referencing DOM nodes or mutable values"
        ),

        Question(
            topic = "React.js",
            difficulty = "Medium",
            question = "What is React memoization?",
            options = listOf(
                "Skipping some work when inputs are unchanged",
                "Caching browser",
                "Preventing every render",
                "Persisting forever"
            ),
            correctAnswer = "Skipping some work when inputs are unchanged"
        ),

        Question(
            topic = "React.js",
            difficulty = "Medium",
            question = "Which API memoizes a component?",
            options = listOf(
                "memo",
                "componentMemo",
                "pure",
                "memoizeComponent"
            ),
            correctAnswer = "memo"
        ),

        Question(
            topic = "React.js",
            difficulty = "Medium",
            question = "What is prop drilling?",
            options = listOf(
                "Passing props through components that do not need them",
                "Fetching props",
                "Mutating props",
                "Deleting props"
            ),
            correctAnswer = "Passing props through components that do not need them"
        ),

        Question(
            topic = "React.js",
            difficulty = "Medium",
            question = "What is an error boundary?",
            options = listOf(
                "A mechanism for handling rendering errors in a subtree",
                "A firewall",
                "A Promise handler",
                "A CSS boundary"
            ),
            correctAnswer = "A mechanism for handling rendering errors in a subtree"
        ),

        Question(
            topic = "React.js",
            difficulty = "Medium",
            question = "What is lazy loading?",
            options = listOf(
                "Loading code only when needed",
                "Rendering everything",
                "Disabling Suspense",
                "Loading CSS first"
            ),
            correctAnswer = "Loading code only when needed"
        ),

        Question(
            topic = "React.js",
            difficulty = "Medium",
            question = "Which API coordinates lazy fallback UI?",
            options = listOf(
                "Suspense",
                "Loader",
                "AwaitUI",
                "FallbackBoundary"
            ),
            correctAnswer = "Suspense"
        ),

        Question(
            topic = "React.js",
            difficulty = "Medium",
            question = "What is a portal?",
            options = listOf(
                "Rendering children into a DOM node outside the parent hierarchy",
                "A route",
                "A hook",
                "A CSS selector"
            ),
            correctAnswer = "Rendering children into a DOM node outside the parent hierarchy"
        ),

        Question(
            topic = "React.js",
            difficulty = "Medium",
            question = "What is hydration?",
            options = listOf(
                "Attaching React behavior to server-rendered HTML",
                "Creating a database",
                "Refreshing CSS",
                "Mounting extension"
            ),
            correctAnswer = "Attaching React behavior to server-rendered HTML"
        ),

        Question(
            topic = "React.js",
            difficulty = "Medium",
            question = "What is server rendering?",
            options = listOf(
                "Generating HTML from React on a server",
                "Rendering CSS",
                "Running in DB",
                "Rendering after clicks"
            ),
            correctAnswer = "Generating HTML from React on a server"
        ),

        Question(
            topic = "React.js",
            difficulty = "Medium",
            question = "What is a pure component conceptually?",
            options = listOf(
                "Output depends only on inputs during render",
                "No props",
                "No JSX",
                "Server-only"
            ),
            correctAnswer = "Output depends only on inputs during render"
        ),

        Question(
            topic = "React.js",
            difficulty = "Medium",
            question = "Why avoid side effects during render?",
            options = listOf(
                "Render should remain predictable",
                "Effects cannot run",
                "State cannot exist",
                "JSX forbids effects"
            ),
            correctAnswer = "Render should remain predictable"
        ),

        Question(
            topic = "React.js",
            difficulty = "Medium",
            question = "What is derived state?",
            options = listOf(
                "A value computed from existing props or state",
                "Server state",
                "Global variable",
                "A ref"
            ),
            correctAnswer = "A value computed from existing props or state"
        ),

        Question(
            topic = "React.js",
            difficulty = "Hard",
            question = "What is concurrent rendering?",
            options = listOf(
                "A rendering model allowing interruptible work",
                "Multiple browsers",
                "A database feature",
                "A CSS optimization"
            ),
            correctAnswer = "A rendering model allowing interruptible work"
        ),

        Question(
            topic = "React.js",
            difficulty = "Hard",
            question = "What is a transition?",
            options = listOf(
                "A non-urgent update that lets urgent work stay responsive",
                "A CSS transition only",
                "A route change only",
                "A database transaction"
            ),
            correctAnswer = "A non-urgent update that lets urgent work stay responsive"
        ),

        Question(
            topic = "React.js",
            difficulty = "Hard",
            question = "Which hook starts a transition?",
            options = listOf(
                "useTransition",
                "useConcurrent",
                "useDeferred",
                "usePriority"
            ),
            correctAnswer = "useTransition"
        ),

        Question(
            topic = "React.js",
            difficulty = "Hard",
            question = "What does useDeferredValue do?",
            options = listOf(
                "Defers a non-urgent value",
                "Persists storage",
                "Fetches data",
                "Creates refs"
            ),
            correctAnswer = "Defers a non-urgent value"
        ),

        Question(
            topic = "React.js",
            difficulty = "Hard",
            question = "What is Suspense designed to coordinate?",
            options = listOf(
                "Fallback UI while supported work is not ready",
                "Only errors",
                "Only CSS",
                "Database transactions"
            ),
            correctAnswer = "Fallback UI while supported work is not ready"
        ),

        Question(
            topic = "React.js",
            difficulty = "Hard",
            question = "What is selective hydration?",
            options = listOf(
                "Hydrating parts of server-rendered UI as needed",
                "Hydrating forms only",
                "Skipping all hydration",
                "Hydrating CSS"
            ),
            correctAnswer = "Hydrating parts of server-rendered UI as needed"
        ),

        Question(
            topic = "React.js",
            difficulty = "Hard",
            question = "Which hook subscribes safely to external stores?",
            options = listOf(
                "useSyncExternalStore",
                "useExternalStore",
                "useStoreSync",
                "useSubscription"
            ),
            correctAnswer = "useSyncExternalStore"
        ),

        Question(
            topic = "React.js",
            difficulty = "Hard",
            question = "What does useId provide?",
            options = listOf(
                "A stable unique ID suitable for accessibility",
                "Database ID",
                "Random ID each render",
                "CSS class"
            ),
            correctAnswer = "A stable unique ID suitable for accessibility"
        ),

        Question(
            topic = "React.js",
            difficulty = "Hard",
            question = "What does useImperativeHandle customize?",
            options = listOf(
                "The value exposed through a ref",
                "State",
                "Data fetching",
                "Context"
            ),
            correctAnswer = "The value exposed through a ref"
        ),

        Question(
            topic = "React.js",
            difficulty = "Hard",
            question = "What is the render phase?",
            options = listOf(
                "React calculates the UI result",
                "CSS download",
                "Browser paint only",
                "DB commit"
            ),
            correctAnswer = "React calculates the UI result"
        ),

        Question(
            topic = "React.js",
            difficulty = "Hard",
            question = "What is the commit phase?",
            options = listOf(
                "React applies changes to the host environment",
                "Parsing JSX",
                "npm install",
                "Type checking"
            ),
            correctAnswer = "React applies changes to the host environment"
        ),

        Question(
            topic = "React.js",
            difficulty = "Hard",
            question = "Why can render run more than once in development?",
            options = listOf(
                "Development checks can invoke render logic repeatedly",
                "React duplicates DOM",
                "Browser requires it",
                "State always fails"
            ),
            correctAnswer = "Development checks can invoke render logic repeatedly"
        ),

        Question(
            topic = "React.js",
            difficulty = "Hard",
            question = "What is referential equality?",
            options = listOf(
                "Two references have the same object identity",
                "Equal JSON",
                "Same string length",
                "Shared state"
            ),
            correctAnswer = "Two references have the same object identity"
        ),

        Question(
            topic = "React.js",
            difficulty = "Hard",
            question = "Why can inline object props hurt memoization?",
            options = listOf(
                "They create a new object identity",
                "Objects cannot be props",
                "React deletes objects",
                "Memo ignores props"
            ),
            correctAnswer = "They create a new object identity"
        ),

        Question(
            topic = "React.js",
            difficulty = "Hard",
            question = "What is a stale effect dependency?",
            options = listOf(
                "A changing value omitted from dependency reasoning",
                "Too many lines",
                "Returns JSX",
                "Runs server-side"
            ),
            correctAnswer = "A changing value omitted from dependency reasoning"
        ),

        Question(
            topic = "React.js",
            difficulty = "Hard",
            question = "What is optimistic UI?",
            options = listOf(
                "Updating UI before server confirmation",
                "Waiting first",
                "Caching CSS",
                "Skipping validation"
            ),
            correctAnswer = "Updating UI before server confirmation"
        ),

        Question(
            topic = "React.js",
            difficulty = "Hard",
            question = "What is progressive enhancement?",
            options = listOf(
                "Baseline useful behavior plus richer client behavior",
                "More animations",
                "No server rendering",
                "Only JavaScript"
            ),
            correctAnswer = "Baseline useful behavior plus richer client behavior"
        ),

        Question(
            topic = "React.js",
            difficulty = "Hard",
            question = "What is code splitting's benefit?",
            options = listOf(
                "Reducing initial JavaScript needed",
                "Removing all JS",
                "Increasing bundle",
                "Eliminating requests"
            ),
            correctAnswer = "Reducing initial JavaScript needed"
        ),

        Question(
            topic = "React.js",
            difficulty = "Hard",
            question = "What is a hydration mismatch?",
            options = listOf(
                "Server and client initial markup differ",
                "CSS mismatch",
                "Type error",
                "Database mismatch"
            ),
            correctAnswer = "Server and client initial markup differ"
        ),

        Question(
            topic = "React.js",
            difficulty = "Hard",
            question = "What can cause hydration mismatch?",
            options = listOf(
                "Non-deterministic server/client output",
                "Semantic HTML",
                "Stable props",
                "Static strings"
            ),
            correctAnswer = "Non-deterministic server/client output"
        ),

        Question(
            topic = "React.js",
            difficulty = "Hard",
            question = "What is an optimistic mutation?",
            options = listOf(
                "A mutation reflected before confirmation with rollback/reconciliation",
                "Full rebuild",
                "Permanent cache",
                "No server validation"
            ),
            correctAnswer = "A mutation reflected before confirmation with rollback/reconciliation"
        ),

        Question(
            topic = "React.js",
            difficulty = "Hard",
            question = "What is a server component?",
            options = listOf(
                "A component intended to render on the server in supported architectures",
                "Any component with server prop",
                "Class component",
                "Browser-only"
            ),
            correctAnswer = "A component intended to render on the server in supported architectures"
        ),

        Question(
            topic = "React.js",
            difficulty = "Hard",
            question = "What is the purpose of a client boundary?",
            options = listOf(
                "To enable browser interactivity for that component subtree",
                "To create CSS",
                "To create a DB",
                "To disable JSX"
            ),
            correctAnswer = "To enable browser interactivity for that component subtree"
        ),

        Question(
            topic = "React.js",
            difficulty = "Hard",
            question = "Why should list keys not be indexes when order changes?",
            options = listOf(
                "Indexes can associate state with the wrong item",
                "Indexes are invalid",
                "Keys must be strings",
                "Numbers forbidden"
            ),
            correctAnswer = "Indexes can associate state with the wrong item"
        ),

        Question(
            topic = "React.js",
            difficulty = "Hard",
            question = "What is tearing?",
            options = listOf(
                "Inconsistent UI reads from changing external state during concurrent rendering",
                "CSS flicker only",
                "A syntax error",
                "A network timeout"
            ),
            correctAnswer = "Inconsistent UI reads from changing external state during concurrent rendering"
        ),

        Question(
            topic = "Next.js",
            difficulty = "Easy",
            question = "What is Next.js?",
            options = listOf(
                "A React framework for web applications",
                "A database",
                "A Java compiler",
                "A CSS language"
            ),
            correctAnswer = "A React framework for web applications"
        ),

        Question(
            topic = "Next.js",
            difficulty = "Easy",
            question = "Which folder is used by the App Router?",
            options = listOf(
                "app",
                "pages-only",
                "routes",
                "src/routes"
            ),
            correctAnswer = "app"
        ),

        Question(
            topic = "Next.js",
            difficulty = "Easy",
            question = "What file defines route UI?",
            options = listOf(
                "page.tsx",
                "screen.tsx",
                "index.page.tsx",
                "route.tsx"
            ),
            correctAnswer = "page.tsx"
        ),

        Question(
            topic = "Next.js",
            difficulty = "Easy",
            question = "What file defines a root layout?",
            options = listOf(
                "layout.tsx",
                "root.tsx",
                "index.tsx",
                "main.tsx"
            ),
            correctAnswer = "layout.tsx"
        ),

        Question(
            topic = "Next.js",
            difficulty = "Easy",
            question = "What file defines loading UI?",
            options = listOf(
                "loading.tsx",
                "load.tsx",
                "pending.tsx",
                "spinner.tsx"
            ),
            correctAnswer = "loading.tsx"
        ),

        Question(
            topic = "Next.js",
            difficulty = "Easy",
            question = "What file defines an error UI?",
            options = listOf(
                "error.tsx",
                "errors.tsx",
                "catch.tsx",
                "failure.tsx"
            ),
            correctAnswer = "error.tsx"
        ),

        Question(
            topic = "Next.js",
            difficulty = "Easy",
            question = "What file defines not-found UI?",
            options = listOf(
                "not-found.tsx",
                "404.tsx",
                "missing.tsx",
                "notfound.jsx"
            ),
            correctAnswer = "not-found.tsx"
        ),

        Question(
            topic = "Next.js",
            difficulty = "Easy",
            question = "What syntax creates a dynamic segment?",
            options = listOf(
                "[id]",
                "<id>",
                "{id}",
                "(id)"
            ),
            correctAnswer = "[id]"
        ),

        Question(
            topic = "Next.js",
            difficulty = "Easy",
            question = "What syntax creates a catch-all segment?",
            options = listOf(
                "[...slug]",
                "{...slug}",
                "[[slug]]",
                "catch.slug"
            ),
            correctAnswer = "[...slug]"
        ),

        Question(
            topic = "Next.js",
            difficulty = "Easy",
            question = "What syntax creates an optional catch-all?",
            options = listOf(
                "[[...slug]]",
                "[?...slug]",
                "{...slug?}",
                "optional/[slug]"
            ),
            correctAnswer = "[[...slug]]"
        ),

        Question(
            topic = "Next.js",
            difficulty = "Easy",
            question = "Which file defines HTTP handlers?",
            options = listOf(
                "route.ts",
                "handler.ts",
                "api.ts",
                "http.ts"
            ),
            correctAnswer = "route.ts"
        ),

        Question(
            topic = "Next.js",
            difficulty = "Easy",
            question = "What is default in the App Router?",
            options = listOf(
                "Server Components",
                "Client Components",
                "CSS Components",
                "Database Components"
            ),
            correctAnswer = "Server Components"
        ),

        Question(
            topic = "Next.js",
            difficulty = "Easy",
            question = "Which directive enables client component features?",
            options = listOf(
                "'use client'",
                "'client'",
                "'use browser'",
                "'client only'"
            ),
            correctAnswer = "'use client'"
        ),

        Question(
            topic = "Next.js",
            difficulty = "Easy",
            question = "Which component handles client navigation?",
            options = listOf(
                "Link",
                "Navigate",
                "RouterLink",
                "NextLinkOnly"
            ),
            correctAnswer = "Link"
        ),

        Question(
            topic = "Next.js",
            difficulty = "Easy",
            question = "Which hook reads pathname?",
            options = listOf(
                "usePathname",
                "useCurrentPath",
                "useRoutePath",
                "useUrlPath"
            ),
            correctAnswer = "usePathname"
        ),

        Question(
            topic = "Next.js",
            difficulty = "Easy",
            question = "Which hook reads search params?",
            options = listOf(
                "useSearchParams",
                "useQueryParams",
                "useUrlParams",
                "useSearch"
            ),
            correctAnswer = "useSearchParams"
        ),

        Question(
            topic = "Next.js",
            difficulty = "Easy",
            question = "Which function redirects on the server?",
            options = listOf(
                "redirect()",
                "goTo()",
                "navigateServer()",
                "routeTo()"
            ),
            correctAnswer = "redirect()"
        ),

        Question(
            topic = "Next.js",
            difficulty = "Easy",
            question = "Which prefix exposes env vars to browser code?",
            options = listOf(
                "NEXT_PUBLIC_",
                "PUBLIC_NEXT_",
                "BROWSER_NEXT_",
                "CLIENT_"
            ),
            correctAnswer = "NEXT_PUBLIC_"
        ),

        Question(
            topic = "Next.js",
            difficulty = "Easy",
            question = "Which config file is common?",
            options = listOf(
                "next.config.js",
                "next.json",
                "config.next",
                "next.config.tsx"
            ),
            correctAnswer = "next.config.js"
        ),

        Question(
            topic = "Next.js",
            difficulty = "Easy",
            question = "Which CLI creates a project?",
            options = listOf(
                "create-next-app",
                "next new-app",
                "next-init",
                "create-next"
            ),
            correctAnswer = "create-next-app"
        ),

        Question(
            topic = "Next.js",
            difficulty = "Easy",
            question = "What does public contain?",
            options = listOf(
                "Static assets",
                "Server actions",
                "Route handlers",
                "Secrets"
            ),
            correctAnswer = "Static assets"
        ),

        Question(
            topic = "Next.js",
            difficulty = "Easy",
            question = "What command starts development?",
            options = listOf(
                "npm run dev",
                "npm dev-server",
                "next develop-now",
                "node dev"
            ),
            correctAnswer = "npm run dev"
        ),

        Question(
            topic = "Next.js",
            difficulty = "Easy",
            question = "What is static rendering?",
            options = listOf(
                "Generating HTML ahead of request time when possible",
                "CSS rendering",
                "Client-only",
                "Database rendering"
            ),
            correctAnswer = "Generating HTML ahead of request time when possible"
        ),

        Question(
            topic = "Next.js",
            difficulty = "Easy",
            question = "What is dynamic rendering?",
            options = listOf(
                "Rendering at request time when output depends on runtime data",
                "CSS rendering",
                "Development-only",
                "Browser-only"
            ),
            correctAnswer = "Rendering at request time when output depends on runtime data"
        ),

        Question(
            topic = "Next.js",
            difficulty = "Easy",
            question = "What is a route segment?",
            options = listOf(
                "A folder or route unit in the app routing tree",
                "A database row",
                "A CSS selector",
                "An npm package"
            ),
            correctAnswer = "A folder or route unit in the app routing tree"
        ),

        Question(
            topic = "Next.js",
            difficulty = "Medium",
            question = "What is a layout?",
            options = listOf(
                "UI that persists across navigation within its segment hierarchy",
                "CSS-only file",
                "Database layout",
                "Route handler"
            ),
            correctAnswer = "UI that persists across navigation within its segment hierarchy"
        ),

        Question(
            topic = "Next.js",
            difficulty = "Medium",
            question = "What is a route group?",
            options = listOf(
                "A parenthesized folder that does not add a URL segment",
                "Database group",
                "URL parameter",
                "Middleware folder"
            ),
            correctAnswer = "A parenthesized folder that does not add a URL segment"
        ),

        Question(
            topic = "Next.js",
            difficulty = "Medium",
            question = "What is a private folder convention?",
            options = listOf(
                "A folder prefixed with underscore intended not to become a route",
                "Private npm package",
                "Secret route",
                "Database folder"
            ),
            correctAnswer = "A folder prefixed with underscore intended not to become a route"
        ),

        Question(
            topic = "Next.js",
            difficulty = "Medium",
            question = "What is parallel routing?",
            options = listOf(
                "Rendering multiple route segments in named slots",
                "Multiple servers",
                "Multiple databases",
                "Multiple CSS files"
            ),
            correctAnswer = "Rendering multiple route segments in named slots"
        ),

        Question(
            topic = "Next.js",
            difficulty = "Medium",
            question = "What are intercepting routes for?",
            options = listOf(
                "Showing a route in another UI context while preserving navigation context",
                "Intercepting packets",
                "Blocking routes",
                "Handling CSS"
            ),
            correctAnswer = "Showing a route in another UI context while preserving navigation context"
        ),

        Question(
            topic = "Next.js",
            difficulty = "Medium",
            question = "What is middleware?",
            options = listOf(
                "Logic that runs before a request is completed",
                "Rendering every component",
                "Creating tables",
                "Replacing React"
            ),
            correctAnswer = "Logic that runs before a request is completed"
        ),

        Question(
            topic = "Next.js",
            difficulty = "Medium",
            question = "What is a rewrite?",
            options = listOf(
                "Serving another destination while keeping the original URL",
                "Changing URL with redirect",
                "Deleting route",
                "Renaming folder"
            ),
            correctAnswer = "Serving another destination while keeping the original URL"
        ),

        Question(
            topic = "Next.js",
            difficulty = "Medium",
            question = "What is a redirect?",
            options = listOf(
                "Sending the user to another URL or route",
                "Hidden content at same URL",
                "Changing CSS",
                "Caching image"
            ),
            correctAnswer = "Sending the user to another URL or route"
        ),

        Question(
            topic = "Next.js",
            difficulty = "Medium",
            question = "What is ISR commonly associated with?",
            options = listOf(
                "Updating statically generated content after deployment",
                "Client-only rendering",
                "DB replication",
                "CSS compilation"
            ),
            correctAnswer = "Updating statically generated content after deployment"
        ),

        Question(
            topic = "Next.js",
            difficulty = "Medium",
            question = "What is revalidation?",
            options = listOf(
                "Refreshing cached or generated data after a period or trigger",
                "Type checking",
                "Reloading CSS",
                "Browser support"
            ),
            correctAnswer = "Refreshing cached or generated data after a period or trigger"
        ),

        Question(
            topic = "Next.js",
            difficulty = "Medium",
            question = "What is a route handler?",
            options = listOf(
                "A server-side function handling HTTP methods",
                "React component",
                "CSS rule",
                "Browser event"
            ),
            correctAnswer = "A server-side function handling HTTP methods"
        ),

        Question(
            topic = "Next.js",
            difficulty = "Medium",
            question = "What is generateMetadata used for?",
            options = listOf(
                "Generating route metadata",
                "API responses",
                "CSS",
                "Database schemas"
            ),
            correctAnswer = "Generating route metadata"
        ),

        Question(
            topic = "Next.js",
            difficulty = "Medium",
            question = "What is generateStaticParams used for?",
            options = listOf(
                "Providing dynamic params for static generation",
                "Query strings",
                "API keys",
                "Middleware"
            ),
            correctAnswer = "Providing dynamic params for static generation"
        ),

        Question(
            topic = "Next.js",
            difficulty = "Medium",
            question = "What is Next Image useful for?",
            options = listOf(
                "Image optimization and responsive loading",
                "Video encoding",
                "CSS generation",
                "Database images"
            ),
            correctAnswer = "Image optimization and responsive loading"
        ),

        Question(
            topic = "Next.js",
            difficulty = "Medium",
            question = "What is font optimization?",
            options = listOf(
                "Efficient loading of configured fonts",
                "Compressing images",
                "Changing font size",
                "Generating PDFs"
            ),
            correctAnswer = "Efficient loading of configured fonts"
        ),

        Question(
            topic = "Next.js",
            difficulty = "Medium",
            question = "What is a server action?",
            options = listOf(
                "A server-executed function used by supported mutation flows",
                "Browser event",
                "CSS action",
                "Route group"
            ),
            correctAnswer = "A server-executed function used by supported mutation flows"
        ),

        Question(
            topic = "Next.js",
            difficulty = "Medium",
            question = "Why keep secrets in non-public env vars?",
            options = listOf(
                "They should not be exposed to browser bundles",
                "Faster pages",
                "Required public vars",
                "CSS only"
            ),
            correctAnswer = "They should not be exposed to browser bundles"
        ),

        Question(
            topic = "Next.js",
            difficulty = "Medium",
            question = "What is client-side navigation?",
            options = listOf(
                "Changing routes without a full document reload",
                "Full reload",
                "CSS change",
                "DB request"
            ),
            correctAnswer = "Changing routes without a full document reload"
        ),

        Question(
            topic = "Next.js",
            difficulty = "Medium",
            question = "What is streaming?",
            options = listOf(
                "Sending UI/data incrementally as it becomes ready",
                "Compressing JS",
                "Server-only rendering",
                "Uploading files"
            ),
            correctAnswer = "Sending UI/data incrementally as it becomes ready"
        ),

        Question(
            topic = "Next.js",
            difficulty = "Medium",
            question = "What is caching?",
            options = listOf(
                "Reusing data or rendered results according to cache semantics",
                "Permanent storage",
                "Only localStorage",
                "Only images"
            ),
            correctAnswer = "Reusing data or rendered results according to cache semantics"
        ),

        Question(
            topic = "Next.js",
            difficulty = "Medium",
            question = "What is the App Router based on?",
            options = listOf(
                "React Server Components and nested layouts",
                "Angular modules",
                "Vue routers",
                "Only React Router"
            ),
            correctAnswer = "React Server Components and nested layouts"
        ),

        Question(
            topic = "Next.js",
            difficulty = "Medium",
            question = "What does Link support?",
            options = listOf(
                "Client navigation and appropriate prefetching",
                "Forms only",
                "Images",
                "Direct API calls"
            ),
            correctAnswer = "Client navigation and appropriate prefetching"
        ),

        Question(
            topic = "Next.js",
            difficulty = "Medium",
            question = "What does public URL asset serving mean?",
            options = listOf(
                "Assets can be referenced from the site root",
                "Server actions",
                "Route handlers",
                "Secrets"
            ),
            correctAnswer = "Assets can be referenced from the site root"
        ),

        Question(
            topic = "Next.js",
            difficulty = "Medium",
            question = "What is a dynamic segment?",
            options = listOf(
                "A route segment whose value is supplied by the URL",
                "A CSS variable",
                "A DB column",
                "An npm version"
            ),
            correctAnswer = "A route segment whose value is supplied by the URL"
        ),

        Question(
            topic = "Next.js",
            difficulty = "Medium",
            question = "What is a static segment?",
            options = listOf(
                "A route segment with a fixed path name",
                "A random URL",
                "A DB query",
                "A browser event"
            ),
            correctAnswer = "A route segment with a fixed path name"
        ),

        Question(
            topic = "Next.js",
            difficulty = "Hard",
            question = "Why use Server Components?",
            options = listOf(
                "They can keep server-only code out of client bundles",
                "Eliminate JS",
                "Replace HTTP",
                "Make every page static"
            ),
            correctAnswer = "They can keep server-only code out of client bundles"
        ),

        Question(
            topic = "Next.js",
            difficulty = "Hard",
            question = "Why can't Server Components use browser state hooks directly?",
            options = listOf(
                "Those hooks require client-side interactivity",
                "React has no hooks",
                "State is forbidden",
                "Next disables hooks"
            ),
            correctAnswer = "Those hooks require client-side interactivity"
        ),

        Question(
            topic = "Next.js",
            difficulty = "Hard",
            question = "What is the server/client component boundary?",
            options = listOf(
                "The point where server and client execution responsibilities meet",
                "A firewall",
                "CSS boundary",
                "DB transaction"
            ),
            correctAnswer = "The point where server and client execution responsibilities meet"
        ),

        Question(
            topic = "Next.js",
            difficulty = "Hard",
            question = "Why should boundary props be serializable?",
            options = listOf(
                "Their values need to cross the server/client boundary",
                "React forbids objects",
                "JSON is always required",
                "CSS cannot serialize"
            ),
            correctAnswer = "Their values need to cross the server/client boundary"
        ),

        Question(
            topic = "Next.js",
            difficulty = "Hard",
            question = "What is a cache tag?",
            options = listOf(
                "A label associated with cached data for selective invalidation",
                "A CSS label",
                "A route name",
                "A cookie"
            ),
            correctAnswer = "A label associated with cached data for selective invalidation"
        ),

        Question(
            topic = "Next.js",
            difficulty = "Hard",
            question = "What is on-demand revalidation?",
            options = listOf(
                "Invalidating or refreshing cache in response to an event",
                "Refreshing browser",
                "Rebuilding every route",
                "Deleting cache"
            ),
            correctAnswer = "Invalidating or refreshing cache in response to an event"
        ),

        Question(
            topic = "Next.js",
            difficulty = "Hard",
            question = "What does revalidatePath do?",
            options = listOf(
                "Invalidates cached data associated with a path",
                "Creates a route",
                "Redirects browser",
                "Loads CSS"
            ),
            correctAnswer = "Invalidates cached data associated with a path"
        ),

        Question(
            topic = "Next.js",
            difficulty = "Hard",
            question = "What does revalidateTag do?",
            options = listOf(
                "Invalidates cached data associated with a tag",
                "Creates HTML tag",
                "Changes params",
                "Calls middleware"
            ),
            correctAnswer = "Invalidates cached data associated with a tag"
        ),

        Question(
            topic = "Next.js",
            difficulty = "Hard",
            question = "What can make rendering dynamic?",
            options = listOf(
                "Using request-specific data such as cookies or headers",
                "Static strings",
                "Local CSS",
                "Fixed assets"
            ),
            correctAnswer = "Using request-specific data such as cookies or headers"
        ),

        Question(
            topic = "Next.js",
            difficulty = "Hard",
            question = "What does cookies() provide?",
            options = listOf(
                "Access to cookies in supported server contexts",
                "localStorage",
                "Only headers",
                "Database cookies"
            ),
            correctAnswer = "Access to cookies in supported server contexts"
        ),

        Question(
            topic = "Next.js",
            difficulty = "Hard",
            question = "What does headers() provide?",
            options = listOf(
                "Access to request headers in supported server contexts",
                "Response body",
                "CSS headers",
                "Environment vars"
            ),
            correctAnswer = "Access to request headers in supported server contexts"
        ),

        Question(
            topic = "Next.js",
            difficulty = "Hard",
            question = "What is a streaming fallback?",
            options = listOf(
                "Partial UI shown while slower work completes",
                "Image cache",
                "Redirect",
                "Type checking"
            ),
            correctAnswer = "Partial UI shown while slower work completes"
        ),

        Question(
            topic = "Next.js",
            difficulty = "Hard",
            question = "What is Partial Prerendering conceptually?",
            options = listOf(
                "Combining a prerendered shell with dynamic regions",
                "Client-only rendering",
                "All dynamic",
                "No streaming"
            ),
            correctAnswer = "Combining a prerendered shell with dynamic regions"
        ),

        Question(
            topic = "Next.js",
            difficulty = "Hard",
            question = "What is route segment configuration?",
            options = listOf(
                "Configuration controlling behavior such as runtime or rendering",
                "CSS config",
                "Package manifest",
                "Browser setting"
            ),
            correctAnswer = "Configuration controlling behavior such as runtime or rendering"
        ),

        Question(
            topic = "Next.js",
            difficulty = "Hard",
            question = "What is the Edge runtime suited for?",
            options = listOf(
                "Lightweight request handling near users with a limited Node API surface",
                "Heavy native modules",
                "Desktop apps",
                "Android apps"
            ),
            correctAnswer = "Lightweight request handling near users with a limited Node API surface"
        ),

        Question(
            topic = "Next.js",
            difficulty = "Hard",
            question = "What is the Node runtime useful for?",
            options = listOf(
                "Broader access to Node.js APIs and packages",
                "Browser rendering only",
                "CSS only",
                "Static HTML only"
            ),
            correctAnswer = "Broader access to Node.js APIs and packages"
        ),

        Question(
            topic = "Next.js",
            difficulty = "Hard",
            question = "What is a hydration mismatch?",
            options = listOf(
                "Server HTML differs from the client's initial render",
                "CSS mismatch",
                "Type error",
                "Database mismatch"
            ),
            correctAnswer = "Server HTML differs from the client's initial render"
        ),

        Question(
            topic = "Next.js",
            difficulty = "Hard",
            question = "What is bundle analysis useful for?",
            options = listOf(
                "Finding large client dependencies and bundle composition",
                "SQL debugging",
                "Image editing",
                "Route creation"
            ),
            correctAnswer = "Finding large client dependencies and bundle composition"
        ),

        Question(
            topic = "Next.js",
            difficulty = "Hard",
            question = "Why can a large client import increase bundle size?",
            options = listOf(
                "Its code can enter the browser client dependency graph",
                "Server grows",
                "Caching disables",
                "HTML changes"
            ),
            correctAnswer = "Its code can enter the browser client dependency graph"
        ),

        Question(
            topic = "Next.js",
            difficulty = "Hard",
            question = "What is prefetching?",
            options = listOf(
                "Fetching likely navigation resources before navigation completes",
                "Submitting forms",
                "Preloading DB rows",
                "Refreshing current page"
            ),
            correctAnswer = "Fetching likely navigation resources before navigation completes"
        ),

        Question(
            topic = "Next.js",
            difficulty = "Hard",
            question = "What is optimistic mutation?",
            options = listOf(
                "Updating UI before server confirmation with reconciliation on failure",
                "Full rebuild",
                "Permanent cache",
                "Skipping validation"
            ),
            correctAnswer = "Updating UI before server confirmation with reconciliation on failure"
        ),

        Question(
            topic = "Next.js",
            difficulty = "Hard",
            question = "What is a server-only dependency?",
            options = listOf(
                "A package that must remain on the server due to secrets or APIs",
                "Any React package",
                "Browser package",
                "CSS dependency"
            ),
            correctAnswer = "A package that must remain on the server due to secrets or APIs"
        ),

        Question(
            topic = "Next.js",
            difficulty = "Hard",
            question = "Why must server-only code stay server-side?",
            options = listOf(
                "It may expose secrets or require unavailable browser APIs",
                "CSS errors",
                "React forbids it",
                "URLs get longer"
            ),
            correctAnswer = "It may expose secrets or require unavailable browser APIs"
        ),

        Question(
            topic = "Next.js",
            difficulty = "Hard",
            question = "What does use server enable in supported patterns?",
            options = listOf(
                "Server execution for supported server actions/functions",
                "Browser hook",
                "CSS",
                "Disable cache"
            ),
            correctAnswer = "Server execution for supported server actions/functions"
        ),

        Question(
            topic = "Next.js",
            difficulty = "Hard",
            question = "What is route-level code splitting?",
            options = listOf(
                "Loading only code needed for a route or chunk",
                "Deleting JS",
                "Bundling everything",
                "Disabling navigation"
            ),
            correctAnswer = "Loading only code needed for a route or chunk"
        ),

        Question(
            topic = "Node.js",
            difficulty = "Easy",
            question = "What is Node.js?",
            options = listOf(
                "A JavaScript runtime",
                "A database",
                "A CSS framework",
                "A browser"
            ),
            correctAnswer = "A JavaScript runtime"
        ),

        Question(
            topic = "Node.js",
            difficulty = "Easy",
            question = "Which engine powers Node.js?",
            options = listOf(
                "V8",
                "SpiderMonkey",
                "JavaScriptCore",
                "Chakra"
            ),
            correctAnswer = "V8"
        ),

        Question(
            topic = "Node.js",
            difficulty = "Easy",
            question = "Which package manager is commonly bundled?",
            options = listOf(
                "npm",
                "pip",
                "gem",
                "cargo"
            ),
            correctAnswer = "npm"
        ),

        Question(
            topic = "Node.js",
            difficulty = "Easy",
            question = "Which command prints Node version?",
            options = listOf(
                "node -v",
                "node version",
                "npm node",
                "version node"
            ),
            correctAnswer = "node -v"
        ),

        Question(
            topic = "Node.js",
            difficulty = "Easy",
            question = "Which command initializes package.json?",
            options = listOf(
                "npm init",
                "node init",
                "npm start",
                "node package"
            ),
            correctAnswer = "npm init"
        ),

        Question(
            topic = "Node.js",
            difficulty = "Easy",
            question = "Which file contains project metadata?",
            options = listOf(
                "package.json",
                "node.json",
                "project.json",
                "npm.json"
            ),
            correctAnswer = "package.json"
        ),

        Question(
            topic = "Node.js",
            difficulty = "Easy",
            question = "Which directory stores installed packages?",
            options = listOf(
                "node_modules",
                "packages",
                "modules",
                "npm_packages"
            ),
            correctAnswer = "node_modules"
        ),

        Question(
            topic = "Node.js",
            difficulty = "Easy",
            question = "Which core module handles files?",
            options = listOf(
                "fs",
                "file",
                "filesystem",
                "storage"
            ),
            correctAnswer = "fs"
        ),

        Question(
            topic = "Node.js",
            difficulty = "Easy",
            question = "Which core module creates HTTP servers?",
            options = listOf(
                "http",
                "web",
                "server",
                "net-http"
            ),
            correctAnswer = "http"
        ),

        Question(
            topic = "Node.js",
            difficulty = "Easy",
            question = "Which function creates an HTTP server?",
            options = listOf(
                "http.createServer()",
                "http.server()",
                "createServerOnly()",
                "newHttp()"
            ),
            correctAnswer = "http.createServer()"
        ),

        Question(
            topic = "Node.js",
            difficulty = "Easy",
            question = "Which method starts a server listening?",
            options = listOf(
                "listen()",
                "start()",
                "open()",
                "serve()"
            ),
            correctAnswer = "listen()"
        ),

        Question(
            topic = "Node.js",
            difficulty = "Easy",
            question = "Which object contains command-line args?",
            options = listOf(
                "process.argv",
                "process.args",
                "argv.process",
                "node.args"
            ),
            correctAnswer = "process.argv"
        ),

        Question(
            topic = "Node.js",
            difficulty = "Easy",
            question = "Which object contains environment variables?",
            options = listOf(
                "process.env",
                "process.vars",
                "env.process",
                "node.envs"
            ),
            correctAnswer = "process.env"
        ),

        Question(
            topic = "Node.js",
            difficulty = "Easy",
            question = "Which method logs output?",
            options = listOf(
                "console.log()",
                "print()",
                "logger()",
                "node.print()"
            ),
            correctAnswer = "console.log()"
        ),

        Question(
            topic = "Node.js",
            difficulty = "Easy",
            question = "Which module provides EventEmitter?",
            options = listOf(
                "events",
                "event",
                "emitter",
                "events-core"
            ),
            correctAnswer = "events"
        ),

        Question(
            topic = "Node.js",
            difficulty = "Easy",
            question = "Which method registers an event listener?",
            options = listOf(
                "on()",
                "listen()",
                "subscribeOnly()",
                "eventOn()"
            ),
            correctAnswer = "on()"
        ),

        Question(
            topic = "Node.js",
            difficulty = "Easy",
            question = "Which method emits an event?",
            options = listOf(
                "emit()",
                "fire()",
                "sendEvent()",
                "triggerOnly()"
            ),
            correctAnswer = "emit()"
        ),

        Question(
            topic = "Node.js",
            difficulty = "Easy",
            question = "Which keyword waits for a Promise?",
            options = listOf(
                "await",
                "wait",
                "pause",
                "yield"
            ),
            correctAnswer = "await"
        ),

        Question(
            topic = "Node.js",
            difficulty = "Easy",
            question = "Which keyword declares async functions?",
            options = listOf(
                "async",
                "promise",
                "defer",
                "future"
            ),
            correctAnswer = "async"
        ),

        Question(
            topic = "Node.js",
            difficulty = "Easy",
            question = "Which API parses JSON?",
            options = listOf(
                "JSON.parse()",
                "JSON.read()",
                "JSON.decode()",
                "JSON.object()"
            ),
            correctAnswer = "JSON.parse()"
        ),

        Question(
            topic = "Node.js",
            difficulty = "Easy",
            question = "Which API creates JSON text?",
            options = listOf(
                "JSON.stringify()",
                "JSON.toJSON()",
                "JSON.encode()",
                "JSON.text()"
            ),
            correctAnswer = "JSON.stringify()"
        ),

        Question(
            topic = "Node.js",
            difficulty = "Easy",
            question = "What is a Buffer?",
            options = listOf(
                "An object for raw binary data",
                "A DB cache",
                "A browser cookie",
                "A CSS value"
            ),
            correctAnswer = "An object for raw binary data"
        ),

        Question(
            topic = "Node.js",
            difficulty = "Easy",
            question = "What is a readable stream?",
            options = listOf(
                "A stream that provides data to consumers",
                "Write-only stream",
                "Database",
                "Promise"
            ),
            correctAnswer = "A stream that provides data to consumers"
        ),

        Question(
            topic = "Node.js",
            difficulty = "Easy",
            question = "What is a writable stream?",
            options = listOf(
                "A stream that accepts data from producers",
                "Read-only stream",
                "Database",
                "Timer"
            ),
            correctAnswer = "A stream that accepts data from producers"
        ),

        Question(
            topic = "Node.js",
            difficulty = "Easy",
            question = "What is Express?",
            options = listOf(
                "A popular Node.js web framework",
                "Database engine",
                "JS runtime",
                "Package manager"
            ),
            correctAnswer = "A popular Node.js web framework"
        ),

        Question(
            topic = "Node.js",
            difficulty = "Medium",
            question = "What is non-blocking I/O?",
            options = listOf(
                "Continuing other work while supported I/O is handled asynchronously",
                "I/O never finishes",
                "Every I/O blocks",
                "Browser-only I/O"
            ),
            correctAnswer = "Continuing other work while supported I/O is handled asynchronously"
        ),

        Question(
            topic = "Node.js",
            difficulty = "Medium",
            question = "What is the event loop?",
            options = listOf(
                "A mechanism coordinating asynchronous callbacks",
                "Database loop",
                "CSS loop",
                "A thread per request"
            ),
            correctAnswer = "A mechanism coordinating asynchronous callbacks"
        ),

        Question(
            topic = "Node.js",
            difficulty = "Medium",
            question = "What is Express middleware?",
            options = listOf(
                "A function processing a request/response and passing control",
                "Database table",
                "Browser extension",
                "CSS layer"
            ),
            correctAnswer = "A function processing a request/response and passing control"
        ),

        Question(
            topic = "Node.js",
            difficulty = "Medium",
            question = "What does req.params contain?",
            options = listOf(
                "Route parameters",
                "Query parameters",
                "Response headers",
                "Cookies only"
            ),
            correctAnswer = "Route parameters"
        ),

        Question(
            topic = "Node.js",
            difficulty = "Medium",
            question = "What does req.query contain?",
            options = listOf(
                "Query-string parameters",
                "Route parameters",
                "Request body only",
                "Response headers"
            ),
            correctAnswer = "Query-string parameters"
        ),

        Question(
            topic = "Node.js",
            difficulty = "Medium",
            question = "What does req.body contain?",
            options = listOf(
                "Parsed request body data when supported",
                "Route parameters",
                "Response data",
                "Environment variables"
            ),
            correctAnswer = "Parsed request body data when supported"
        ),

        Question(
            topic = "Node.js",
            difficulty = "Medium",
            question = "What does res.json() do?",
            options = listOf(
                "Sends a JSON response",
                "Parses JSON request",
                "Creates a JSON file",
                "Reads a database"
            ),
            correctAnswer = "Sends a JSON response"
        ),

        Question(
            topic = "Node.js",
            difficulty = "Medium",
            question = "What does next() do in Express?",
            options = listOf(
                "Passes control to the next middleware or handler",
                "Stops process",
                "Sends JSON",
                "Starts server"
            ),
            correctAnswer = "Passes control to the next middleware or handler"
        ),

        Question(
            topic = "Node.js",
            difficulty = "Medium",
            question = "What is CORS?",
            options = listOf(
                "A browser security mechanism controlling cross-origin requests",
                "Database",
                "Compression",
                "JS engine"
            ),
            correctAnswer = "A browser security mechanism controlling cross-origin requests"
        ),

        Question(
            topic = "Node.js",
            difficulty = "Medium",
            question = "What is rate limiting?",
            options = listOf(
                "Restricting request frequency",
                "Compressing requests",
                "Caching all",
                "Blocking every request"
            ),
            correctAnswer = "Restricting request frequency"
        ),

        Question(
            topic = "Node.js",
            difficulty = "Medium",
            question = "What is authentication?",
            options = listOf(
                "Verifying identity",
                "Checking permissions",
                "Encrypting CSS",
                "Creating DB"
            ),
            correctAnswer = "Verifying identity"
        ),

        Question(
            topic = "Node.js",
            difficulty = "Medium",
            question = "What is authorization?",
            options = listOf(
                "Determining allowed actions for an authenticated user",
                "Verifying identity",
                "Hashing password",
                "Creating session"
            ),
            correctAnswer = "Determining allowed actions for an authenticated user"
        ),

        Question(
            topic = "Node.js",
            difficulty = "Medium",
            question = "What is password hashing?",
            options = listOf(
                "A one-way transformation used for safer password storage",
                "Decryption",
                "Base64",
                "Compression"
            ),
            correctAnswer = "A one-way transformation used for safer password storage"
        ),

        Question(
            topic = "Node.js",
            difficulty = "Medium",
            question = "What is JWT?",
            options = listOf(
                "JSON Web Token",
                "Java Web Token",
                "JavaScript Web Table",
                "JSON Worker Type"
            ),
            correctAnswer = "JSON Web Token"
        ),

        Question(
            topic = "Node.js",
            difficulty = "Medium",
            question = "What is a session?",
            options = listOf(
                "State representing an ongoing interaction",
                "Database engine",
                "CSS class",
                "Package version"
            ),
            correctAnswer = "State representing an ongoing interaction"
        ),

        Question(
            topic = "Node.js",
            difficulty = "Medium",
            question = "What does npm ci emphasize?",
            options = listOf(
                "Clean reproducible installation from the lockfile",
                "Interactive package creation",
                "Starting server",
                "Publishing"
            ),
            correctAnswer = "Clean reproducible installation from the lockfile"
        ),

        Question(
            topic = "Node.js",
            difficulty = "Medium",
            question = "What does npm run execute?",
            options = listOf(
                "Scripts defined in package.json",
                "Database queries",
                "Core modules",
                "Browser commands"
            ),
            correctAnswer = "Scripts defined in package.json"
        ),

        Question(
            topic = "Node.js",
            difficulty = "Medium",
            question = "What is a devDependency?",
            options = listOf(
                "A package primarily needed during development",
                "Browser-only package",
                "Uninstallable package",
                "Built-in module"
            ),
            correctAnswer = "A package primarily needed during development"
        ),

        Question(
            topic = "Node.js",
            difficulty = "Medium",
            question = "What is a peer dependency?",
            options = listOf(
                "A package expected to be supplied by the consuming project",
                "Global package",
                "Built-in module",
                "Production-only package"
            ),
            correctAnswer = "A package expected to be supplied by the consuming project"
        ),

        Question(
            topic = "Node.js",
            difficulty = "Medium",
            question = "What does stream.pipe() do?",
            options = listOf(
                "Connects a readable stream to a writable stream",
                "Stops stream",
                "Creates file",
                "Starts server"
            ),
            correctAnswer = "Connects a readable stream to a writable stream"
        ),

        Question(
            topic = "Node.js",
            difficulty = "Medium",
            question = "What is backpressure?",
            options = listOf(
                "Handling a producer faster than a consumer",
                "Authentication",
                "DB locking",
                "Memory encryption"
            ),
            correctAnswer = "Handling a producer faster than a consumer"
        ),

        Question(
            topic = "Node.js",
            difficulty = "Medium",
            question = "What is a Transform stream?",
            options = listOf(
                "A stream that modifies data as it passes through",
                "Read-only",
                "DB stream",
                "Timer"
            ),
            correctAnswer = "A stream that modifies data as it passes through"
        ),

        Question(
            topic = "Node.js",
            difficulty = "Medium",
            question = "What is a Duplex stream?",
            options = listOf(
                "A stream that is readable and writable",
                "Read-only",
                "Write-only",
                "Two files"
            ),
            correctAnswer = "A stream that is readable and writable"
        ),

        Question(
            topic = "Node.js",
            difficulty = "Medium",
            question = "What does HTTP 404 mean?",
            options = listOf(
                "Not Found",
                "Bad Request",
                "Unauthorized",
                "Server Error"
            ),
            correctAnswer = "Not Found"
        ),

        Question(
            topic = "Node.js",
            difficulty = "Medium",
            question = "What does HTTP 500 mean?",
            options = listOf(
                "Internal Server Error",
                "Not Found",
                "Forbidden",
                "Created"
            ),
            correctAnswer = "Internal Server Error"
        ),

        Question(
            topic = "Node.js",
            difficulty = "Hard",
            question = "What is libuv?",
            options = listOf(
                "The library providing Node.js async I/O infrastructure",
                "JS compiler",
                "Database",
                "Web framework"
            ),
            correctAnswer = "The library providing Node.js async I/O infrastructure"
        ),

        Question(
            topic = "Node.js",
            difficulty = "Hard",
            question = "What is the libuv thread pool used for?",
            options = listOf(
                "Certain asynchronous operations outside main JS execution",
                "Every callback",
                "React rendering",
                "CSS serving"
            ),
            correctAnswer = "Certain asynchronous operations outside main JS execution"
        ),

        Question(
            topic = "Node.js",
            difficulty = "Hard",
            question = "Which variable controls libuv pool size?",
            options = listOf(
                "UV_THREADPOOL_SIZE",
                "NODE_POOL_SIZE",
                "LIBUV_THREADS",
                "UV_WORKERS"
            ),
            correctAnswer = "UV_THREADPOOL_SIZE"
        ),

        Question(
            topic = "Node.js",
            difficulty = "Hard",
            question = "Why can CPU-heavy JS hurt Node responsiveness?",
            options = listOf(
                "It can block the event loop",
                "Creates DBs",
                "Disables HTTP",
                "Speeds loop"
            ),
            correctAnswer = "It can block the event loop"
        ),

        Question(
            topic = "Node.js",
            difficulty = "Hard",
            question = "What is process.nextTick notable for?",
            options = listOf(
                "Its callbacks run before the event loop proceeds to later phases",
                "Always after setImmediate",
                "Creates worker",
                "Runs once only"
            ),
            correctAnswer = "Its callbacks run before the event loop proceeds to later phases"
        ),

        Question(
            topic = "Node.js",
            difficulty = "Hard",
            question = "Which phase processes setImmediate callbacks?",
            options = listOf(
                "Check phase",
                "Timers phase",
                "Poll phase",
                "Startup phase"
            ),
            correctAnswer = "Check phase"
        ),

        Question(
            topic = "Node.js",
            difficulty = "Hard",
            question = "What are worker_threads useful for?",
            options = listOf(
                "CPU-intensive JavaScript work in separate threads",
                "CSS",
                "DB tables",
                "npm replacement"
            ),
            correctAnswer = "CPU-intensive JavaScript work in separate threads"
        ),

        Question(
            topic = "Node.js",
            difficulty = "Hard",
            question = "What is child_process for?",
            options = listOf(
                "Creating and managing child processes",
                "React children",
                "Browser children",
                "CSS"
            ),
            correctAnswer = "Creating and managing child processes"
        ),

        Question(
            topic = "Node.js",
            difficulty = "Hard",
            question = "What is graceful shutdown?",
            options = listOf(
                "Stopping a service while allowing in-flight work to finish",
                "Killing immediately",
                "Deleting logs",
                "Restarting requests"
            ),
            correctAnswer = "Stopping a service while allowing in-flight work to finish"
        ),

        Question(
            topic = "Node.js",
            difficulty = "Hard",
            question = "Which signal is commonly used for graceful termination?",
            options = listOf(
                "SIGTERM",
                "SIGHTTP",
                "SIGNODE",
                "SIGSTOPONLY"
            ),
            correctAnswer = "SIGTERM"
        ),

        Question(
            topic = "Node.js",
            difficulty = "Hard",
            question = "What is AsyncLocalStorage for?",
            options = listOf(
                "Maintaining context across async operations",
                "HTTP servers",
                "CSS",
                "JSON"
            ),
            correctAnswer = "Maintaining context across async operations"
        ),

        Question(
            topic = "Node.js",
            difficulty = "Hard",
            question = "What does AbortController help with?",
            options = listOf(
                "Signaling cancellation to supported async operations",
                "Creating workers",
                "Parsing URLs",
                "Starting streams"
            ),
            correctAnswer = "Signaling cancellation to supported async operations"
        ),

        Question(
            topic = "Node.js",
            difficulty = "Hard",
            question = "What is a memory leak?",
            options = listOf(
                "Memory retained when it is no longer needed",
                "Network timeout",
                "Syntax error",
                "Closed socket"
            ),
            correctAnswer = "Memory retained when it is no longer needed"
        ),

        Question(
            topic = "Node.js",
            difficulty = "Hard",
            question = "What is a heap snapshot useful for?",
            options = listOf(
                "Investigating memory usage and leaks",
                "Routes",
                "npm install",
                "Workers"
            ),
            correctAnswer = "Investigating memory usage and leaks"
        ),

        Question(
            topic = "Node.js",
            difficulty = "Hard",
            question = "What does Node inspector help with?",
            options = listOf(
                "Debugging and profiling applications",
                "Installing dependencies",
                "DNS",
                "Databases"
            ),
            correctAnswer = "Debugging and profiling applications"
        ),

        Question(
            topic = "Node.js",
            difficulty = "Hard",
            question = "What does --inspect enable?",
            options = listOf(
                "The Node inspector for debugging",
                "Production mode",
                "Cluster mode",
                "Compression"
            ),
            correctAnswer = "The Node inspector for debugging"
        ),

        Question(
            topic = "Node.js",
            difficulty = "Hard",
            question = "What is CommonJS module caching?",
            options = listOf(
                "Loaded modules can be reused from cache",
                "Downloaded every time",
                "Never stored",
                "JSON only"
            ),
            correctAnswer = "Loaded modules can be reused from cache"
        ),

        Question(
            topic = "Node.js",
            difficulty = "Hard",
            question = "What can circular CommonJS dependencies cause?",
            options = listOf(
                "Partially initialized exports",
                "Always crash",
                "Delete DB",
                "Unpublish package"
            ),
            correctAnswer = "Partially initialized exports"
        ),

        Question(
            topic = "Node.js",
            difficulty = "Hard",
            question = "What is dynamic import()?",
            options = listOf(
                "An expression that loads a module asynchronously",
                "Sync require alias",
                "HTTP request",
                "CSS import"
            ),
            correctAnswer = "An expression that loads a module asynchronously"
        ),

        Question(
            topic = "Node.js",
            difficulty = "Hard",
            question = "What is connection pooling?",
            options = listOf(
                "Reusing a pool of connections",
                "One per request forever",
                "Caching passwords",
                "Sharing CSS"
            ),
            correctAnswer = "Reusing a pool of connections"
        ),

        Question(
            topic = "Node.js",
            difficulty = "Hard",
            question = "What is structured logging?",
            options = listOf(
                "Logging in a consistent machine-readable structure",
                "Only stack traces",
                "Only files",
                "Compression"
            ),
            correctAnswer = "Logging in a consistent machine-readable structure"
        ),

        Question(
            topic = "Node.js",
            difficulty = "Hard",
            question = "What is a correlation ID?",
            options = listOf(
                "An identifier tracing a request across components",
                "DB password",
                "Package version",
                "Worker ID"
            ),
            correctAnswer = "An identifier tracing a request across components"
        ),

        Question(
            topic = "Node.js",
            difficulty = "Hard",
            question = "What is a circuit breaker?",
            options = listOf(
                "Temporarily stopping calls to a failing dependency",
                "Breaking TCP",
                "Restarting Node",
                "Deleting requests"
            ),
            correctAnswer = "Temporarily stopping calls to a failing dependency"
        ),

        Question(
            topic = "Node.js",
            difficulty = "Hard",
            question = "What is API idempotency?",
            options = listOf(
                "Repeating a request has the same intended effect as once",
                "Every request unique",
                "Only GET",
                "Always cached"
            ),
            correctAnswer = "Repeating a request has the same intended effect as once"
        ),

        Question(
            topic = "Node.js",
            difficulty = "Hard",
            question = "What is observability?",
            options = listOf(
                "Understanding behavior through logs, metrics, and traces",
                "Only console.log",
                "Only CPU",
                "Only backups"
            ),
            correctAnswer = "Understanding behavior through logs, metrics, and traces"
        )

    )

    fun getQuestions(
        selectedTopics: List<String>,
        difficulty: String
    ): List<Question> {

        // 25 questions PER selected topic.
        // 1 topic  = 25 questions
        // 2 topics = 50 questions
        // 3 topics = 75 questions
        val selected = selectedTopics
            .distinct()
            .flatMap { selectedTopic ->
                allQuestions
                    .filter { question ->
                        question.topic.equals(selectedTopic, ignoreCase = true) &&
                                question.difficulty.equals(difficulty, ignoreCase = true)
                    }
                    .distinctBy { it.question.trim().lowercase() }
                    .shuffled()
                    .take(25)
            }
            .shuffled()

        // Balanced A/B/C/D positions, then randomized.
        // 0=A, 1=B, 2=C, 3=D.
        val answerPositions = mutableListOf<Int>()

        repeat(selected.size / 4) {
            answerPositions.add(0)
            answerPositions.add(1)
            answerPositions.add(2)
            answerPositions.add(3)
        }

        repeat(selected.size % 4) {
            answerPositions.add(it)
        }

        answerPositions.shuffle()

        return selected.mapIndexed { index, question ->

            val correct = question.correctAnswer

            val wrongOptions = question.options
                .filter { it != correct }
                .shuffled()
                .toMutableList()

            val correctPosition = answerPositions[index]

            wrongOptions.add(correctPosition, correct)

            Question(
                topic = question.topic,
                difficulty = question.difficulty,
                question = question.question,
                options = wrongOptions,
                correctAnswer = correct
            )
        }
    }
}