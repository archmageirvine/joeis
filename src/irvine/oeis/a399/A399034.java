package irvine.oeis.a399;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A399034 Triangle read by rows: T(n,m) = (binomial(n-1,m)/(n-1))*Sum_{j=0..m} binomial(m,j)*binomial(2*(n-m-1),m-j-1)*2^(2*n-3*m+j-1), with 1 &lt;= m &lt;= n - 1.
 * @author Gregory Morse
 */
public class A399034 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A399034() {
    super(2, 2, 1, (n, k) -> {
      final Q value = new Q(Functions.BINOMIAL.z(Z.valueOf(n).subtract(1), Z.valueOf(k)), Z.valueOf(n).subtract(1))
        .multiply(Rationals.SINGLETON.sum(0, k, j -> new Q(Functions.BINOMIAL.z(Z.valueOf(k),
        Z.valueOf(j)).multiply(Functions.BINOMIAL.z(Z.valueOf(n).subtract(k).subtract(1).multiply(2),
        Z.valueOf(k).subtract(j).subtract(1)))).multiply(new Q(Z.valueOf(2)).pow(Z.valueOf(2).multiply(n)
        .subtract(Z.valueOf(3).multiply(k)).add(j).subtract(1).longValueExact()))));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
