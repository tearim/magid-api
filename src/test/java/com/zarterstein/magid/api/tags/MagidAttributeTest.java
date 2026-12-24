package com.zarterstein.magid.api.tags;

import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

/**
 * {@link MagidAttribute}: repeated on a tag, it is there at run time, and what an attribute leaves out is what its
 * Javadoc says.
 *
 * @author Mark-Marion Gondelman (Orchestration)
 * @author Code: Claude Code (human-supervised agentic implementation)
 */
class MagidAttributeTest {

    @MagidXmlTag(target = "show-choice, showchoice")
    @MagidAttribute(name = "scene", mdPosition = 0, refersTo = StoryNames.SCENE, evaluated = false)
    @MagidAttribute(name = "choice", mdPosition = 1, main = true, required = AttributeRequired.YES,
                    refersTo = StoryNames.CHOICE, scopedBy = "scene", evaluated = false)
    static class ShowChoice {}

    @MagidXmlTag(target = "stop")
    @MagidAttribute(name = "for")
    static class Stop {}

    @MagidXmlTag(target = "pause")
    static class Pause {}

    @MagidXmlTag(target = "reference")
    @MagidAttribute(name = "id", refersTo = StoryNames.REFERENCE, use = {AttributeUse.DEFINES, AttributeUse.READS})
    @MagidAttribute(name = "category", refersTo = StoryNames.REFERENCE, use = AttributeUse.WRITES)
    static class Reference {}

    @Nested
    class AtRunTime {

        @Test
        void repeatedAttributesAreAllReadInTheOrderWritten() {
            MagidAttribute[] attributes = ShowChoice.class.getAnnotationsByType(MagidAttribute.class);

            assertEquals(2, attributes.length);
            assertEquals("scene", attributes[0].name());
            assertEquals("choice", attributes[1].name());
        }

        @Test
        void repeatedAttributesAreHeldByTheContainer() {
            MagidAttribute.List list = ShowChoice.class.getAnnotation(MagidAttribute.List.class);

            assertNotNull(list);
            assertEquals(2, list.value().length);
            assertNull(ShowChoice.class.getAnnotation(MagidAttribute.class), "two attributes are only in the container");
        }

        @Test
        void aSingleAttributeIsReadByTypeToo() {
            MagidAttribute[] attributes = Stop.class.getAnnotationsByType(MagidAttribute.class);

            assertEquals(1, attributes.length);
            assertEquals("for", attributes[0].name());
            assertNull(Stop.class.getAnnotation(MagidAttribute.List.class), "a single attribute has no container");
        }

        @Test
        void aTagWithoutAttributesHasNone() {
            assertEquals(0, Pause.class.getAnnotationsByType(MagidAttribute.class).length);
        }

        @Test
        void theValuesWrittenAreRead() {
            MagidAttribute choice = ShowChoice.class.getAnnotationsByType(MagidAttribute.class)[1];

            assertEquals(1, choice.mdPosition());
            assertTrue(choice.main());
            assertEquals(AttributeRequired.YES, choice.required());
            assertEquals(StoryNames.CHOICE, choice.refersTo());
            assertEquals("scene", choice.scopedBy());
            assertFalse(choice.evaluated());
        }

        @Test
        void severalUsesAreReadInTheOrderWritten() {
            MagidAttribute id = Reference.class.getAnnotationsByType(MagidAttribute.class)[0];

            assertArrayEquals(new AttributeUse[]{AttributeUse.DEFINES, AttributeUse.READS}, id.use());
        }

        @Test
        void aSingleUseIsAnArrayOfOne() {
            MagidAttribute category = Reference.class.getAnnotationsByType(MagidAttribute.class)[1];

            assertArrayEquals(new AttributeUse[]{AttributeUse.WRITES}, category.use());
        }

        @Test
        void bothAnnotationsAreDocumented() {
            assertTrue(MagidAttribute.class.isAnnotationPresent(java.lang.annotation.Documented.class));
            assertTrue(MagidAttribute.List.class.isAnnotationPresent(java.lang.annotation.Documented.class));
        }
    }

    @Nested
    class Defaults {

        private final MagidAttribute bare = Stop.class.getAnnotationsByType(MagidAttribute.class)[0];

        @Test
        void noAliases() {
            assertEquals(0, bare.aliases().length);
        }

        @Test
        void onEveryNameOfTheClass() {
            assertEquals(0, bare.on().length);
        }

        @Test
        void noDescription() {
            assertEquals("", bare.description());
        }

        @Test
        void readAsText() {
            assertEquals(AttributeType.TEXT, bare.type());
        }

        @Test
        void noValues() {
            assertEquals(0, bare.values().length);
        }

        @Test
        void oneValueNotAList() {
            assertEquals("", bare.separator());
        }

        @Test
        void evaluated() {
            assertTrue(bare.evaluated());
        }

        @Test
        void noDefaultValue() {
            assertEquals("", bare.defaultValue());
        }

        @Test
        void refersToNothing() {
            assertEquals("", bare.refersTo());
            assertEquals("", bare.nameRefersTo());
        }

        @Test
        void reads() {
            assertArrayEquals(new AttributeUse[]{AttributeUse.READS}, bare.use());
        }

        @Test
        void notScoped() {
            assertEquals("", bare.scopedBy());
        }

        @Test
        void notRequired() {
            assertEquals(AttributeRequired.NO, bare.required());
        }

        @Test
        void inNoExclusiveGroup() {
            assertEquals("", bare.exclusiveGroup());
        }

        @Test
        void notMain() {
            assertFalse(bare.main());
        }

        @Test
        void onlyByName() {
            assertEquals(-1, bare.mdPosition());
        }
    }

    @Nested
    class Names {

        @Test
        void theKindsOfNameAreDistinct() {
            String[] kinds = {StoryNames.SCENE, StoryNames.ENDING, StoryNames.CHOICE, StoryNames.ACTION,
                    StoryNames.FRAGMENT, StoryNames.FUNCTION, StoryNames.PARAMETER, StoryNames.ACTOR, StoryNames.SYMBOL,
                    StoryNames.VARIABLE, StoryNames.CONSTANT, StoryNames.MEMORY, StoryNames.ACTOR_ATTRIBUTE,
                    StoryNames.CSS_CLASS, StoryNames.REFERENCE, StoryNames.SETTING};

            assertEquals(kinds.length, Arrays.stream(kinds).distinct().count());
        }

        @Test
        void theEnumsHaveTheirDefaultsFirst() {
            assertEquals(AttributeRequired.NO, AttributeRequired.values()[0]);
            assertEquals(AttributeType.TEXT, AttributeType.values()[0]);
            assertEquals(AttributeUse.READS, AttributeUse.values()[0]);
        }
    }
}
