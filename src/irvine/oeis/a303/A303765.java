package irvine.oeis.a303;

import java.util.HashSet;
import java.util.Set;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A303765 Permutation of nonnegative integers: a(n) = A048675(A303761(n)); see comments for an equivalent alternative description.
 * @author Gregory Morse
 */
public class A303765 extends Sequence0 {

  private final Set<Z> mSeen = new HashSet<>();
  private Z mLast = Z.ZERO;
  private Z mBest;
  private Z mLeast;

  // A submask is a divisor. Compare products, not the numerical masks.
  private void search(final int start, final Z mask, final Z product) {
    if (!mSeen.contains(mask)) {
      mBest = mask;
      mLeast = product;
      return;
    }
    for (int k = start; k < mLast.bitLength(); ++k) {
      if (mLast.testBit(k)) {
        final Z d = product.multiply(Functions.PRIME.l(k + 1));
        if (mLeast != null && d.compareTo(mLeast) >= 0) {
          break;
        }
        search(k + 1, mask.setBit(k), d);
      }
    }
  }

  @Override
  public Z next() {
    mLeast = null;
    search(0, Z.ZERO, Z.ONE);
    if (mLeast != null) {
      mLast = mBest;
    } else {
      do {
        // Fill the lowest vacant bit.
        mLast = mLast.or(mLast.add(1));
      } while (mSeen.contains(mLast));
    }
    mSeen.add(mLast);
    return mLast;
  }
}
