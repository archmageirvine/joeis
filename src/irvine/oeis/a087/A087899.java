package irvine.oeis.a087;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A087899 Primes associated with A087898.
 * @author Sean A. Irvine
 */
public class A087899 extends Sequence1 {

  private Z mProd = Z.TWO;
  private long mP = 2;

  @Override
  public Z next() {
    while (true) {
      mP = Functions.NEXT_PRIME.l(mP);
      final Z t = mProd.multiply(mP);
      final Z t1 = t.subtract(1);
      if (t1.isProbablePrime()) {
        mProd = t;
        return t1;
      }
    }
  }
}
