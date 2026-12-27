package irvine.oeis.a051;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A051882 Call m strict-sense Egyptian if we can partition m = x_1+x_2+...+x_k into distinct positive integers x_i such that Sum_{i=1..k} 1/x_i = 1; sequence gives all numbers that are not strict-sense Egyptian.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A051882 extends FiniteSequence {

  // Count partitions with reciprocal sum num/den. Products of parts
  // with sum at most 91 fit in a long.
  private static int count(final int sum, final int least, final long num, final long den) {
    if (num == 0) {
      return sum == 0 ? 1 : 0;
    }
    int res = 0;
    for (int d = least; d <= sum; ++d) {
      if (num * d >= den) {
        res += count(sum - d, d + 1, num * d - den, den * d);
      }
    }
    return res;
  }

  /**
   * Construct the sequence.
   * @param multiplicity required number of representations (0 or 1)
   */
  protected A051882(final int multiplicity) {
    super(1, FINITE, new Z[0]);
    // Heino's doubling argument in A051909 gives at least two
    // representations for every sum greater than 91.
    for (int m = 1; m <= 91; ++m) {
      if (count(m, 1, 1, 1) == multiplicity) {
        add(Z.valueOf(m));
      }
    }
  }

  /** Construct the sequence. */
  public A051882() {
    this(0);
  }
}
