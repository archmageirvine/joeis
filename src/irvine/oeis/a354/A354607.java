package irvine.oeis.a354;

import irvine.math.z.Binomial;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.a054.A054946;
import irvine.oeis.triangle.Triangle;

/**
 * A354607 Triangular array read by rows:  T(n,k) is the number of labeled tournaments on [n] that have exactly k irreducible (strongly connected) components, n &gt;= 0, 0 &lt;= k &lt;= n.
 * @author Gregory Morse
 */
public class A354607 extends Triangle {

  private final A054946 mStrong = new A054946();

  @Override
  protected Z compute(final int n, final int k) {
    if (k == 0) {
      return n == 0 ? Z.ONE : Z.ZERO;
    }
    // Choose the first strong component in the unique topological order.
    return Integers.SINGLETON.sum(1, n - k + 1, j -> Binomial.binomial(n, j).multiply(mStrong.a(j)).multiply(get(n - j.intValue(), k - 1)));
  }
}
