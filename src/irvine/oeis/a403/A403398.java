package irvine.oeis.a403;

import irvine.math.z.Binomial;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A403398 allocated for Selvakumar Subramanian.
 * @author Sean A. Irvine
 */
public class A403398 extends Sequence0 {

  private long mN = 0;
  private long mM = -1;

  @Override
  public Z next() {
    if (++mM > mN) {
      ++mN;
      mM = 0;
    }
    return Integers.SINGLETON.sum(0, mM, j -> Binomial.binomial((mN + 1) / 2, j).multiply(Binomial.binomial(mN / 2, mM - j)).shiftLeft((mN + 1) / 2 + mM - 2 * j));
  }
}

