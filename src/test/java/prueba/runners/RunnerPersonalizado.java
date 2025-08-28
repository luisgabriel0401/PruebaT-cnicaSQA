package prueba.runners;

import net.serenitybdd.cucumber.CucumberWithSerenity;
import org.junit.runner.Description;
import org.junit.runner.Runner;
import org.junit.runner.notification.RunNotifier;

import java.lang.annotation.Annotation;
import java.lang.reflect.Method;

import prueba.utils.BeforeSuite;

public class RunnerPersonalizado extends Runner {

    private final Class<?> testClass;
    private CucumberWithSerenity delegate;

    public RunnerPersonalizado(Class<?> testClass) throws Exception {
        this.testClass = testClass;
        this.delegate = new CucumberWithSerenity(testClass);
    }

    @Override
    public Description getDescription() {
        return delegate.getDescription();
    }

    private void runAnnotatedMethods(Class<? extends Annotation> annotation) throws Exception {
        for (Method method : this.testClass.getMethods()) {
            if (method.isAnnotationPresent(annotation)) {
                method.invoke(null);
            }
        }
    }

    @Override
    public void run(RunNotifier notifier) {
        try {
            runAnnotatedMethods(BeforeSuite.class);
            delegate = new CucumberWithSerenity(testClass);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        delegate.run(notifier);
    }
}
