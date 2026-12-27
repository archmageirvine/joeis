package irvine.oeis.a034;

import java.util.ArrayList;

import irvine.math.function.Functions;
import irvine.math.group.PolynomialRing;
import irvine.math.polynomial.Polynomial;
import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * A034855 Triangle read by rows giving number of rooted labeled trees with n &gt;= 2 nodes and height d &gt;= 1.
 * @author Sean A. Irvine
 */
public class A034855 extends AbstractSequence {

  /**
   * Constructor with offset.
   * @param offset first index
   */
  protected A034855(final int offset) {
    super(offset);
  }

  /** Construct the sequence. */
  public A034855() {
    super(2);
  }

  protected static final PolynomialRing<Q> RING = new PolynomialRing<>(Rationals.SINGLETON);

  // mForest.get(n)[k] = n! [x^n] exp(T_{k-1}(x)), where T_k = x exp(T_{k-1}).
  private final ArrayList<Z[]> mForest = new ArrayList<>();

  private void extend() {
    final int n = mForest.size();
    final Z[] row = new Z[n + 1];
    row[0] = n == 0 ? Z.ONE : Z.ZERO;
    final Z[] choose = new Z[n];
    for (int i = 0; i < n; ++i) {
      choose[i] = Binomial.binomial(n - 1, i).multiply(i + 1);
    }
    for (int k = 1; k <= n; ++k) {
      // Select the tree containing the first label, then the remaining forest.
      Z sum = Z.ZERO;
      for (int i = 0; i < n; ++i) {
        final Z tree = mForest.get(i)[Math.min(k - 1, i)];
        final int r = n - 1 - i;
        sum = sum.add(choose[i].multiply(tree).multiply(mForest.get(r)[Math.min(k, r)]));
      }
      row[k] = sum;
    }
    mForest.add(row);
  }

  private Z a(final int n, final int k) {
    if (n == 0) {
      return Z.ZERO;
    }
    while (mForest.size() < n) {
      extend();
    }
    return mForest.get(n - 1)[Math.min(Math.max(0, k), n - 1)].multiply(n);
  }

  protected Polynomial<Q> gf(final int k, final int n) {
    final Polynomial<Q> t = RING.empty();
    for (int i = 0; i <= n; ++i) {
      t.add(new Q(a(i, k), Functions.FACTORIAL.z(i)));
    }
    return t;
  }

  protected Z r(final int n, final int d) {
    return a(n, d).subtract(a(n, d - 1));
  }

  private int mN = 1;
  private int mD = 0;

  @Override
  public Z next() {
    if (++mD >= mN) {
      ++mN;
      mD = 1;
    }
    return r(mN, mD);
  }
}
