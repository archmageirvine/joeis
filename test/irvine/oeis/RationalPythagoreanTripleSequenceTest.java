package irvine.oeis;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Tests rational triples against literal checks of the defining equation.
 * @author Gregory Morse
 */
public class RationalPythagoreanTripleSequenceTest extends TestCase {

  private void check(final int p, final int q, final boolean primitive) {
    final RationalPythagoreanTripleSequence seq = new RationalPythagoreanTripleSequence(0, p, q, primitive);
    for (long a = 1; a <= 12; ++a) {
      final List<String> expected = new ArrayList<>();
      final long k = Math.abs(4L * q * q - (long) p * p) * a * a;
      final long bound = (k + 1 + 2 * Math.abs(p) * a) / (4 * q);
      for (long b = a; b <= bound; ++b) {
        final long num = q * a * a + q * b * b + p * a * b;
        if (num > 0 && num % q == 0) {
          final long c = Functions.SQRT.l(num / q);
          if (c * c * q == num && (!primitive || Functions.GCD.l(a, b, c) == 1)) {
            expected.add(Arrays.toString(new long[] {a, b, c}));
          }
        }
      }
      final List<String> actual = new ArrayList<>();
      for (final Z[] triple : seq.triples(Z.valueOf(a))) {
        actual.add(Arrays.toString(triple));
      }
      assertEquals(expected, actual);
    }
  }

  public void testPositiveDiscriminant() {
    check(1, 1, false);
    check(-1, 1, true);
    check(3, 2, true);
    check(1, 8, false);
  }

  public void testNegativeDiscriminant() {
    check(-5, 2, false);
    check(-6, 1, true);
    check(4, 1, false);
    check(10, 1, true);
  }

  public void testNoSearchCutoff() {
    final RationalPythagoreanTripleSequence seq = new RationalPythagoreanTripleSequence(1, 1, 1, false);
    seq.skip(330);
    assertEquals(Z.valueOf(8533), seq.next());
  }
}
