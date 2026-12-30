package irvine.oeis.a076;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A076952 n-th power associated with A076951, or 0 if no such number exists.
 * @author Gregory Morse
 */
public class A076952 extends Sequence1 {

  private long mN = 0;

  @Override
  public Z next() {
    ++mN;
    // It suffices to test one complete residue system for the base.
    for (long k = 0; k < mN; ++k) {
      final Z b = Z.valueOf(k);
      if (b.modPow(mN, mN).longValue() == mN - 1) {
        return b.pow(mN);
      }
    }
    return Z.ZERO;
  }
}
