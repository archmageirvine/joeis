package irvine.oeis.a140;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A140225 a(n) = number of m's among (d(1),d(2),...,d(n)), where m is the maximum value of (d(1),d(2),...,d(n)) and d(n) is the number of divisors of n.
 * @author Gregory Morse
 */
public class A140225 extends Sequence1 {

  private long mN;
  private long mMax;
  private long mCount;

  @Override
  public Z next() {
    final long tau = Functions.SIGMA0.l(++mN);
    if (tau > mMax) {
      mMax = tau;
      mCount = 1;
    } else if (tau == mMax) {
      ++mCount;
    }
    return Z.valueOf(mCount);
  }
}
