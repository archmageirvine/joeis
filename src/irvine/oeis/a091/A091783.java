package irvine.oeis.a091;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A091783 Numbers with digits in nondecreasing order such that sum of the reciprocals of the digits is 1.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A091783 extends FiniteSequence {

  private void search(final int n, final int lo, final int left, final int sum, final boolean unit) {
    if (left == 0) {
      if (unit ? 2520 % sum == 0 : sum == 2520) {
        add(Z.valueOf(n));
      }
      return;
    }
    for (int d = lo; d <= 9; ++d) {
      if (sum + 2520 / d <= 2520) {
        search(10 * n + d, d, left - 1, sum + 2520 / d, unit);
      }
    }
  }

  protected A091783(final boolean unit) {
    super(1, FINITE, new Z[0]);
    // 2520 is the lcm of 1 through 9. Each summand is at least 1/9.
    for (int len = 1; len <= 9; ++len) {
      search(0, 1, len, 0, unit);
    }
  }

  /** Construct the sequence. */
  public A091783() {
    this(false);
  }
}
