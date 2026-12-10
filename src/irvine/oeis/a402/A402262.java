package irvine.oeis.a402;

import irvine.math.function.Functions;
import irvine.oeis.FilterNumberSequence;

/**
 * A402262 Integers whose binary expansions, when prefixed by 0, have nondecreasing lengths of maximal alternating-bit runs.
 * @author Sean A. Irvine
 */
public class A402262 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A402262() {
    super(1, 0, n -> {
      final int m = Functions.DIGIT_LENGTH.i(2, n) + 1;
      final long g = n ^ (n >>> 1);
      int prevRunLen = 0;
      int r = 1;
      for (int k = m - 2; k >= 0; --k) {
        if (((g >>> k) & 1) == 1) {
          ++r;
        } else {
          if (r < prevRunLen) {
            return false;
          }
          prevRunLen = r;
          r = 1;
        }
      }
      return r >= prevRunLen;
    });
  }
}
