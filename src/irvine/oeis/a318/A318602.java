package irvine.oeis.a318;

import irvine.math.group.IntegerField;
import irvine.math.group.PolynomialRing;
import irvine.math.polynomial.BivariateEulerTransform;
import irvine.math.polynomial.Polynomial;
import irvine.math.polynomial.PolynomialUtils;
import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A318602 Triangle read by rows: T(n,k) is the number of rooted hypertrees on n unlabeled nodes with k edges, (0 &lt;= k &lt; n).
 * @author Gregory Morse
 */
public class A318602 extends Sequence1 {
  // After Andrew Howroyd.
  private static final PolynomialRing<Q> Y = new PolynomialRing<>(Rationals.SINGLETON);
  private static final PolynomialRing<Polynomial<Q>> RING = new PolynomialRing<>(Y);
  private final Polynomial<Polynomial<Q>> mRooted = RING.empty();
  private final Polynomial<Polynomial<Q>> mForest = RING.empty();
  private final BivariateEulerTransform<Z> mSets = new BivariateEulerTransform<>(IntegerField.SINGLETON);
  private final BivariateEulerTransform<Z> mBlocks = new BivariateEulerTransform<>(IntegerField.SINGLETON);
  private Polynomial<Q> mRow;
  private int mN = 0;
  private int mK = 0;

  /** Construct the sequence. */
  public A318602() {
    mRooted.add(Y.zero());
    mRooted.add(Y.one());
    mForest.add(Y.one());
  }

  protected final Polynomial<Polynomial<Q>> rooted(final int n) {
    while (mForest.size() <= n) {
      final Polynomial<Z> sets = mSets.next(PolynomialUtils.qToZ(mRooted.get(mForest.size())));
      mForest.add(PolynomialUtils.zToQ(sets));
      // Each incident hyperedge contains a nonempty multiset of rooted trees.
      mRooted.add(PolynomialUtils.zToQ(mBlocks.next(sets.shift(1))));
    }
    return mRooted.truncate(n);
  }

  protected final Polynomial<Polynomial<Q>> forest(final int n) {
    rooted(n);
    return mForest;
  }

  protected Polynomial<Q> row(final int n) {
    return rooted(n).coeff(n);
  }

  protected final Polynomial<Q> unrooted(final int n) {
    final Polynomial<Polynomial<Q>> trees = rooted(n);
    final Polynomial<Polynomial<Q>> sets = RING.subtract(forest(n), RING.one());
    final Polynomial<Polynomial<Q>> blocks = RING.multiply(RING.subtract(sets, trees), Y.x());
    final Polynomial<Polynomial<Q>> flags = RING.multiply(RING.multiply(sets, trees, n), Y.x());
    return RING.subtract(RING.add(trees, blocks), flags).coeff(n);
  }

  @Override
  public Z next() {
    if (++mK >= mN) {
      ++mN;
      mK = 0;
      mRow = row(mN);
    }
    return mRow.coeff(mK).toZ();
  }
}
