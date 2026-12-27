package irvine.oeis.a028;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A028229 Call m Egyptian if we can partition m = x_1+x_2+...+x_k into positive integers x_i such that Sum_{i=1..k} 1/x_i = 1; sequence gives all non-Egyptian numbers.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A028229 extends FiniteSequence {

  private static boolean egyptian(final int sum, final int least, final long num, final long den) {
    if (num == 0) {
      return sum == 0;
    }
    for (int d = least; d <= sum; ++d) {
      if (num * d >= den && egyptian(sum - d, d, num * d - den, den * d)) {
        return true;
      }
    }
    return false;
  }

  /** Construct the sequence. */
  public A028229() {
    super(1, FINITE, new Z[0]);
    // If m works, double the parts and append 2 or (3,6), obtaining
    // 2m+2 and 2m+9. Checking the interval 24..55 starts induction.
    for (int m = 1; m < 56; ++m) {
      if (!egyptian(m, 1, 1, 1)) {
        add(Z.valueOf(m));
      }
    }
  }
}
