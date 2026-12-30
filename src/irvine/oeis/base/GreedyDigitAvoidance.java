package irvine.oeis.base;

import java.util.BitSet;
import java.util.HashSet;
import java.util.Set;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * Least unused positive integer avoiding a specified set of decimal digits.
 * @author Gregory Morse
 */
public abstract class GreedyDigitAvoidance extends Sequence1 {

  private final BitSet mSmall = new BitSet();
  private final Set<Z> mLarge = new HashSet<>();
  private final Z[] mPrevious = new Z[1024];
  private Z mOlder = Z.ZERO;
  private Z mLast = Z.ZERO;
  private int mN = 0;

  protected abstract int forbidden(int n, Z older, Z last);

  // The preceding choice for this mask already has only permitted digits.
  private Z advance(final Z previous, final int allowed) {
    Z t = previous == null ? Z.ZERO : previous;
    Z place = Z.ONE;
    Z tail = Z.ZERO;
    final int low = Integer.numberOfTrailingZeros(allowed);
    while (true) {
      final int higher = allowed & (-2 << t.mod(10));
      t = t.divide(10);
      if (higher != 0) {
        return t.multiply(10).add(Integer.numberOfTrailingZeros(higher)).multiply(place).add(tail);
      }
      tail = tail.add(place.multiply(low));
      place = place.multiply(10);
    }
  }

  @Override
  public Z next() {
    final int mask = forbidden(mN + 1, mOlder, mLast);
    if ((mask & 1022) == 1022) {
      return null;
    }
    Z t = mPrevious[mask];
    do {
      t = advance(t, 1023 ^ mask);
    } while (t.bitLength() < 27 ? mSmall.get(t.intValue()) : mLarge.contains(t));
    if (t.bitLength() < 27) {
      mSmall.set(t.intValue());
    } else {
      mLarge.add(t);
    }
    mPrevious[mask] = t;
    mOlder = mLast;
    mLast = t;
    ++mN;
    return t;
  }
}
