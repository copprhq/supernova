package com.coppr.supernova.extension;

import supernova.annotations.Concept;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Concept
public abstract class Extensible {

    private final Map<Class<? extends Extension>, Extension> extensions = new ConcurrentHashMap<>();

    public Extensible() {
    }

    public void addExtension(Extension extension) {
        extensions.put(extension.getClass(), extension);
    }

    public <E extends Extension> E extension(Class<E> extensionClass) {
        return extensionClass.cast(extensions.get(extensionClass));
    }

    public List<Extension> extensions() {
        return extensions.values().stream().toList();
    }
}
