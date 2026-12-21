package irvine.oeis.a331;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A331875 Number of enriched identity p-trees of weight n.
 * @author Gregory Morse
 */
public class A331875 extends Sequence1 {

  private int mN = 0;
  private Z[] mCounts = new Z[1];

  private void compute(final int limit) {
    mCounts = new Z[limit + 1];
    final Z[] forests = new Z[limit + 1];
    Arrays.fill(forests, Z.ZERO);
    forests[0] = Z.ONE;
    for (int k = 1; k <= limit; ++k) {
      mCounts[k] = forests[k].add(1);
      // Select an ordered list of distinct trees of weight k.
      for (int j = limit - k; j >= 0; --j) {
        Z ways = forests[j];
        for (int r = 1; j + r * k <= limit; ++r) {
          ways = ways.multiply(mCounts[k].subtract(r - 1));
          if (ways.isZero()) {
            break;
          }
          forests[j + r * k] = forests[j + r * k].add(ways);
        }
      }
    }
  }

  @Override
  public Z next() {
    if (++mN >= mCounts.length) {
      compute(2 * mN);
    }
    return mCounts[mN];
  }
}
