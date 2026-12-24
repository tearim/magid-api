package com.zarterstein.magid.api.tags;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Repeatable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Describes one attribute of a tag, for whoever reads a story without running it: linters, Magid Markdown, the XSD,
 * editors. It stands beside {@link MagidXmlTag}, once per attribute:
 *
 * <pre>{@code
 * @MagidXmlTag(target = "show-choice, showchoice")
 * @MagidAttribute(name = "scene",  mdPosition = 0, refersTo = StoryNames.SCENE, evaluated = false,
 *                 description = "The scene of the choice; without it, the current one")
 * @MagidAttribute(name = "choice", mdPosition = 1, main = true, required = AttributeRequired.YES,
 *                 refersTo = StoryNames.CHOICE, scopedBy = "scene", evaluated = false,
 *                 description = "The choice to show")
 * public class ShowChoiceTag …
 * }</pre>
 *
 * It describes and does not enforce: the tag still reads and checks its attributes itself. Rules that depend on
 * another attribute ("{@code from} is needed when {@code scene} is dynamic") stay in code; the annotation says only
 * {@link AttributeRequired#SOMETIMES}.
 * <p>
 * An attribute declared on a superclass counts for its subclasses; a subclass that declares the same {@link #on()} and
 * {@link #name()} replaces it. Java's {@code getAnnotationsByType} does not do this: readers walk up the classes.
 * </p>
 */
@Documented
@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
@Repeatable(MagidAttribute.List.class)
public @interface MagidAttribute {

    /**
     * The name to write. {@code "param-*"} is every name that starts so, {@code "*"} every name not declared otherwise:
     * the story chooses the names. Any name is right, unless {@link #nameRefersTo()} says where the allowed ones are
     * defined.
     */
    String name();

    /** Other names that mean the same, e.g. {@code what} for {@code value}. Tools write {@link #name()}. */
    String[] aliases() default {};

    /**
     * Which elements carry it. Empty: every name of the class, and of its subclasses where it is declared on a
     * superclass. Otherwise only these: some of the tag's names ({@code role} on {@code story-author} only; on a
     * superclass, names of its subclasses, so that one declaration serves several tags), or a child element the class
     * reads itself and that has no class ({@code option} inside {@code <olla-select>}). Local names, without a pack's
     * prefix.
     */
    String[] on() default {};

    /** One short sentence for a story author. */
    String description() default "";

    // ─── the value ───────────────────────────────────────────────────────────────────────────────────────────────

    /** How the value is read. */
    AttributeType type() default AttributeType.TEXT;

    /** The allowed words of a {@link AttributeType#ONE_OF}; for other types, words allowed beside the normal values. */
    String[] values() default {};

    /** What separates the entries when the value is a list, e.g. {@code ","}; {@code ""}: one value. */
    String separator() default "";

    /**
     * Whether symbols and expressions in the value ({@code {name}}, {@code $(…)}) are filled in. Only where the server
     * has expressions on ({@code magid.expressions}): with them off, the value stays as written, as with
     * {@code false}.
     * <p>
     * {@code false}: the tag takes the value as written. Braces in it are no mistake and stay ({@code {fancy braces}}
     * in a text), except in a symbol's name, where a tag may drop them: {@code {gold}} names {@code gold}.
     * </p>
     */
    boolean evaluated() default true;

    /** What the tag does without the attribute, as a value one could write, e.g. {@code "player"}. */
    String defaultValue() default "";

    // ─── what it refers to ──────────────────────────────────────────────────────────────────────────────────────

    /** The kind of thing the value names: a constant of {@link StoryNames} or a pack's own word; {@code ""}: nothing. */
    String refersTo() default "";

    /**
     * For {@code name = "*"} or {@code "param-*"}: what the attribute's own name refers to, where {@link #refersTo()} is
     * about its value. {@code <call name="heal" amount="5"/>} has {@code nameRefersTo = StoryNames.PARAMETER,
     * scopedBy = "name"}: {@code amount} must be a parameter of the function {@code heal}.
     */
    String nameRefersTo() default "";

    /**
     * What the tag does with the thing named. Several where it depends on how the tag is written, as its description
     * says: {@code {DEFINES, READS}} on {@code <reference id>}, which defines the reference with a text and shows it
     * without one. Without {@link #refersTo()} it says nothing.
     */
    AttributeUse[] use() default {AttributeUse.READS};

    /**
     * The attribute that says where the name belongs: {@code scene} for a {@code choice}, {@code subject} for a
     * {@code memory}, {@code name} for a function's parameter. If that attribute is missing, its
     * {@link #defaultValue()} counts, else the current scene.
     */
    String scopedBy() default "";

    // ─── presence ────────────────────────────────────────────────────────────────────────────────────────────────

    /**
     * Whether the tag needs it. {@link AttributeRequired#YES} on the attributes of an {@link #exclusiveGroup()} means
     * that the tag needs one of them.
     */
    AttributeRequired required() default AttributeRequired.NO;

    /**
     * A label shared by attributes that exclude each other: {@code var}, {@code const}, {@code memory} and
     * {@code attribute} of {@code <declare>} all have {@code exclusiveGroup = "symbol"}, and the author writes one of
     * them. If they are {@link #required()}, exactly one must be there, else at most one. The label has no other meaning.
     */
    String exclusiveGroup() default "";

    // ─── Magid Markdown ──────────────────────────────────────────────────────────────────────────────────────────

    /** The attribute that gets a single value: {@code [jump=cave]}. At most one per tag. */
    boolean main() default false;

    /** The place among several values, from 0: {@code [show-choice=cave,torch]}; -1: only by name. */
    int mdPosition() default -1;

    /** Holds several {@link MagidAttribute}s; the compiler writes it. */
    @Documented
    @Target(ElementType.TYPE)
    @Retention(RetentionPolicy.RUNTIME)
    @interface List {
        MagidAttribute[] value();
    }
}
