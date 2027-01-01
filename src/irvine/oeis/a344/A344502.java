package irvine.oeis.a344;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A344502 a(n) = Sum_{k=0..n} binomial(n, k)^2 * hypergeom([(k-n)/2, (k-n+1)/2], [k+2], 4).
 * @author Gregory Morse
 */
public class A344502 extends Sequence0 {

  private int mN = -1;

  @Override
  public Z next() {
    ++mN;
    Q sum = Q.ZERO;
    for (int k = 0; k <= mN; ++k) {
      Q term = Q.ONE;
      Q inner = Q.ONE;
      for (int j = 1; 2 * j <= mN - k; ++j) {
        final int r = mN - k - 2 * j;
        term = term.multiply((r + 2L) * (r + 1)).divide((long) j * (k + j + 1));
        inner = inner.add(term);
      }
      sum = sum.add(inner.multiply(Functions.BINOMIAL.z(mN, k).square()));
    }
    assert sum.isInteger();
    return sum.num();
  }
}
