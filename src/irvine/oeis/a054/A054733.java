package irvine.oeis.a054;

import java.util.ArrayList;
import java.util.List;

import irvine.math.polynomial.Polynomial;
import irvine.math.z.Z;
import irvine.oeis.a052.A052283;

/**
 * A054733 Triangle of number of (weakly) connected unlabeled digraphs with n nodes and k arcs (n &gt;=2, k &gt;= 1).
 * @author Sean A. Irvine
 */
public class A054733 extends A052283 {

  {
    setOffset(2);
  }

  private final List<Polynomial<Z>> mGraphs = new ArrayList<>();
  private final List<Polynomial<Z>> mLogDerivative = new ArrayList<>();
  private final List<Polynomial<Z>> mConnected = new ArrayList<>();
  private Polynomial<Z> mRow = RING.zero();

  {
    mGraphs.add(RING.one());
    mLogDerivative.add(RING.zero());
    mConnected.add(RING.zero());
    mK = 1;
  }

  private int mLimit = 1;

  protected Polynomial<Z> getRow(final int n) {
    return getRow(n, n * (n - 1));
  }

  protected Polynomial<Z> getRow(final int n, final int arcs) {
    // Rebuild at higher precision only when an arc count outside the cache is requested.
    if (arcs > mLimit) {
      mGraphs.subList(1, mGraphs.size()).clear();
      mLogDerivative.subList(1, mLogDerivative.size()).clear();
      mConnected.subList(1, mConnected.size()).clear();
      mLimit = Math.max(2 * mLimit, arcs);
    }
    while (mGraphs.size() <= n) {
      final int k = mGraphs.size();
      mGraphs.add(g(k, mLimit));
      // Logarithmic derivative of the multiset of connected components.
      Polynomial<Z> t = RING.multiply(mGraphs.get(k), Z.valueOf(k));
      for (int j = 1; j < k; ++j) {
        t = RING.subtract(t, RING.multiply(mLogDerivative.get(j), mGraphs.get(k - j), mLimit));
      }
      mLogDerivative.add(t);
      for (int d = 1; d < k; ++d) {
        if (k % d == 0) {
          t = RING.subtract(t, RING.multiply(mConnected.get(d).substitutePower(k / d, mLimit), Z.valueOf(d)));
        }
      }
      mConnected.add(divide(t, Z.valueOf(k)));
    }
    return mConnected.get(n).shift(-1);
  }

  @Override
  public Z next() {
    if (++mM > mRow.degree()) {
      if (++mK <= 1) {
        return Z.ONE;
      }
      mRow = getRow(mK);
      mM = 0;
    }
    return mRow.coeff(mM);
  }
}
