package irvine.oeis.a118;

import irvine.math.z.Z;
import irvine.oeis.memory.MemoryFunction2Sequence;

/**
 * A118462 Decimal equivalent of binary encoding of partitions into distinct parts.
 * @author Gregory Morse
 */
public class A118462 extends MemoryFunction2Sequence<Integer, Z> {

  private int mN = 0;
  private Z mRank = Z.ZERO;

  // Number of partitions of n into distinct parts of size at most k.
  @Override
  protected Z compute(final Integer n, final Integer k) {
    if (n == 0) {
      return Z.ONE;
    }
    if (k == 0 || (long) k * (k + 1) / 2 < n) {
      return Z.ZERO;
    }
    if (k > n) {
      return get(n, n);
    }
    return get(n, k - 1).add(get(n - k, k - 1));
  }

  protected Z nextPartition(final boolean reverse) {
    if (mRank.equals(get(mN, mN))) {
      ++mN;
      mRank = Z.ZERO;
    }
    Z rank = reverse ? get(mN, mN).subtract(mRank).subtract(1) : mRank;
    mRank = mRank.add(1);
    Z mask = Z.ZERO;
    int sum = mN;
    for (int k = mN; sum > 0; --k) {
      final Z count = get(sum, k - 1);
      if (rank.compareTo(count) >= 0) {
        rank = rank.subtract(count);
        mask = mask.setBit(k - 1);
        sum -= k;
      }
    }
    return mask;
  }

  @Override
  public Z next() {
    return nextPartition(false);
  }
}
