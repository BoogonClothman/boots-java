package com.boogon.boots.core;

import java.util.ArrayList;
import java.util.List;

/**
 * A sequential processing pipeline that applies a series of components to a message.
 * The pipeline executes components in the order they are provided.
 * Each component's `process` method is called with current message,
 * and its return value becomes the input to the next component.
 * Example:
 * <pre>{@code
 * LoggerComponent logger = new LoggerComponent();
 * UpperComponent upper = new UpperComponent();
 * Pipeline pipe = new Pipeline(List.of(logger, upper));
 * Message<?> result = pipe.run(Message.newInstance("inputs", "hello"));
 * System.out.println(result.getPayload()); // HELLO
 * }</pre>
 */
public class Pipeline {
    protected final List<Component> components;

    /**
     * Initialize a new pipeline instance with a sequence of components.
     * The input is materialized into a list to support safe iteration and length checks.
     * This allows passing generators, tuples, or other iterables without side effects.
     *
     * @param components An iterable of `Component` instances.
     *                   Must not be empty. Each item must be an instance of `Component`.
     * @throws IllegalArgumentException If no components provided.
     * @throws IllegalArgumentException If any component is not an instance of `Component`.
     */
    public Pipeline(Iterable<Component> components) {
        // Materialize into a list
        List<Component> componentList = new ArrayList<>();
        for (Component component : components) {
            componentList.add(component);
        }

        if (componentList.isEmpty()) {
            throw new IllegalStateException("No components provided.");
        }

        int index = 0;
        for (Component component : componentList) {
            if (component == null) {
                throw new IllegalStateException(
                        "Component at index " + index + " is null."
                );
            }
            index++;
        }
        this.components = componentList;
    }

    /**
     * Run the pipeline with the given message.
     *
     * @param message The input message to process.
     * @return The final message after processing by all components.
     */
    public Message<?> run(Message<?> message) {
        Message<?> current = message;
        for (Component component : components) {
            current = component.process(current);
        }
        return current;
    }

    /**
     * List the names of components in the pipeline.
     *
     * @return A list of component names.
     */
    public List<String> list() {
        List<String> names = new ArrayList<>();
        for (Component component : components) {
            names.add(component.getName());
        }
        return names;
    }

    /**
     * Return the number of components in the pipeline.
     * Enables the built-in `size()` method.
     *
     * @return The count of components.
     */
    public int size() {
        return components.size();
    }

    @Override
    public String toString() {
        return "Pipeline(components=" + components + ")";
    }
}
