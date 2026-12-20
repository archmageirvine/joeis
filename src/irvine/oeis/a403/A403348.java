package irvine.oeis.a403;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A403348 allocated for Sambuddha Sarkar.
 * @author Sean A. Irvine
 */
public class A403348 extends Sequence1 {

  private long mN = 1;
  private long mM = 0;

  @Override
  public Z next() {
    if (++mM > mN) {
      ++mN;
      mM = 1;
    }
    return Binomial.binomial(2 * mN - mM - 1, mN - 1).multiply(Binomial.binomial(2 * mM - 2, mM - 1)).divide(mN);
  }
}
