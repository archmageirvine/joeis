package irvine.oeis;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Literal checks for the quarter-coefficient triple projections.
 * @author Gregory Morse
 */
public class RationalQuarterTripleTest extends TestCase {

  public void testQuarterCoefficient() {
    for (final boolean primitive : new boolean[] {false, true}) {
      final RationalPythagoreanTripleSequence seq = new RationalPythagoreanTripleSequence(0, 1, 4, primitive);
      for (long a = 1; a <= 16; ++a) {
        final List<String> expected = new ArrayList<>();
        for (long b = a, maxB = (63 * a * a + 1 + 2 * a) / 16; b <= maxB; ++b) {
          final long numerator = 4 * (a * a + b * b) + a * b;
          final long c = Functions.SQRT.l(numerator / 4);
          if (4 * c * c == numerator && (!primitive || Functions.GCD.l(a, b, c) == 1)) {
            expected.add(Arrays.toString(new long[] {a, b, c}));
          }
        }
        final List<String> actual = new ArrayList<>();
        for (final Z[] t : seq.triples(Z.valueOf(a))) {
          actual.add(Arrays.toString(t));
        }
        assertEquals(expected, actual);
      }
    }
  }
}
