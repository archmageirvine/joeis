package irvine.oeis.a403;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.Sequence0;
import irvine.oeis.a005.A005727;

/**
 * A403540 Triangle of numerators of truncated rational Taylor series of Gamma(x+1).
 * @author Sean A. Irvine
 */
public class A403540 extends Sequence0 {

  private final DirectSequence mA = DirectSequence.create(new A005727());
  private long mN = 0;
  private long mM = -1;

  protected Z select(final Q n) {
    return n.num();
  }

  @Override
  public Z next() {
    if (++mM > mN) {
      ++mN;
      mM = 0;
    }
    Q sum = Q.ZERO;
    for (long m = 0; m <= mN; ++m) {
      for (long j = 1; j <= m + 1; ++j) {
        for (long r = 0; r <= mM; ++r) {
          sum = sum.add(new Q(Z.NEG_ONE.pow(m + j + 1).multiply(mA.a(mM - r)).multiply(Functions.STIRLING1.z(m, r)), Functions.FACTORIAL.z(mM - r).multiply(Functions.FACTORIAL.z(m + 1 - j)).multiply(Z.valueOf(j).pow(j))));
        }
      }
    }
    return select(sum);
  }
}
