package irvine.oeis.a088;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A088604 a(n) = smallest prime in which n substrings containing the least significant digit are primes.
 * @author Georg Fischer
 */
public class A088604 extends Sequence1 {

  private int mN = 0;
  private Z mBest;

  // Build from the right, allowing spare nonprime or zero-prefixed suffixes.
  private void search(final Z suffix, final Z place, final int need, final int spare) {
    for (int d = 0; d <= 9; ++d) {
      final Z t = suffix.add(place.multiply(d));
      if (d != 0 && t.isProbablePrime()) {
        if (need == 1) {
          if (mBest == null || t.compareTo(mBest) < 0) {
            mBest = t;
          }
          return;
        }
        search(t, place.multiply(10), need - 1, spare);
      } else if (spare > 0) {
        search(t, place.multiply(10), need, spare - 1);
      }
    }
  }

  @Override
  public Z next() {
    ++mN;
    mBest = null;
    for (int spare = 0; mBest == null; ++spare) {
      search(Z.ZERO, Z.ONE, mN, spare);
    }
    return mBest;
  }
}
