package irvine.oeis.a339;

import irvine.math.group.PolynomialRing;
import irvine.math.polynomial.BivariateEulerTransform;
import irvine.math.polynomial.Polynomial;
import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A339231 Triangle read by rows: T(n,k) is the number of oriented series-parallel networks whose multigraph has n edges and k interior vertices, 0 &lt;= k &lt; n.
 * @author Gregory Morse
 */
public class A339231 extends Sequence1 {
  // After Andrew Howroyd.
  private static final PolynomialRing<Q> Y = new PolynomialRing<>(Rationals.SINGLETON);
  private static final PolynomialRing<Polynomial<Q>> RING = new PolynomialRing<>(Y);
  private final boolean mEdgeWeights;
  private final boolean mUnoriented;
  private final Polynomial<Polynomial<Q>> mWeight;
  private final Polynomial<Polynomial<Q>> mOriented = RING.empty();
  private final Polynomial<Polynomial<Q>> mParallel = RING.empty();
  private final Polynomial<Polynomial<Q>> mResults = RING.empty();
  private final BivariateEulerTransform<Q> mNetworks = new BivariateEulerTransform<>(Rationals.SINGLETON);
  private final BivariateEulerTransform<Q> mTypes = new BivariateEulerTransform<>(Rationals.SINGLETON);
  private int mN = 0;
  private int mK = 0;

  protected A339231(final boolean edgeWeights, final boolean unoriented) {
    mEdgeWeights = edgeWeights;
    mUnoriented = unoriented;
    mWeight = RING.monomial(edgeWeights ? Y.one() : Y.x(), 0);
    mOriented.add(Y.zero());
    mParallel.add(Y.zero());
    mResults.add(Y.zero());
  }

  /** Construct the sequence. */
  public A339231() {
    this(false, false);
  }

  private static Polynomial<Polynomial<Q>> doubled(final Polynomial<Polynomial<Q>> p) {
    final Polynomial<Polynomial<Q>> res = RING.empty();
    for (final Polynomial<Q> row : p) {
      res.add(row.substitutePower(2));
    }
    return res.substitutePower(2);
  }

  private Polynomial<Polynomial<Q>> elements(final int n) {
    if (!mEdgeWeights) {
      return RING.x();
    }
    final Polynomial<Polynomial<Q>> res = RING.empty();
    res.add(Y.zero());
    for (int k = 1; k <= n; ++k) {
      res.add(Y.one());
    }
    return res;
  }

  private static Polynomial<Polynomial<Q>> series(final Polynomial<Polynomial<Q>> b, final Polynomial<Polynomial<Q>> w, final int n) {
    final Polynomial<Polynomial<Q>> wb = RING.multiply(w, b, n);
    // Solve (1 + wb) S = wb * b, where wb has zero constant term.
    final Polynomial<Polynomial<Q>> res = RING.empty();
    final Polynomial<Polynomial<Q>> num = RING.multiply(wb, b, n);
    for (int k = 0; k <= n; ++k) {
      Polynomial<Q> row = num.coeff(k);
      for (int j = 1; j <= k; ++j) {
        row = Y.subtract(row, Y.multiply(wb.coeff(j), res.get(k - j)));
      }
      res.add(row);
    }
    return res;
  }

  private Polynomial<Q> advance(final int n) {
    final Polynomial<Polynomial<Q>> z = elements(n);
    final Polynomial<Q> oriented = mNetworks.next(RING.add(z, series(mOriented, mWeight, n)).coeff(n));
    mOriented.add(oriented);
    if (!mUnoriented) {
      return oriented;
    }
    final Polynomial<Polynomial<Q>> paired = doubled(mOriented.truncate(n / 2));
    final Polynomial<Polynomial<Q>> t = RING.add(z, RING.multiply(RING.multiply(mWeight, paired, n),
      RING.add(RING.one(), RING.multiply(mWeight, mParallel, n)), n));
    final Polynomial<Polynomial<Q>> s = RING.add(doubled(z), series(paired, doubled(mWeight), n));
    final Polynomial<Polynomial<Q>> types = RING.add(t, RING.multiply(RING.subtract(s, doubled(t)), Y.monomial(Q.HALF, 0)));
    final Polynomial<Q> parallel = Y.add(z.coeff(n), Y.subtract(mTypes.next(types.coeff(n)), t.coeff(n)));
    mParallel.add(parallel);
    return Y.multiply(Y.add(oriented, Y.subtract(Y.add(parallel, t.coeff(n)), z.coeff(n))), Q.HALF);
  }

  protected final Polynomial<Q> counts(final int n) {
    while (mResults.degree() < n) {
      mResults.add(advance(mResults.degree() + 1));
    }
    return mResults.coeff(n);
  }

  @Override
  public Z next() {
    if (++mK >= mN) {
      ++mN;
      mK = 0;
    }
    return counts(mN).coeff(mK).toZ();
  }
}
