package OptionalExamples;

import java.util.Optional;

public class OptionalDemo {
    public static void main(String[] args) {
        //of, empty, ofNullable

        //empty
        Optional<Object> empty = Optional.empty();
        System.out.println(empty);

        String email = "akhila@gmail.com";
//        String email = null;
        //of
        Optional<String> email1 = Optional.of(email); //if email doesn't have value then it's throw Null pointer exception.
        System.out.println(email1);

//        String emailValue = null;
        String emailValue = "akki@gmail.com";
        //OfNullable
        Optional<String> StringOptional = Optional.ofNullable(emailValue);//this method don't throw null pointer exception
        System.out.println(StringOptional);

        //get() - to retireve the optional class object values (Optional is single value container)
        if(StringOptional.isPresent()){  //StringOptional.ifPresent(System.out::println);
            System.out.println(StringOptional.get());
        }

        //orElse()
        String defaultOptional = StringOptional.orElse("default@gmail.com");
        System.out.println(defaultOptional);

        //orElseGet()
        String defaultOptional2 = StringOptional.orElseGet(() -> "default@gmail.com");
        System.out.println(defaultOptional2);

        //orElseThrow()
        String emailNotExist = StringOptional.orElseThrow(() -> new IllegalArgumentException("Email not exist"));
        System.out.println(emailNotExist);

        Optional<String> gender = Optional.of("Female");
        Optional<String> emptyOptional = Optional.empty();

        gender.ifPresent((s)->System.out.println("Value is present"+s));

        emptyOptional.ifPresent((s)->System.out.println("Value is not present"));

        //filter()
        String result = " abc ";
        if(result != null && result.contains("abc")){
            System.out.println("result:"+result);
        }

        Optional<String> optionalStr = Optional.of(result);
        optionalStr.filter(s->s.contains("abc"))
                .ifPresent(s->System.out.println("s:"+s));

        //map()
        optionalStr.filter(s->s.contains("abc"))
                .map(String::trim)
                .ifPresent(s->System.out.println(s));
    }
}
