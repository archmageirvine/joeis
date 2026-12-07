package irvine.oeis.a087;

import irvine.math.z.Binomial;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A087647 Triangle of 3-Narayana numbers, N(n,k), for n &gt;= 1, 0 &lt;= k &lt;= 2n-2.
 * @author Sean A. Irvine
 */
public class A087647 extends Sequence1 {

  private long mN = 0;
  private long mM = 0;

  @Override
  public Z next() {
    if (++mM > 2 * mN - 2) {
      ++mN;
      mM = 0;
    }
    return Integers.SINGLETON.sum(0, mM,
      j -> Z.NEG_ONE.pow(mM - j)
        .multiply(Binomial.binomial(3 * mN + 1, mM - j))
        .multiply(Binomial.binomial(mN + j, mN))
        .multiply(Binomial.binomial(mN + j + 1, mN))
        .multiply(Binomial.binomial(mN + j + 2, mN))
        .multiply2()
        .divide(mN + 1)
        .divide(mN + 1)
        .divide(mN + 2)
    );
  }
}

