package irvine.oeis.a326;

import java.util.BitSet;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A326106 Lexicographically earliest sequence of distinct terms such that a(n) is not divisible by any digit of a(n+1).
 * @author Gregory Morse
 */
public class A326106 extends Sequence1 {

  private final int mCount;
  private final BitSet mUsed = new BitSet();
  private final int[] mNext = new int[1 << 10];
  private int mPrev = 0;

  protected A326106(final int count) {
    mCount = count;
  }

  // Skip the entire suffix when no choice of its digits can attain the count.
  private int advance(final int k, final int mask) {
    int need = mCount;
    int place = 1;
    int left = 0;
    while (place <= k / 10) {
      place *= 10;
      ++left;
    }
    for (int p = place; p > 0; p /= 10, --left) {
      if ((mask & (1 << (k / p % 10))) != 0) {
        --need;
      }
      if (need < 0 || need > left) {
        return Math.addExact(k - k % p, p);
      }
    }
    return k;
  }

  @Override
  public Z next() {
    if (mPrev == 0) {
      mUsed.set(1);
      mPrev = 1;
      return Z.ONE;
    }
    int mask = 0;
    for (int d = 1; d <= 9; ++d) {
      if (mPrev % d == 0) {
        mask |= 1 << d;
      }
    }
    if (mCount == 0 && Integer.bitCount(mask) == 9) {
      return null;
    }
    // Equal masks have identical admissible terms, so resume at the previous frontier.
    int k = mUsed.nextClearBit(Math.max(2, mNext[mask]));
    for (int t = advance(k, mask); t != k; t = advance(k, mask)) {
      k = mUsed.nextClearBit(t);
    }
    mNext[mask] = k;
    mUsed.set(k);
    mPrev = k;
    return Z.valueOf(k);
  }

  /** Construct the sequence. */
  public A326106() {
    this(0);
  }
}
