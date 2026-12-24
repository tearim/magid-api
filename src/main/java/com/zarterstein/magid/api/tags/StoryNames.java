package com.zarterstein.magid.api.tags;

/**
 * The kinds of thing an attribute can name, for {@link MagidAttribute#refersTo()}. Strings, not an enum, so that a
 * tagpack can add its own kinds: {@code refersTo = "persona"} on both {@code <olla-persona id>} and {@code <olla-reply persona>}
 * is all a tool needs to list a persona's uses and to rename it.
 *
 * @author Mark-Marion Gondelman (Design, Orchestration)
 * @author Code: Claude Code (human-supervised agentic implementation)
 */
public final class StoryNames {
    public static final String SCENE = "scene";
    /**
     * Where a jump goes: a scene, or {@code key@scene}, which goes to that scene and runs its choice {@code key}
     * there. Without {@code @}, the value is a scene.
     */
    public static final String DESTINATION = "destination";
    public static final String ENDING = "ending";
    /** A choice's key: the part of its {@code title} before {@code @}. */
    public static final String CHOICE = "choice";
    /**
     * A choice with its scene: {@code key} for a choice of the current scene, or {@code key@scene} for one of another
     * scene. Without {@code @}, the value is a choice's key, not a scene (unlike {@link #DESTINATION}).
     */
    public static final String CHOICE_ADDRESS = "choice-address";
    /** The {@code id} of an {@code <action>}. */
    public static final String ACTION = "action";
    public static final String FRAGMENT = "fragment";
    public static final String FUNCTION = "function";
    /** A function's parameter, scoped by the function. Where it is defined, it may have a type and a default: {@code n:int=1}. */
    public static final String PARAMETER = "parameter";
    public static final String ACTOR = "actor";
    /** A symbol written in full, as {@code SymbolRef} parses it: {@code $x}, {@code #x}, {@code hero.x}, {@code hero::x}. */
    public static final String SYMBOL = "symbol";
    /** A variable without its prefix: {@code <declare var="x">}. */
    public static final String VARIABLE = "variable";
    /** A constant without its prefix: {@code <declare const="x">}. */
    public static final String CONSTANT = "constant";
    /** A memory: {@code hero.x}, or only {@code x} with its actor in the attribute {@link MagidAttribute#scopedBy()}. */
    public static final String MEMORY = "memory";
    /** An actor's attribute: {@code hero::x}, or only {@code x} with its actor in {@link MagidAttribute#scopedBy()}. */
    public static final String ACTOR_ATTRIBUTE = "actor-attribute";
    /** A CSS class of the story's stylesheets; lists of them have {@code separator = " "}. */
    public static final String CSS_CLASS = "css-class";
    public static final String REFERENCE = "reference";
    /** A setting of the server or the pack, by its key. Never the secret itself: {@code <olla-cfg api-key>}. */
    public static final String SETTING = "setting";

    private StoryNames() {}
}
