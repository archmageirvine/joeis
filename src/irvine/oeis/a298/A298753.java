package irvine.oeis.a298;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A298753 Triangle read by rows, T(n,m) = Sum_{k=1..m} k*k!*(-1)^(m+k)*Stirling2(m,k)* C(2*n+k-2*m-1,n-m)/(n+k-m), for n &gt;= 0 and 0 &lt;= m &lt;= n.
 * @author Gregory Morse
 */
public class A298753 extends LambdaTriangle {

  /** Construct the sequence. */
  public A298753() {
    super(0, A298753::entry);
  }

  private static Z entry(final int n, final int m) {
    if (m == n) {
      return Z.ONE;
    }
    Q sum = Q.ZERO;
    for (int k = 1; k <= m; ++k) {
      final Q term = new Q(Functions.FACTORIAL.z(k).multiply(k).multiply(Functions.STIRLING2.z(m, k))
        .multiply(Binomial.binomial(2L * n + k - 2L * m - 1, n - m)), Z.valueOf(n + k - m));
      sum = ((m + k) & 1) == 0 ? sum.add(term) : sum.subtract(term);
    }
    return sum.toZ();
  }
}
