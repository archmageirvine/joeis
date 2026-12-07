package irvine.oeis.a402;

import java.util.HashSet;
import java.util.Set;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A402653 Numbers that have two different factorizations into the same number of factors &gt; 1 with the same sum.
 * @author Sean A. Irvine
 */
public class A402653 extends Sequence1 {

  private int mN = 0;

  private static final class Key {
    private final int mLength;
    private final int mSum;

    private Key(final int length, final int sum) {
      mLength = length;
      mSum = sum;
    }

    @Override
    public int hashCode() {
      return 31 * mLength + mSum;
    }

    @Override
    public boolean equals(final Object obj) {
      if (!(obj instanceof Key)) {
        return false;
      }
      final Key other = (Key) obj;
      return mLength == other.mLength && mSum == other.mSum;
    }
  }

  private boolean search(final int n, final int min, final int length, final int sum, final Set<Key> seen) {
    if (n == 1) {
      return !seen.add(new Key(length, sum));
    }
    for (int d = min; (long) d * d <= n; ++d) {
      if (n % d == 0) {
        if (search(n / d, d, length + 1, sum + d, seen)) {
          return true;
        }
      }
    }
    return n >= min && !seen.add(new Key(length + 1, sum + n));
  }

  private boolean is(final int n) {
    return search(n, 2, 0, 0, new HashSet<>());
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
