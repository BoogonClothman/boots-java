package com.boogon.boots.core;

import java.util.UUID;

public class Runtime {
    protected final Inputs inputs;
    protected final Outputs outputs;
    protected final Pipeline pipeline;
    protected final String rid;

    public Runtime(Inputs inputs, Outputs outputs, Pipeline pipeline) {
        this.inputs = inputs;
        this.outputs = outputs;
        this.pipeline = pipeline;
        this.rid = generateRid();
    }

    private String generateRid() {
        return UUID.randomUUID().toString();
    }

    public void run() {
        String executionId = UUID.randomUUID().toString();
        Message<?> inputmsg = this.inputs.read();
        Message<?> result = this.pipeline.run(inputmsg);
        this.outputs.write(result);
    }
}
