package com.core.container;

import com.core.annotation.RequestMapping;
import com.core.provider.ComponentProvider;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

public class ComponentContainer {

    private ComponentProvider componentProvider;
    private Map<String, Class<? extends Annotation>> annotationClasses;
    private List<Object> components;

    public ComponentContainer() {
        componentProvider = new ComponentProvider();
        annotationClasses = componentProvider.getAnnotationClasses();
        components = componentProvider.initComponents();
    }

    public ComponentProvider getComponentProvider() {
        return componentProvider;
    }

    public void resolveGet(HttpServletRequest request, HttpServletResponse response) {
        Class<? extends Annotation> requestAnnotation = annotationClasses.get(RequestMapping.class.getName());
        String context = request.getContextPath() + request.getServletPath();
        try {
            String uri = "/" + new URI(context).relativize(new URI(request.getRequestURI())).getPath();
            components.forEach(component -> Arrays.stream(component.getClass().getDeclaredMethods())
                    .filter(method -> method.isAnnotationPresent(requestAnnotation))
                    .filter(method -> methodIsEndPoint(method.getAnnotation(requestAnnotation), uri))
                    .forEach(method -> {
                        try {
                            method.invoke(component, request, response);
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    })
            );
        } catch (URISyntaxException e) {
            e.printStackTrace();
        }
    }

    private boolean methodIsEndPoint(Annotation annotation, String url) {
        String value = null;
        try {
            Method valueMethod = annotation.annotationType().getMethod("value");
            value = (String) valueMethod.invoke(annotation);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return url.equals(value);
    }
}
