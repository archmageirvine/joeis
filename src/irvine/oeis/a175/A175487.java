package irvine.oeis.a175;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A175487 a(n) = smallest prime &gt; a(n-1) such that (a(n-1)+a(n)) is a multiple of nextprime(a(n-1)).
 * @author Gregory Morse
 */
public class A175487 extends Sequence1 {

  private Z mP = null;

  @Override
  public Z next() {
    if (mP == null) {
      mP = Z.TWO;
    } else {
      final Z q = Functions.NEXT_PRIME.z(mP);
      mP = q.multiply2().subtract(mP);
      while (!mP.isProbablePrime()) {
        mP = mP.add(q);
      }
    }
    return mP;
  }
}
