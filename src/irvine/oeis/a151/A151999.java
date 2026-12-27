package irvine.oeis.a151;

import irvine.factor.util.SegmentedMultiplicativeSieve;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A151999 Numbers k such that every prime that divides phi(k) also divides k.
 * @author Gregory Morse
 */
public class A151999 extends Sequence1 {

  private static final int BLOCK = 1 << 14;
  private final SegmentedMultiplicativeSieve mPhi = SegmentedMultiplicativeSieve.phi(BLOCK);
  private long mN = 0;

  private boolean valid(long phi) {
    // Remove all factors of phi supported on the prime divisors of mN.
    while (phi > 1) {
      final long d = Functions.GCD.l(mN, phi);
      if (d == 1) {
        return false;
      }
      phi /= d;
    }
    return true;
  }

  @Override
  public Z next() {
    while (true) {
      final int k = (int) (mN++ % BLOCK);
      if (k == 0) {
        mPhi.sieve(mN, 1);
      }
      if ((mN == 1 || (mN & 1) == 0) && valid(mPhi.value(k))) {
        return Z.valueOf(mN);
      }
    }
  }
}
