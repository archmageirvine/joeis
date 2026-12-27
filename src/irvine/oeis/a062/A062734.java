package irvine.oeis.a062;

import java.util.ArrayList;
import java.util.List;

import irvine.math.group.PolynomialRing;
import irvine.math.polynomial.Polynomial;
import irvine.math.z.Binomial;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A062734 Triangular array T(n,k) giving number of connected graphs with n labeled nodes and k edges (n &gt;= 1, 0 &lt;= k &lt;= n(n-1)/2).
 * @author Sean A. Irvine
 */
public class A062734 extends Sequence1 {

  private static final PolynomialRing<Z> RING = new PolynomialRing<>(Integers.SINGLETON);
  private final List<Polynomial<Z>> mAll = new ArrayList<>();
  private final List<Polynomial<Z>> mConnected = new ArrayList<>();
  private final int mMultiplicity;
  private int mN = 0;
  private int mM = 0;

  A062734(final int multiplicity) {
    mMultiplicity = multiplicity;
    mAll.add(RING.one());
    mConnected.add(RING.zero());
  }

  /** Construct the sequence. */
  public A062734() {
    this(1);
  }

  /**
   * Count connected labeled graphs of a prescribed size.
   * @param n number of vertices
   * @param m number of edges
   * @return number of graphs
   */
  public Z t(final int n, final int m) {
    while (mConnected.size() <= n) {
      final int j = mConnected.size();
      final Polynomial<Z> all = RING.pow(RING.onePlusXToTheN(1), mMultiplicity * (long) j * (j - 1) / 2);
      mAll.add(all);
      // Remove graphs in which the component of vertex 1 is proper.
      Polynomial<Z> c = all;
      for (int k = 1; k < j; ++k) {
        final Polynomial<Z> product = RING.multiply(mConnected.get(k), mAll.get(j - k));
        c = RING.subtract(c, RING.multiply(product, Binomial.binomial(j - 1, k - 1)));
      }
      mConnected.add(c);
    }
    return mConnected.get(n).coeff(m);
  }

  @Override
  public Z next() {
    if (++mM > mMultiplicity * mN * (mN - 1) / 2) {
      ++mN;
      mM = 0;
    }
    return t(mN, mM);
  }
}
