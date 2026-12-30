package irvine.oeis.transform;

import java.util.TreeSet;
import java.util.function.BiPredicate;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * Search for small values of the primorial base exponential E(n).
 * @author Gregory Morse
 */
public class SmallPrimorialExpansion extends Sequence1 {

  private final boolean mReduced;
  private final BiPredicate<Z, Z> mAccept;
  private final TreeSet<Z> mPending = new TreeSet<>();
  private Z mLower = Z.TWO;
  private Z mUpper;
  private Z mLimit;

  /**
   * Search n &gt; 1 with E(n) or E(n)/gcd(n,E(n)) at most n log_2(n).
   * @param reduced allow cancellation by the gcd
   * @param accept test on n and E(n), including the exact inequality
   */
  protected SmallPrimorialExpansion(final boolean reduced, final BiPredicate<Z, Z> accept) {
    mReduced = reduced;
    mAccept = accept;
  }

  private void search(final int index, final Z place, final Z prefix, final Z expansion, final Z bound) {
    if (place.compareTo(mUpper) >= 0) {
      if (prefix.compareTo(mLower) >= 0 && mAccept.test(prefix, expansion)) {
        mPending.add(prefix);
      }
      return;
    }
    final int p = Functions.PRIME.i(index);
    final Z next = place.multiply(p);
    Z n = prefix;
    Z value = expansion;
    Z product = bound;
    for (int digit = 0; digit < p && n.compareTo(mUpper) < 0; ++digit) {
      // Higher places are multiples of p. If p does not divide n, none
      // of this digit's p-factors can cancel from E(n)/gcd(n,E(n)).
      final Z min = mReduced && n.mod(p) == 0 ? bound : product;
      if (min.compareTo(mLimit) <= 0) {
        search(index + 1, next, n, value, min);
      } else if (!mReduced) {
        break;
      }
      n = n.add(place);
      value = value.multiply(p);
      product = product.multiply(p);
    }
  }

  @Override
  public Z next() {
    while (mPending.isEmpty()) {
      // Both the arithmetic derivative and n*bigomega(n) are at most n log_2(n).
      mUpper = mLower.multiply2();
      mLimit = mUpper.multiply(mLower.bitLength());
      search(1, Z.ONE, Z.ZERO, Z.ONE, Z.ONE);
      mLower = mUpper;
    }
    return mPending.pollFirst();
  }
}
