package irvine.oeis.a398;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A398043 Lexicographically earliest sequence of distinct nonnegative integers such that two consecutive terms have no nonzero digits together at the same position.
 * @author Gregory Morse
 */
public class A398043 extends Sequence0 {

  private final Set<Long> mUsed = new HashSet<>();
  private final Map<Integer, Long> mNext = new HashMap<>();
  private long mPrev = 0;

  private int mask(final long n) {
    return n == 0 ? 0 : (mask(n / 10) << 1) | (n % 10 == 0 ? 0 : 1);
  }

  // Insert zeros in the occupied positions, preserving numerical order.
  private long expand(final long n, final int mask) {
    if (mask == 0 || n == 0) {
      return n;
    }
    final boolean free = (mask & 1) == 0;
    return Math.addExact(Math.multiplyExact(10, expand(free ? n / 10 : n, mask >>> 1)), free ? n % 10 : 0);
  }

  @Override
  public Z next() {
    final int mask = mask(mPrev);
    long k = mNext.getOrDefault(mask, 0L);
    do {
      mPrev = expand(k++, mask);
    } while (!mUsed.add(mPrev));
    mNext.put(mask, k);
    return Z.valueOf(mPrev);
  }
}
