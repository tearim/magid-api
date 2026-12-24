package com.zarterstein.magid.api.tags;

/**
 * How the value of a {@link MagidAttribute} is read. What the value <i>names</i> (a scene, a symbol, …) is a separate
 * question: {@link MagidAttribute#refersTo()}. A special format that only one tag checks (a hotkey), or that goes to the client as it is (CSS, a colour), is {@link #TEXT}.
 *
 * @author Mark-Marion Gondelman (Design, Orchestration)
 * @author Code: Claude Code (human-supervised agentic implementation)
 */
public enum AttributeType {
    /** Any text, a name included; the default. Also a {@code when}: a criterion in plain language (not evaluated by Magid). */
    TEXT,
    /** A whole number. */
    INTEGER,
    /** A number, with or without decimals. */
    DECIMAL,
    /** A setting that is on or off: {@code yes}, {@code true}, {@code 1} and {@code enabled} (any case) are on, all else is off. */
    SWITCH,
    /** {@code true} or {@code false} only, usually from an expression: {@code if}, {@code really}. */
    CONDITION,
    /**
     * Does something only with {@code true} (any case): {@code redeclare="true"}. Any other value is ignored, which a
     * reader reports as a likely mistake, not as an error.
     */
    FLAG,
    /**
     * Does something only with one value, the first of {@link MagidAttribute#values()} (any case). Any other value is
     * ignored, which a reader reports as a likely mistake, not as an error. With {@code true} as that value, it is a
     * {@link #FLAG}.
     */
    SINGLE_VALUE,
    /** One of {@link MagidAttribute#values()}, nothing else. */
    ONE_OF,
    /** Milliseconds; {@link MagidAttribute#values()} may add words, e.g. {@code DRAMATIC}. */
    DURATION,
    /** An address: {@code magid:///…} for a file of the bundle, or {@code https://…}. */
    URL,
    /** A path inside the story's bundle. */
    FILE
}
