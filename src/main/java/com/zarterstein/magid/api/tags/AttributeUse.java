package com.zarterstein.magid.api.tags;

/**
 * What a tag does with the thing an attribute names ({@link MagidAttribute#refersTo()}).
 *
 * @author Mark-Marion Gondelman (Design, Orchestration)
 * @author Code: Claude Code (human-supervised agentic implementation)
 */
public enum AttributeUse {
    /** Needs it to exist: {@code <jump scene>}, {@code <use-fragment id>}. The default. */
    READS,
    /** Creates it, or replaces it: {@code <fragment id>}, {@code <declare var>}. */
    DEFINES,
    /** Changes its value: {@code <set id>}, {@code <fetch receiver>}. */
    WRITES,
    /** Removes it: {@code <forget memory>}, {@code <remove-choice action>}. */
    REMOVES
}
