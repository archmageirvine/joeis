package irvine.oeis.a087;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A087728 Table read by rows where i-th row consists of primes P of the form P=(j*P(i)#)^2 +1 with 0 &lt; j &lt; P(i+1). Here P(i)# = A002110(i).
 * @author Sean A. Irvine
 */
public class A087728 extends Sequence0 {

  private Z mPrimorialSquared = Z.ONE;
  private long mP = 2;
  private long mJ = 0;

  @Override
  public Z next() {
    while (true) {
      if (++mJ >= mP) {
        mPrimorialSquared = mPrimorialSquared.multiply(mP * mP);
        mP = Functions.NEXT_PRIME.l(mP);
        mJ = 1;
      }
      final Z pj = mPrimorialSquared.multiply(mJ * mJ);
      final Z plus = pj.add(1);
      if (plus.isProbablePrime()) {
        return plus;
      }
    }
  }
}
