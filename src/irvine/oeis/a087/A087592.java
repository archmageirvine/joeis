package irvine.oeis.a087;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A087592 Primes whose successive differences are increasing power of 2: a(1) = 2, a(n+1) = a(n) + 2^k; a(n+1) prime, k minimal and greater than the index for the previous term.
 * @author Sean A. Irvine
 */
public class A087592 extends Sequence1 {

  private Z mA = null;
  private Z mT = Z.ONE;

  @Override
  public Z next() {
    if (mA == null) {
      mA = Z.TWO;
      return mA;
    }
    while (true) {
      final Z v = mA.add(mT);
      mT = mT.multiply2();
      if (v.isProbablePrime()) {
        mA = v;
        return mA;
      }
    }
  }
}
