package com.core.provider;

import com.core.loader.ComponentsClassLoader;

import java.lang.annotation.Annotation;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class ComponentProvider {

    private final ComponentsClassLoader loader;
    private final Map<String, Class<? extends Annotation>> annotationClasses;
    private final List<Class<?>> componentClasses;
    private List<Object> componentInstances;

    public ComponentProvider() {
        loader = new ComponentsClassLoader();
        loader.loadComponentClasses();
        annotationClasses = loader.getAnnotationClasses();
        componentClasses = loader.getComponentClasses();
    }

    public Map<String, Class<? extends Annotation>> getAnnotationClasses() {
        return annotationClasses;
    }

    public List<Class<?>> getComponentClasses() {
        return componentClasses;
    }

    public void setComponentResource(String path) {
        loader.setComponentsDir(path);
    }

    public List<Object> initComponents() {
        if (componentInstances == null) {
            componentInstances = new ArrayList<>(componentClasses.size());
            for (Class<?> clazz : componentClasses) {
                try {
                    Constructor<?> constructor = clazz.getConstructor();
                    componentInstances.add(constructor.newInstance());
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
        return componentInstances;
    }
}
