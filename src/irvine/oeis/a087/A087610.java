package irvine.oeis.a087;

import irvine.math.polynomial.Polynomial;
import irvine.math.polynomial.PolynomialFactorSequence;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.Conjectural;
import irvine.oeis.Sequence1;
import irvine.util.bumper.Bumper;
import irvine.util.bumper.BumperFactory;

/**
 * A087610 Number of (-1,0,1) polynomials of degree-n irreducible over the integers.
 * @author Sean A. Irvine
 */
public class A087610 extends Sequence1 implements Conjectural {

  private static final Q[] QS = {Q.NEG_ONE, Q.ZERO, Q.ONE};
  private final Bumper mBumper = BumperFactory.range(0, 2);
  private int mN = 0;

  private boolean isInteger(final Polynomial<Q> p) {
    for (final Q c : p) {
      if (!c.isInteger()) {
        return false;
      }
    }
    return true;
  }

  @Override
  public Z next() {
    ++mN;
    final int[] b = new int[mN];
    final Q[] c = new Q[mN + 1];
    c[mN] = Q.ONE;
    long cnt = 0;
    do {
      for (int k = 0; k < b.length; ++k) {
        c[k] = QS[b[k]];
      }
      final PolynomialFactorSequence pfs = new PolynomialFactorSequence(Polynomial.create(c));
      if (pfs.size() == 1 && pfs.exponent(0) == 1) {
        ++cnt;
      }
      // This might not be correct, there could be some subject of rational factors that give an integer factor
      boolean ok = true;
      for (int j = 0; j < pfs.size(); ++j) {
        final Polynomial<Q> p = pfs.factor(j);
        if (isInteger(p)) {
          ok = false;
          break;
        }
      }
      if (ok) {
        ++cnt;
      }
    } while (mBumper.bump(b));
    return Z.valueOf(cnt);
  }
}
