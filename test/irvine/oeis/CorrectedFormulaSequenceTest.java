package irvine.oeis;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.a320.A320998;
import irvine.oeis.a376.A376505;
import junit.framework.TestCase;

/**
 * Tests for direct implementations of corrected OEIS formulas.
 * @author Gregory Morse
 */
public class CorrectedFormulaSequenceTest extends TestCase {

  public void testPseudoSquareConvexPolyominoes() {
    final Sequence seq = new A320998();
    for (int n = 6; n <= 24; ++n) {
      long total = 0;
      for (int k = 0; k <= n - 6; ++k) {
        total += (k + 1) * (n - 5 - k) * (2L << k);
      }
      for (int d = 2; 3 * d <= n; ++d) {
        for (int q = 3; d * q <= n; ++q) {
          if (d * q == n) {
            total -= (d - 1) * (q - 2);
          }
        }
      }
      assertEquals(Z.valueOf(total), seq.next());
    }
  }

  public void testNonsquarefreeWithSeveralPrimeFactors() {
    final Sequence seq = new A376505();
    for (long n = 1; n <= 100; ++n) {
      long total = 0;
      for (long k = 2; k <= n; ++k) {
        if (n % Functions.RAD.l(k) == 0 && Functions.OMEGA.i(k) > 1 && Functions.MOBIUS.i(k) == 0) {
          ++total;
        }
      }
      assertEquals(Z.valueOf(total), seq.next());
    }
  }
}
