package irvine.oeis.a087;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A087898 Choose a(n) so that 2*3*5*13*...*a(n) - 1 is prime; a(n) is prime; and a(n) &gt; a(n-1).
 * @author Sean A. Irvine
 */
public class A087898 extends Sequence1 {

  private Z mProd = null;
  private long mP = 2;

  @Override
  public Z next() {
    if (mProd == null) {
      mProd = Z.TWO;
      return Z.TWO;
    }
    while (true) {
      mP = Functions.NEXT_PRIME.l(mP);
      final Z t = mProd.multiply(mP);
      if (t.subtract(1).isProbablePrime()) {
        mProd = t;
        return Z.valueOf(mP);
      }
    }
  }
}
