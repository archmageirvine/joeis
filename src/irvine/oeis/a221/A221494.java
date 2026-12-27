package irvine.oeis.a221;

import irvine.math.group.PolynomialRing;
import irvine.math.polynomial.Polynomial;
import irvine.math.z.Binomial;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * A221494 Table read by downward diagonals: T(n,k) = number of skeleta of (3+1)-free posets with n clone sets and k tangles.
 * @author Sean A. Irvine
 */
public class A221494 extends AbstractSequence {

  private static final PolynomialRing<Z> INNER = new PolynomialRing<>("y", Integers.SINGLETON);
  private final Polynomial<Polynomial<Z>> mS = new PolynomialRing<>("x", INNER).empty();
  private int mN = 0;
  private int mM = -1;

  protected A221494(final int offset) {
    super(offset);
  }

  /** Construct the sequence. */
  public A221494() {
    this(0);
  }

  protected Polynomial<Polynomial<Z>> gf(final int n, final int m) {
    while (mS.size() <= n) {
      mS.add(INNER.empty());
    }
    for (int i = 0; i <= n; ++i) {
      final Polynomial<Z> row = mS.get(i);
      while (row.size() <= m) {
        row.add(t(i, row.size()));
      }
    }
    return mS;
  }

  protected Z t(final int n, final int m) {
    // S = 1 + x/(1+x)*S^2 + y*S^3. Count ordered trees with i binary
    // and m ternary nodes, then expand (x/(1+x))^i.
    Z sum = Z.ZERO;
    for (int i = n == 0 ? 0 : 1; i <= n; ++i) {
      final long size = 2L * i + 3L * m + 1;
      final Z trees = Binomial.binomial(size, i).multiply(Binomial.binomial(size - i, m)).divide(size);
      sum = sum.signedAdd(((n - i) & 1) == 0, trees.multiply(Binomial.binomial(n - 1, n - i)));
    }
    return sum;
  }

  @Override
  public Z next() {
    if (++mM > mN) {
      ++mN;
      mM = 0;
    }
    return t(mM, mN - mM);
  }
}
