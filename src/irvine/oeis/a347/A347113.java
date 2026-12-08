package irvine.oeis.a347;

import java.util.BitSet;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A347113 a(1)=1; for n &gt; 1, a(n) is the smallest unused positive number k such that k != j and gcd(k,j) != 1, where j = a(n-1) + 1.
 * but unequal to that successor.
 * @author Gregory Morse
 */
public class A347113 extends Sequence1 {
  private static final int SMALL_BITS = 26;
  private final BitSet mUsedSmall = new BitSet();
  private final Set<Z> mUsed = new HashSet<>();
  private final Map<Z, Z> mCursor = new HashMap<>();
  private Z mPrevious = null;

  /**
   * Test whether a positive number has already occurred.
   * @param n number to test
   * @return true if it has occurred
   */
  public boolean contains(final Z n) {
    return n.bitLength() <= SMALL_BITS ? mUsedSmall.get(n.intValueExact()) : mUsed.contains(n);
  }

  private Z choose() {
    final Z j = mPrevious.add(1);
    Z least = null;
    for (final Z p : Jaguar.factor(j).toZArray()) {
      Z k = mCursor.getOrDefault(p, p);
      while (contains(k)) {
        k = k.add(p);
      }
      // Only used values may be skipped permanently: j changes at each step.
      mCursor.put(p, k);
      if (k.equals(j)) {
        do {
          k = k.add(p);
        } while (contains(k));
      }
      least = least == null ? k : least.min(k);
    }
    return least;
  }

  @Override
  public Z next() {
    mPrevious = mPrevious == null ? Z.ONE : choose();
    if (mPrevious.bitLength() <= SMALL_BITS) {
      mUsedSmall.set(mPrevious.intValueExact());
    } else {
      mUsed.add(mPrevious);
    }
    return mPrevious;
  }
}
