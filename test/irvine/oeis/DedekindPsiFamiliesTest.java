package irvine.oeis;

import irvine.factor.util.DedekindPsiPreimage;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.a347.A347386;
import irvine.oeis.a347.A347387;
import junit.framework.TestCase;

/**
 * Check completeness of psi inversion and exact terminal iterates.
 * @author Gregory Morse
 */
public class DedekindPsiFamiliesTest extends TestCase {

  public void testInverse() {
    final int[] count = new int[501];
    final int[] least = new int[501];
    for (int n = 1; n < count.length; ++n) {
      final int psi = Functions.DEDEKIND_PSI.i(n);
      if (psi < count.length && ++count[psi] == 1) {
        least[psi] = n;
      }
    }
    for (int m = 1; m < count.length; ++m) {
      final Z target = Z.valueOf(m);
      assertEquals(Z.valueOf(count[m]), DedekindPsiPreimage.count(target));
      assertEquals(Z.valueOf(count[m] == 0 ? -1 : least[m]), DedekindPsiPreimage.least(target));
      assertEquals(count[m] != 0, DedekindPsiPreimage.exists(target));
    }
  }

  public void testOddPartIteration() {
    final DirectSequence lengths = new A347386();
    final DirectSequence terminal = new A347387();
    for (long n = 1; n <= 200; ++n) {
      long steps = 0;
      long k = n;
      while ((k & (k - 1)) != 0) {
        while ((k & 1) == 0) {
          k /= 2;
        }
        k = Functions.DEDEKIND_PSI.z(k).longValueExact();
        ++steps;
      }
      assertEquals(Z.valueOf(steps), lengths.a(n));
      assertEquals(Z.valueOf(Long.numberOfTrailingZeros(k)), terminal.a(n));
    }
  }
}
