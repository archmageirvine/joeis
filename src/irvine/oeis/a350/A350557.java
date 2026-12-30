package irvine.oeis.a350;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A350557 Triangle T(n,k) read by rows with T(n,0) = (2*n)! / (2^n * n!) for n &gt;= 0 and T(n,k) = (Sum_{i=k..n} binomial(i-1,k-1) * 2^i * i! / (2*i)!) * (2*n)! / (2^n * n!) for 0 &lt; k &lt;= n.
 * @author Gregory Morse
 */
public class A350557 extends Triangle {

  @Override
  protected Z compute(final int n, final int k) {
    if (n == k) {
      return Z.ONE;
    }
    final Z t = get(n - 1, k).multiply(2L * n - 1);
    return k == 0 ? t : t.add(Binomial.binomial(n - 1, k - 1));
  }
}
