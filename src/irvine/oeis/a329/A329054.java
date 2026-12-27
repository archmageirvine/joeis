package irvine.oeis.a329;

import irvine.math.group.IntegerField;
import irvine.math.group.PolynomialRing;
import irvine.math.polynomial.BivariateEulerTransform;
import irvine.math.polynomial.Polynomial;
import irvine.math.polynomial.PolynomialUtils;
import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A329054 Array read by antidiagonals: T(n,m) is the number of unlabeled bicolored trees with n nodes of one color and m of the other.
 * @author Gregory Morse
 */
public class A329054 extends Sequence0 {
  // After Andrew Howroyd.
  private static final PolynomialRing<Q> Y = new PolynomialRing<>(Rationals.SINGLETON);
  private final PolynomialRing<Polynomial<Q>> mRing = new PolynomialRing<>(Y);
  private final Polynomial<Polynomial<Q>> mWhite = mRing.empty();
  private final Polynomial<Polynomial<Q>> mBlack = mRing.empty();
  private final Polynomial<Polynomial<Q>> mTrees = mRing.empty();
  private final BivariateEulerTransform<Z> mWhiteSets = new BivariateEulerTransform<>(IntegerField.SINGLETON);
  private final BivariateEulerTransform<Z> mBlackSets = new BivariateEulerTransform<>(IntegerField.SINGLETON);
  private int mN = -1;
  private int mK = 0;

  /** Construct the sequence. */
  public A329054() {
    mWhite.add(Y.zero());
    mBlack.add(Y.zero());
    mTrees.add(Y.zero());
  }

  protected static Polynomial<Polynomial<Q>> euler(final Polynomial<Polynomial<Q>> p) {
    final BivariateEulerTransform<Q> sets = new BivariateEulerTransform<>(Rationals.SINGLETON);
    final Polynomial<Polynomial<Q>> result = new PolynomialRing<>(Y).empty();
    result.add(Y.one());
    for (int k = 1; k <= p.degree(); ++k) {
      result.add(sets.next(p.get(k)));
    }
    return result;
  }

  protected final Polynomial<Polynomial<Q>> trees(final int size) {
    while (mTrees.degree() < size) {
      final int n = mTrees.degree() + 1;
      final Polynomial<Q> white = n == 1 ? Y.one() : PolynomialUtils.zToQ(mBlackSets.next(PolynomialUtils.qToZ(mBlack.get(n - 1))));
      final Polynomial<Q> black = n == 1 ? Y.x() : PolynomialUtils.zToQ(mWhiteSets.next(PolynomialUtils.qToZ(mWhite.get(n - 1)))).shift(1);
      mWhite.add(white);
      mBlack.add(black);
      // A tree rooted at an edge contributes once to each vertex-rooted class.
      Polynomial<Q> both = Y.add(white, black);
      for (int j = 1; j < n; ++j) {
        both = Y.subtract(both, Y.multiply(mWhite.coeff(j), mBlack.coeff(n - j)));
      }
      mTrees.add(both);
    }
    return mTrees;
  }

  protected Z t(final int n, final int m) {
    return n + m == 0 ? Z.ONE : trees(n + m).coeff(n + m).coeff(m).toZ();
  }

  @Override
  public Z next() {
    if (++mK > mN) {
      ++mN;
      mK = 0;
    }
    return t(mK, mN - mK);
  }
}
