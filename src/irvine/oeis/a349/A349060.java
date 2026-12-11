package irvine.oeis.a349;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A349060 Number of integer partitions of n that are constant or whose part multiplicities, except possibly the first and last, are all even.
 * @author Gregory Morse
 */
public class A349060 extends Sequence0 {
  private Z[] mCounts = {Z.ONE};
  private int mN = -1;

  private static Z[] count(final int n) {
    final Z[] total = new Z[n + 1];
    final Z[] active = new Z[n + 1];
    final Z[] extra = new Z[n + 1];
    Arrays.fill(total, Z.ZERO);
    Arrays.fill(active, Z.ZERO);
    total[0] = Z.ONE;
    for (int j = 1; j <= n; ++j) {
      // Close an existing partition with any positive multiplicity of j.
      for (int r = j; r <= n; ++r) {
        extra[r] = r - j < j ? active[r - j] : active[r - j].add(extra[r - j]);
        total[r] = total[r].add(extra[r]);
      }
      // If j is an interior part instead, its multiplicity is even.
      for (int r = 2 * j; r <= n; ++r) {
        active[r] = active[r].add(active[r - 2 * j]);
      }
      for (int r = j; r <= n; r += j) {
        // A constant partition can finish now or be the first part later.
        total[r] = total[r].add(1);
        active[r] = active[r].add(1);
      }
    }
    return total;
  }

  @Override
  public Z next() {
    if (++mN >= mCounts.length) {
      mCounts = count(mN + mN / 2 + 8);
    }
    return mCounts[mN];
  }
}
