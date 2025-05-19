import org.junit.jupiter.api.Test;
import tp8.StringUtility;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertFalse;

public class StringUtilityTests {

    public static final long MAX_NUMBER_CASES = 500;

    public static final String SEED = "Lorem ipsum <malicious code/> dolor sit amet.";

    static boolean containsXmlTag(String outputString) {
        // écrivez votre propriété à vérifier ici
        throw new RuntimeException("not implemented");
    }
    
    @Test
    void testContainsXmlTag() {
        // écrivez des tests pour valider votre propriété à vérifier
        throw new RuntimeException("not implemented");
    }

    static String mutation(String string) {
        // écrivez votre fonction de mutation ici
        return string;
        //throw new RuntimeException("not implemented");
    }

    /**
     * Ce test vérifie que la chaîne de caractères retournée par la méthode StringUtility.stripXmlTags satisfait la
     * condition de la méthode oracle.
     * Le test est répété sur les entrées fournies par la méthode fuzzer, jusqu'à ce qu'une entrée incorrecte ait été
     * trouvée, ou bien jusqu'à ce que MAX_NUMBER_CASES entrées aient été testées.
     */
    @Test
    void fuzzingOracle() {
        fuzzer().limit(MAX_NUMBER_CASES).forEach(
                (s) -> assertFalse(containsXmlTag(StringUtility.stripXmlTags(s)), "bad input = " + s)
        );
    }

    /**
     * Une structure représentant une suite infinie de chaînes de caractères, générée de la façon suivante :
     * - le premier élément est la chaîne de caractères SEED
     * - chaque autre élément est obtenue en appliquant la fonction mutation à l'élément qui le précède.
     *
     * @return une suite infinie de chaînes de caractères
     */
    static Stream<String> fuzzer() {
        return Stream.iterate(SEED, StringUtilityTests::mutation);
    }
}
