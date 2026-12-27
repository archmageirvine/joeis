package irvine.oeis.a403;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A403714 allocated for \u017diga Pirc.
 * @author Sean A. Irvine
 */
public class A403714 extends Sequence1 {

  private int mN = -1;

  @Override
  public Z next() {
    mN += 2;
    final Z n = Z.valueOf(mN);
    long k = -1;
    while (true) {
      k += 2;
      final Z nk = n.multiply(k);
      if (nk.subtract(2).isProbablePrime() && nk.add(2).isProbablePrime()) {
        return Z.valueOf(k);
      }
    }
  }
}
