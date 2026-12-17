package irvine.oeis.a326;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import java.util.Arrays;

/**
 * A326842 Number of integer partitions of n whose parts all divide n and whose length also divides n.
 * @author Gregory Morse
 */
public class A326842 extends Sequence0 {

  private int mN = -1;

  @Override
  public Z next() {
    if (++mN == 0) {
      return Z.ONE;
    }
    final Z[][] ways = new Z[mN + 1][mN + 1];
    for (final Z[] row : ways) {
      Arrays.fill(row, Z.ZERO);
    }
    ways[0][0] = Z.ONE;
    for (int d = 1; d <= mN; ++d) {
      if (mN % d == 0) {
        for (int n = d; n <= mN; ++n) {
          for (int k = 1; k <= n - d + 1; ++k) {
            ways[n][k] = ways[n][k].add(ways[n - d][k - 1]);
          }
        }
      }
    }
    Z sum = Z.ZERO;
    for (int k = 1; k <= mN; ++k) {
      if (mN % k == 0) {
        sum = sum.add(ways[mN][k]);
      }
    }
    return sum;
  }
}
