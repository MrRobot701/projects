package com.core.loader;

import com.core.annotation.MyComponent;

import java.io.*;
import java.lang.annotation.Annotation;
import java.nio.file.Files;
import java.util.*;

public class ComponentsClassLoader extends ClassLoader {

    private File componentsDir;
    private final List<Class<?>> componentClasses;
    private final Map<String, Class<? extends Annotation>> annotationClasses;

    public ComponentsClassLoader() {
        super(ComponentsClassLoader.class.getClassLoader());
        String componentsClasspath = getClass().getProtectionDomain()
                .getCodeSource()
                .getLocation()
                .getPath();
        this.componentsDir = new File(componentsClasspath);
        this.componentClasses = new ArrayList<>();
        this.annotationClasses = new HashMap<>();
        loadAnnotations("com/core/annotation");
    }

    public Map<String, Class<? extends Annotation>> getAnnotationClasses() {
        return annotationClasses;
    }

    public void setComponentsDir(String path) {
        this.componentsDir = new File(path);
    }

    public List<Class<?>> getComponentClasses() {
        return componentClasses;
    }

    @SuppressWarnings("unchecked")
    public void loadAnnotations(String annotationsPath) {
        File annotationDir = componentsDir.toPath().resolve(annotationsPath).toFile();
        File[] annotationFiles = annotationDir.listFiles();
        for (File annotationFile: annotationFiles) {
            if (annotationFile.getName().endsWith(".class")) {
                Class<? extends Annotation> annotationClass = (Class<? extends Annotation>)
                        defineClassFrom(annotationFile);

                String name = annotationClass.getName();
                annotationClasses.put(name, annotationClass);
            }
        }
    }

    public void loadComponentClasses() {
        loadComponentClasses(new File[] {this.componentsDir});
    }

    private void loadComponentClasses(File[] files) {
        for (File file: files) {
            if (file.isDirectory() && file.list() != null) {
                loadComponentClasses(file.listFiles());
            } else if (file.getName().endsWith(".class")) {
                Class<?> clazz = defineClassFrom(file);
                Class<? extends Annotation> annotationClass = annotationClasses.get(MyComponent.class.getName());
                if (clazz.isAnnotationPresent(annotationClass)) {
                    this.componentClasses.add(clazz);
                }
            }
        }
    }

    private Class<?> defineClassFrom(File file) {
        String className = getBinaryClassName(file);
        Class<?> clazz = super.findLoadedClass(className);
        if (clazz == null) {
            try {
                byte[] classBytes = Files.readAllBytes(file.toPath());
                clazz = defineClass(null, classBytes, 0, classBytes.length);
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        return clazz;
    }

    private String getBinaryClassName(File file) {
        return componentsDir.toPath()
                .relativize(file.toPath())
                .toString()
                .replace(".class", "")
                .replace(File.separatorChar, '.');
    }
}
