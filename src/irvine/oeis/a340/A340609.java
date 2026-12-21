package irvine.oeis.a340;

import java.util.TreeSet;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A340609 Numbers whose number of prime factors (A001222) is divisible by their greatest prime index (A061395).
 * @author Gregory Morse
 */
public class A340609 extends Sequence1 {

  private final TreeSet<Z> mTerms = new TreeSet<>();
  private int mBits = 1;

  protected boolean accept(final int k, final int omega, final int maxExponent) {
    return omega % k == 0;
  }

  protected int minExponent(final int k, final int i) {
    return i == k ? 1 : 0;
  }

  private void search(final int k, final int i, final Z n, final int omega, final int maxExponent) {
    // All these conditions require at least k prime factors, counted with multiplicity.
    if (n.bitLength() + Math.max(0, k - omega) > mBits) {
      return;
    }
    if (i == 0) {
      if (n.bitLength() == mBits && accept(k, omega, maxExponent)) {
        mTerms.add(n);
      }
      return;
    }
    final Z p = Functions.PRIME.z(i);
    final int min = minExponent(k, i);
    Z m = n;
    for (int e = 0; m.bitLength() <= mBits; ++e, m = m.multiply(p)) {
      if (e >= min) {
        search(k, i - 1, m, omega + e, Math.max(maxExponent, e));
      }
    }
  }

  @Override
  public Z next() {
    while (mTerms.isEmpty()) {
      ++mBits;
      for (int k = 1; k < mBits; ++k) {
        search(k, k, Z.ONE, 0, 0);
      }
    }
    return mTerms.pollFirst();
  }
}
