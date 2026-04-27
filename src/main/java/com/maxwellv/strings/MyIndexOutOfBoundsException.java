package com.maxwellv.strings;

/**
 * Thrown when an explicit position argument falls outside the bounds of the
 * current string. We use a custom unchecked exception (rather than reusing
 * {@link IndexOutOfBoundsException}) so callers can catch out-of-bounds
 * errors that originate inside this library without also catching errors
 * from any other indexing operations they may be doing.
 */
public class MyIndexOutOfBoundsException extends RuntimeException {

    private static final long serialVersionUID = 8226094121089030034L;

    public MyIndexOutOfBoundsException(String message) {
        super(message);
    }

    public MyIndexOutOfBoundsException() {
        super();
    }
}
