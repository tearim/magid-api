package com.zarterstein.magid.api.tags;

/**
 * Whether a tag needs an attribute ({@link MagidAttribute#required()}).
 *
 * @author Mark-Marion Gondelman (Design, Orchestration)
 * @author Code: Claude Code (human-supervised agentic implementation)
 */
public enum AttributeRequired {
    /** The tag works without it. The default. */
    NO,
    /**
     * It depends on the rest of the tag: {@code value} of {@code <declare>} is needed with {@code const}, not with
     * {@code var}. When, is for people to read in {@link MagidAttribute#description()}; the rule itself is code, in the
     * tag and in the tools that check it.
     */
    SOMETIMES,
    /** The tag never works without it. */
    YES
}
