package pl.example.processor;

import pl.example.annotation.Hello;

import javax.annotation.processing.*;
import javax.lang.model.SourceVersion;
import javax.lang.model.element.Element;
import javax.lang.model.element.TypeElement;
import java.util.Set;

@SupportedAnnotationTypes("pl.example.annotation.Hello")
@SupportedSourceVersion(SourceVersion.RELEASE_17)
public class HelloProcessor extends AbstractProcessor {

    @Override
    public boolean process(Set<? extends TypeElement> annotations,
                           RoundEnvironment roundEnv) {

        for (Element element : roundEnv.getElementsAnnotatedWith(Hello.class)) {
            Hello hello = element.getAnnotation(Hello.class);
            System.out.println(
                    "[ANNOTATION PROCESSOR] Hello "
                            + hello.value()
                            + " from "
                            + element.getSimpleName()
            );
        }

        return true;
    }
}
