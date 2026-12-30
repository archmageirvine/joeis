package irvine.oeis.a136;

import irvine.math.z.Z;
import irvine.oeis.BoundedPartSizePartitions;
import irvine.oeis.DirectSequence;
import irvine.oeis.Sequence1;

/**
 * A136460 Number of partitions of n into parts which are not digits of n in decimal representation.
 * @author Gregory Morse
 */
public class A136460 extends Sequence1 {

  private final DirectSequence mPartitions = DirectSequence.create(new BoundedPartSizePartitions(0, n -> 9, k -> true, true));
  private int mN = 0;

  private Z count(final int n, final int digits) {
    if (digits == 0) {
      return mPartitions.a(n);
    }
    // Exclude the next digit d by multiplying the series by 1 - x^d.
    final int d = Integer.numberOfTrailingZeros(digits);
    final int rest = digits & (digits - 1);
    return count(n, rest).subtract(count(n - d, rest));
  }

  @Override
  public Z next() {
    int digits = 0;
    for (int k = ++mN; k > 0; k /= 10) {
      digits |= 1 << (k % 10);
    }
    return count(mN, digits & ~1);
  }
}
