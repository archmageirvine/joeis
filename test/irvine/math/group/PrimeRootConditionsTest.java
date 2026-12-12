package irvine.math.group;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Tests for bounded primitive-root forms and modular recurrences.
 * @author Gregory Morse
 */
public class PrimeRootConditionsTest extends TestCase {

  private static boolean root(final int g, final int p) {
    if (g <= 0 || g >= p) {
      return false;
    }
    int a = g;
    int k = 1;
    while (a != 1) {
      a = a * g % p;
      ++k;
    }
    return k == p - 1;
  }

  public void testFormsAndRuns() {
    for (final int p : new int[] {2, 3, 5, 7, 11, 13, 17, 19, 23, 29}) {
      final PrimeRootConditions conditions = new PrimeRootConditions(p);
      int forms = 0;
      int triples = 0;
      int run = 0;
      int maximum = 0;
      for (int g = 1; g < p; ++g) {
        if (root(g, p)) {
          if (Z.valueOf(g - 1).isSquare()) {
            ++forms;
          }
          if (root(g - 1, p) && root(g + 1, p)) {
            ++triples;
          }
          maximum = Math.max(maximum, ++run);
        } else {
          run = 0;
        }
      }
      assertEquals(forms, conditions.form(PrimeRootConditions.Form.SQUARE_PLUS_ONE, false));
      assertEquals(triples, conditions.triples());
      assertEquals(maximum, conditions.longestRun());
    }
  }

  public void testExactIntegerRecurrences() {
    for (final int p : new int[] {2, 3, 5, 7, 11, 13, 17, 19, 23, 29}) {
      final PrimeRootConditions conditions = new PrimeRootConditions(p);
      int powers = 0;
      int cat = 0;
      int fact = 0;
      int bell = 0;
      for (int g = 1; g < p; ++g) {
        if (root(g, p) && root((int) Z.TWO.pow(g).subtract(1).mod(p), p)
          && root((int) Functions.FACTORIAL.z(g - 1).mod(p), p)) {
          ++powers;
        }
        if (2 * g < p && Z.valueOf(g).isProbablePrime()) {
          if (root((int) Functions.CATALAN.z(g).mod(p), p)) {
            ++cat;
          }
          if (root((int) Functions.FACTORIAL.z(g).mod(p), p)) {
            ++fact;
          }
          if (root((int) Functions.BELL.z(g).mod(p), p)) {
            ++bell;
          }
        }
      }
      assertEquals(powers, conditions.powerConditions(false, true, true));
      assertEquals(cat, conditions.arguments(PrimeRootConditions.PrimeArgument.CATALAN, true, false, false));
      assertEquals(fact, conditions.arguments(PrimeRootConditions.PrimeArgument.FACTORIAL, true, false, false));
      assertEquals(bell, conditions.arguments(PrimeRootConditions.PrimeArgument.BELL, true, false, false));
    }
  }
}
