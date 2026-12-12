package irvine.oeis.a087;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A087715 Triangle read by rows where n-th row consists of primes P of the form P=j*P(n)#-1 or P=j*P(n)#+1 with 0 &lt; j &lt; P(n+1). Here P(r)# = A002110.
 * @author Sean A. Irvine
 */
public class A087715 extends Sequence0 {

  private Z mA = null;
  private Z mPrimorial = Z.ONE;
  private long mP = 2;
  private long mJ = 0;

  @Override
  public Z next() {
    while (true) {
      if (mA != null) {
        final Z res = mA;
        mA = null;
        return res;
      }
      if (++mJ >= mP) {
        mPrimorial = mPrimorial.multiply(mP);
        mP = Functions.NEXT_PRIME.l(mP);
        mJ = 1;
      }
      final Z pj = mPrimorial.multiply(mJ);
      final Z plus = pj.add(1);
      if (plus.isProbablePrime()) {
        mA = plus;
      }
      final Z minus = pj.subtract(1);
      if (minus.isProbablePrime()) {
        return minus;
      }
    }
  }
}
