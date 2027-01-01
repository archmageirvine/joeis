package irvine.oeis.a384;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A384234 Irregular triangle read by rows: T(n,k) is the index of the k-th odd noncomposite divisor in the list of divisors of n, with n &gt;=1, k &gt;= 1.
 * @author Gregory Morse
 */
public class A384234 extends Sequence1 {

  private long mN = 0;
  private Z[] mD = {};
  private int mK = 0;

  @Override
  public Z next() {
    while (true) {
      if (mK == mD.length) {
        mD = Jaguar.factor(++mN).divisorsSorted();
        mK = 0;
      }
      final Z d = mD[mK++];
      if (d.isOne() || (d.isOdd() && d.isProbablePrime())) {
        return Z.valueOf(mK);
      }
    }
  }
}
