package irvine.oeis.a337;

import irvine.math.function.Functions;
import irvine.oeis.FilterNumberSequence;

/**
 * A337139 Indices m of repunits R_m that are not Colombian (or self) numbers.
 * @author Gregory Morse
 */
public class A337139 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A337139() {
    super(1, m -> {
      // Only the suffix containing 9m can be affected by subtracting a digit sum.
      long suffix = 1;
      long length = 1;
      while (length < m && suffix < 9 * m) {
        suffix = 10 * suffix + 1;
        ++length;
      }
      for (long d = m - length; d <= m + 8 * length && d <= suffix; ++d) {
        if (d == m - length + Functions.DIGIT_SUM.l(suffix - d)) {
          return true;
        }
      }
      return false;
    });
  }
}
