package irvine.oeis.a228;

import irvine.math.polynomial.Polynomial;
import irvine.math.z.Z;
import irvine.oeis.a214.A214568;

/**
 * A228601 Triangle read by rows: T(n,k) is the number of trees with n vertices and having k distinct rootings (1 &lt;= k &lt;= n).
 * @author Sean A. Irvine
 */
public class A228601 extends A214568 {

  private final Polynomial<Polynomial<Z>> mA = RING.empty();
  private int mN = 0;
  private int mK = 0;

  /** Construct the sequence. */
  public A228601() {
    mA.add(INNER_RING.zero());
    mA.add(INNER_RING.x());
  }

  protected Z a(final int p, final int k) {
    while (mA.size() <= p) {
      stepA();
    }
    return mA.coeff(p).coeff(k);
  }

  private void stepA() {
    final int n = mA.size();
    t(n, 1); // Extend mT.
    final Polynomial<Z> pair = (n & 1) == 0 ? mT.get(n / 2) : INNER_RING.zero();
    Polynomial<Z> sum = pair.substitutePower(2);
    for (int j = 1; j < n; ++j) {
      sum = INNER_RING.add(sum, INNER_RING.multiply(mT.get(j), mT.get(n - j)));
    }
    final Polynomial<Z> row = INNER_RING.empty();
    for (int k = 0; k <= n; ++k) {
      row.add(mT.get(n).coeff(k).add(pair.coeff(k)).subtract(sum.coeff(k).divide2()));
    }
    mA.add(row);
  }

  @Override
  public Z next() {
    if (++mK > mN) {
      mK = 1;
      ++mN;
    }
    return a(mN, mK);
  }
}
