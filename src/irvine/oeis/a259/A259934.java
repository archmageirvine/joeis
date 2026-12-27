package irvine.oeis.a259;

import java.util.Arrays;
import java.util.BitSet;

import irvine.factor.util.SegmentedMultiplicativeSieve;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A259934 Infinite sequence starting with a(0)=0 such that A049820(a(k)) = a(k-1) for all k&gt;=1, where A049820(n) = n - (number of divisors of n).
 * @author Gregory Morse
 */
public class A259934 extends Sequence0 {

  private static final int SIZE = 1 << 16;
  private final SegmentedMultiplicativeSieve mSieve = new SegmentedMultiplicativeSieve(SIZE, (p, e) -> e + 1);
  private int[] mParent = new int[1];
  private int[] mTrunk = new int[1];
  private int mN;

  private void extend() {
    final int old = mParent.length - 1;
    final int limit = old == 0 ? SIZE : Math.multiplyExact(old, 2);
    mParent = Arrays.copyOf(mParent, limit + 1);
    for (int start = old + 1; start <= limit; start += SIZE) {
      mSieve.sieve(start, 1);
      for (int i = 0; i < SIZE; ++i) {
        mParent[start + i] = start + i - (int) mSieve.value(i);
      }
    }
    // Every infinite path crosses this interval since x - tau(x) >= x - 2 sqrt(x).
    // Merge the paths backwards; only their common ancestors are certified.
    final BitSet live = new BitSet();
    final int first = limit - (int) Math.sqrt(4L * limit);
    live.set(first, limit + 1);
    int count = limit + 1 - first;
    int x = limit;
    while (count > 1) {
      final int parent = mParent[x];
      if (live.get(parent)) {
        --count;
      }
      live.set(parent);
      x = live.previousSetBit(x - 1);
    }
    int length = 1;
    for (int k = x; k != 0; k = mParent[k]) {
      ++length;
    }
    mTrunk = new int[length];
    while (length > 0) {
      mTrunk[--length] = x;
      x = mParent[x];
    }
  }

  @Override
  public Z next() {
    while (mN >= mTrunk.length) {
      extend();
    }
    return Z.valueOf(mTrunk[mN++]);
  }
}
