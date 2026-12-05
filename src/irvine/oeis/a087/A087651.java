package irvine.oeis.a087;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A087651 Sequence of primorials P# (cf. A002110) such that j*P# has twin prime neighbors for some j with 0 &lt; j &lt; prime following P.
 * @author Sean A. Irvine
 */
public class A087651 extends Sequence0 {

  private Z mPrimorial = Z.ONE;
  private long mP = 1;
  private long mJ = 0;

  @Override
  public Z next() {
    while (true) {
      if (++mJ >= mP) {
        mPrimorial = mPrimorial.multiply(mP);
        mP = Functions.NEXT_PRIME.l(mP);
        mJ = 1;
      }
      final Z jp = mPrimorial.multiply(mJ);
      if (jp.subtract(1).isProbablePrime() && jp.add(1).isProbablePrime()) {
        return mPrimorial;
      }
    }
  }
}

