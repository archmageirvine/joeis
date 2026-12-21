package irvine.oeis.a403;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A403218 allocated for S R Amarnath.
 * @author Sean A. Irvine
 */
public class A403218 extends Sequence1 {

  private long mN = 0;

  @Override
  public Z next() {
    ++mN;
    Z gcd = Z.ONE.shiftLeft(mN).subtract(1);
    long m = 2;
    do {
      gcd = gcd.gcd(Z.valueOf(++m).pow(mN).subtract(1));
    } while (!gcd.isOne());
    return Z.valueOf(m);
  }
}
