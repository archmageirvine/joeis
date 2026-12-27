package irvine.oeis.a214;

import irvine.math.group.PolynomialRing;
import irvine.math.polynomial.Polynomial;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * A214568 Triangle read by rows: T(n,k) is the number of rooted trees t with n vertices yielding k distinct rooted trees with n+1 vertices when a pendant edge is added to a vertex of t (1 &lt;= k &lt;= n).
 * @author Sean A. Irvine
 */
public class A214568 extends AbstractSequence {

  /** Construct the sequence. */
  public A214568() {
    super(1);
    mT.add(INNER_RING.zero());
    mT.add(INNER_RING.x());
    mDerivative.add(INNER_RING.zero());
  }

  protected static final PolynomialRing<Z> INNER_RING = new PolynomialRing<>("y", Integers.SINGLETON);
  protected static final PolynomialRing<Polynomial<Z>> RING = new PolynomialRing<>(INNER_RING);
  protected Polynomial<Polynomial<Z>> mT = RING.empty();
  private final Polynomial<Polynomial<Z>> mDerivative = RING.empty();
  private int mN = 0;
  private int mK = 0;

  protected Z t(final int p, final int k) {
    while (mT.size() <= p) {
      stepT();
    }
    return mT.coeff(p).coeff(k);
  }

  private void stepT() {
    // Each type (p,k) contributes (1-(1-y^k)x^p)/(1-x^p).
    // Store [x^n] of the logarithmic derivative times x.
    final int n = mT.size() - 1;
    Polynomial<Z> d = INNER_RING.zero();
    for (int p = 1; p <= n; ++p) {
      if (n % p == 0) {
        for (int k = 1; k <= p; ++k) {
          final Z count = mT.get(p).coeff(k);
          if (!count.isZero()) {
            final Polynomial<Z> term = INNER_RING.pow(INNER_RING.oneMinusXToTheN(k), n / p);
            d = INNER_RING.add(d, INNER_RING.multiply(INNER_RING.subtract(INNER_RING.one(), term), count.multiply(p)));
          }
        }
      }
    }
    mDerivative.add(d);
    Polynomial<Z> sum = INNER_RING.zero();
    for (int k = 1; k <= n; ++k) {
      sum = INNER_RING.add(sum, INNER_RING.multiply(mDerivative.get(k), mT.get(n + 1 - k)));
    }
    final Polynomial<Z> row = INNER_RING.empty();
    for (final Z c : sum) {
      row.add(c.divide(n));
    }
    mT.add(row);
  }

  @Override
  public Z next() {
    if (++mK > mN) {
      mK = 1;
      ++mN;
    }
    return t(mN, mK);
  }
}
