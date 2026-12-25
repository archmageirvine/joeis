package irvine.oeis.a403;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A403344 allocated for Aarav Singla.
 * @author Sean A. Irvine
 */
public class A403344 extends Sequence1 {

  private long mN = 0;

  @Override
  public Z next() {
    return Binomial.binomial(2 * ++mN - 2, mN - 1).square().multiply(5 * mN - 4).divide(mN * mN);
  }
}
