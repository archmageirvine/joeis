package irvine.oeis.a378;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import java.util.TreeSet;

/**
 * A378048 Numbers k such that k and k^2 together use at most 4 distinct decimal digits.
 * @author Gregory Morse
 */
public class A378048 extends Sequence1 {

  private final TreeSet<Z> mPending = new TreeSet<>();
  private Z mLimit = Z.ONE;

  private void search(final Z suffix, final Z place, final int mask) {
    // The last r digits of the square depend only on the last r digits of the root.
    final Z next = place.multiply(10);
    Z k = suffix;
    for (int d = 0; d < 10; ++d, k = k.add(place)) {
      final Z square = k.square();
      final int digits = mask | (1 << d) | (1 << square.divide(place).mod(10));
      if (Integer.bitCount(digits) <= 4) {
        if (place.equals(mLimit)) {
          if ((d != 0 || place.isOne()) && Integer.bitCount(digits | Functions.SYNDROME.i(square)) <= 4) {
            mPending.add(k);
          }
        } else {
          search(k, next, digits);
        }
      }
    }
  }

  @Override
  public Z next() {
    while (mPending.isEmpty()) {
      search(Z.ZERO, Z.ONE, 0);
      mLimit = mLimit.multiply(10);
    }
    return mPending.pollFirst();
  }
}
