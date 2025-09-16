package StringBufferExamples;

public class StringBufferExample {
//            | Method             | Description                            |
//            | ------------------ | -------------------------------------- |
//            | `append()`         | Add content at end                     |
//            | `insert()`         | Insert content at position             |
//            | `replace()`        | Replace characters from start to end-1 |
//            | `delete()`         | Delete characters from start to end-1  |
//            | `deleteCharAt()`   | Delete character at index              |
//            | `reverse()`        | Reverse the buffer                     |
//            | `charAt()`         | Get character at index                 |
//            | `length()`         | Number of characters                   |
//            | `capacity()`       | Buffer size                            |
//            | `ensureCapacity()` | Ensure capacity                        |
//            | `setCharAt()`      | Set character at specific index        |
//            | `substring()`      | Return substring                       |
//            | `toString()`       | Convert to string                      |

    public static void main(String[] args) {
        StringBuffer sb = new StringBuffer("hello");
        sb.append(" world");
        sb.insert(6,"Java");
        sb.replace(6,10,"Awesome");
        sb.delete(6,14);
        sb.deleteCharAt(6);
        sb.reverse();
        char c = sb.charAt(1);
        System.out.println(sb);
        System.out.println(c);
        System.out.println(sb.length());
        System.out.println(sb.capacity());
        sb.ensureCapacity(30);
        System.out.println(sb.capacity());
        sb.setCharAt(1, 'a');
        System.out.println(sb);
        String sub = sb.substring(6, 9);
        System.out.println(sub);
        String str = sb.toString();
        System.out.println(str);
    }
}
