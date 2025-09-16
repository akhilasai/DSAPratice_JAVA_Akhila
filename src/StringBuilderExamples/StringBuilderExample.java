package StringBuilderExamples;

public class StringBuilderExample {
//            | Method             | Description                            |
//            | ------------------ | -------------------------------------- |
//            | `append()`         | Add string at the end                  |
//            | `insert()`         | Insert string at index                 |
//            | `delete()`         | Delete from start to end-1             |
//            | `deleteCharAt()`   | Delete character at index              |
//            | `replace()`        | Replace range with another string      |
//            | `reverse()`        | Reverse content                        |
//            | `charAt()`         | Get char at index                      |
//            | `length()`         | Get length                             |
//            | `capacity()`       | Get capacity                           |
//            | `ensureCapacity()` | Make sure capacity is at least a value |
//            | `setCharAt()`      | Set char at index                      |
//            | `substring()`      | Get substring                          |
//            | `toString()`       | Convert to string                      |

    public static void main(String[] args) {
        StringBuilder sb = new StringBuilder("Hello");
        sb.append(" World");
        sb.insert(6,"Java ");
        sb.delete(6,11);
        sb.deleteCharAt(1);
        sb.replace(6,11,"Java");
        sb.reverse();
        System.out.println(sb);
        char c = sb.charAt(1);
        System.out.println(c);
        System.out.println(sb.length());
        System.out.println(sb.capacity());
        sb.ensureCapacity(50);
        System.out.println(sb.capacity());
        sb.setCharAt(1, 'a');
        System.out.println(sb);
        String sub = sb.substring(6, 10);
        System.out.println(sub);
        String str = sb.toString();
        System.out.println(str);
    }
}
