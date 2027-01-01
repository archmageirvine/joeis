package irvine.oeis.a351;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A351740 Total number of parts in all partitions of n into parts of size 1, 5, 10 or 25.
 * @author Gregory Morse
 */
public class A351740 extends Sequence0 {

  private static final int[] COINS = {1, 5, 10, 25};
  private final List<Z[]> mWays = new ArrayList<>();
  private final List<Z[]> mParts = new ArrayList<>();

  @Override
  public Z next() {
    final int n = mWays.size();
    final Z[] ways = new Z[COINS.length];
    final Z[] parts = new Z[COINS.length];
    Z count = n == 0 ? Z.ONE : Z.ZERO;
    Z total = Z.ZERO;
    for (int k = 0; k < COINS.length; ++k) {
      final int j = n - COINS[k];
      if (j >= 0) {
        count = count.add(mWays.get(j)[k]);
        total = total.add(mParts.get(j)[k]).add(mWays.get(j)[k]);
      }
      ways[k] = count;
      parts[k] = total;
    }
    mWays.add(ways);
    mParts.add(parts);
    return total;
  }
}
