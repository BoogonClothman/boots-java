package  com.boogon.boots.core;

public interface Component {
    Message<?> process(Message<?> message);
    String getName();
}