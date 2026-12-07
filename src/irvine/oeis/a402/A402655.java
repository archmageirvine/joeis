package irvine.oeis.a402;

import java.util.HashSet;
import java.util.Set;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A402655 Numbers that have two distinct unordered factorizations into factors &gt; 1 with the same number of factors, the same sum and the same sum of squares.
 * @author Sean A. Irvine
 */
public class A402655 extends Sequence1 {

  private int mN = 0;

  private static final class Key {
    private final int mLength;
    private final int mSum;
    private final long mSumSquares;

    private Key(final int length, final int sum, final long sumSquares) {
      mLength = length;
      mSum = sum;
      mSumSquares = sumSquares;
    }

    @Override
    public int hashCode() {
      int h = 31 * mLength + mSum;
      h = 31 * h + Long.hashCode(mSumSquares);
      return h;
    }

    @Override
    public boolean equals(final Object obj) {
      if (!(obj instanceof Key)) {
        return false;
      }
      final Key other = (Key) obj;
      return mLength == other.mLength && mSum == other.mSum && mSumSquares == other.mSumSquares;
    }
  }

  private boolean search(final int n, final int min, final int length, final int sum, final long sumSquares, final Set<Key> seen) {
    if (n == 1) {
      return !seen.add(new Key(length, sum, sumSquares));
    }
    for (int d = min; (long) d * d <= n; ++d) {
      if (n % d == 0) {
        if (search(n / d, d, length + 1, sum + d,
          sumSquares + (long) d * d, seen)) {
          return true;
        }
      }
    }
    return n >= min && !seen.add(new Key(length + 1, sum + n, sumSquares + (long) n * n));
  }

  private boolean is(final int n) {
    return search(n, 2, 0, 0, 0L, new HashSet<>());
  }

  @Override
  public Z next() {
    while (true) {
      ++mN;
      if (is(mN)) {
        return Z.valueOf(mN);
      }
    }
  }
}
