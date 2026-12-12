package irvine.oeis.a225;

import irvine.math.z.Z;
import irvine.oeis.DivisorCountCache;
import irvine.oeis.Sequence1;

/**
 * A225756 Runs of consecutive numbers with the same number of divisors.
 * @author Gregory Morse
 */
public class A225756 extends Sequence1 {

  private final DivisorCountCache mTau = new DivisorCountCache();
  private int mN = 0;

  @Override
  public Z next() {
    while (true) {
      final int tau = mTau.count(++mN);
      if (tau == mTau.count(mN - 1) || tau == mTau.count(mN + 1)) {
        return Z.valueOf(mN);
      }
    }
  }
}
