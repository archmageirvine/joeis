package irvine.oeis.a114;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A114102 Number of partitions of n such that all parts of a partition have the same digital root.
 * @author Gregory Morse
 */
public class A114102 extends Sequence1 {

  private int mN = 0;

  @Override
  public Z next() {
    ++mN;
    Z sum = Z.ZERO;
    for (int d = 1; d <= 9; ++d) {
      final Z[] counts = new Z[mN + 1];
      java.util.Arrays.fill(counts, Z.ZERO);
      counts[0] = Z.ONE;
      for (int k = d; k <= mN; k += 9) {
        for (int j = k; j <= mN; ++j) {
          counts[j] = counts[j].add(counts[j - k]);
        }
      }
      sum = sum.add(counts[mN]);
    }
    return sum;
  }
}
