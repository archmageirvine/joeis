package irvine.oeis.a243;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.oeis.base.DigitSetRows;

/**
 * A243909 Least number k &gt; 0 such that 2^k contains exactly n different digits.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A243909 extends FiniteSequence {

  protected A243909(final int base) {
    super(1, FINITE, new Z[0]);
    final long[] first = new long[10];
    Z power = Z.ONE;
    int missing = first.length;
    for (long k = 1; missing != 0; ++k) {
      power = power.multiply(base);
      final int count = Integer.bitCount(DigitSetRows.mask(power));
      if (first[count - 1] == 0) {
        first[count - 1] = k;
        --missing;
      }
    }
    for (final long k : first) {
      add(Z.valueOf(k));
    }
  }

  /** Construct the sequence. */
  public A243909() {
    this(2);
  }
}
