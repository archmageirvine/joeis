package irvine.oeis.a304;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A304212 Number of partitions of n^3 into exactly n^2 parts.
 * @author Gregory Morse
 */
public class A304212 extends Sequence0 {

  private int mN = -1;

  @Override
  public Z next() {
    if (++mN == 0) {
      return Z.ONE;
    }
    // Subtract 1 from each part, then exclude distinct parts above n^2
    // by inclusion-exclusion, removing a staircase from the excluded parts.
    final int bound = Math.multiplyExact(mN, mN);
    final int weight = Math.multiplyExact(bound, mN - 1);
    Z sum = Functions.PARTITIONS.z(weight);
    final Z[] p = new Z[Math.max(0, weight - bound)];
    for (int j = 0; j < p.length; ++j) {
      p[j] = Functions.PARTITIONS.z(j);
    }
    int r = weight;
    for (int k = 1; (r -= bound + k) >= 0; ++k) {
      for (int j = k; j <= r; ++j) {
        p[j] = p[j].add(p[j - k]);
      }
      sum = sum.signedAdd((k & 1) == 0, p[r]);
    }
    return sum;
  }
}
