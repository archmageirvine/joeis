package irvine.oeis.a295;

import irvine.math.group.PolynomialRing;
import irvine.math.polynomial.Polynomial;
import irvine.math.series.SeriesRing;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence1;
import irvine.oeis.a296.A296173;

/**
 * A295813 G.f. A(x) satisfies: G(A(x)) = exp(x), where G(x) equals the e.g.f. of A296172.
 * @author Gregory Morse
 */
public class A295813 extends Sequence1 {

  private static final PolynomialRing<Z> RING = new PolynomialRing<>(Integers.SINGLETON);
  private final Sequence mLog;
  private final Polynomial<Z> mA = RING.empty();
  private Polynomial<Z> mInverse;
  private int mN = 0;

  protected A295813(final Sequence log) {
    mLog = log;
    mA.add(Z.ZERO);
  }

  /** Construct the sequence. */
  public A295813() {
    this(new A296173());
  }

  @Override
  public Z next() {
    // G(A(x)) = exp(x), so A is the compositional inverse of log G.
    if (++mN >= mA.size()) {
      final int limit = Math.max(4, mN + mN / 4);
      while (mA.size() <= limit) {
        mA.add(mLog.next());
      }
      mInverse = SeriesRing.SZ.toPolynomial(SeriesRing.SZ.reversion(mA), limit);
    }
    return mInverse.coeff(mN);
  }
}
