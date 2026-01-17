package com.boogon.boots.core;

import java.util.ArrayList;
import java.util.List;

public class PipelineBuilder {
    protected final List<Component> components;

    public PipelineBuilder() {
        this.components = new ArrayList<>();
    }

    public PipelineBuilder addComponent(Component component) {
        if (component == null) {
            throw new IllegalArgumentException("Component cannot be null");
        }
        components.add(component);
        return this;
    }

    public Pipeline build() {
        return new Pipeline(components);
    }
}
