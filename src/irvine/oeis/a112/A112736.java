package irvine.oeis.a112;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A112736 Numbers whose square is exclusionary.
 * @author Georg Fischer
 */
public class A112736 extends FiniteSequence {

  // Ten distinct digits leave no possible digit for the power.
  private void search(final int exponent, final long n, final int mask, final int left) {
    if (left == 0) {
      // Reject common digits in the last nine places before taking a large cube.
      final long suffix = exponent == 2 ? n * n : n * n % 1000000000 * n % 1000000000;
      if ((mask & Functions.SYNDROME.i(suffix)) == 0 && (exponent == 2 || (mask & Functions.SYNDROME.i(Z.valueOf(n).pow(3))) == 0)) {
        add(Z.valueOf(n));
      }
      return;
    }
    for (int d = n == 0 ? 1 : 0; d < 10; ++d) {
      if ((mask & (1 << d)) == 0) {
        search(exponent, 10 * n + d, mask | (1 << d), left - 1);
      }
    }
  }

  /**
   * Construct the sequence.
   * @param exponent power to test
   */
  protected A112736(final int exponent) {
    super(1, FINITE, new Z[0]);
    for (int length = 1; length <= 9; ++length) {
      search(exponent, 0, 0, length);
    }
  }

  /** Construct the sequence. */
  public A112736() {
    this(2);
  }
}
