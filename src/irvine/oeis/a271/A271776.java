package irvine.oeis.a271;

import irvine.math.z.Binomial;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A271776 Triangle T(n,m) = Sum_{k=0..m} (-1)^(m-k)*binomial(m,k)*binomial(n-m+k-1,m-1)*binomial(2*n-3*m+k-1,n-m), T(n,n)=1.
 * @author Gregory Morse
 */
public class A271776 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A271776() {
    super(1, 1, 1, (n, m) -> n.equals(m) ? Z.ONE : Integers.SINGLETON.sum(0, m, k -> Z.NEG_ONE.pow(m - k)
      .multiply(Binomial.binomial(m, k)).multiply(Binomial.binomial(n - m + k - 1, m - 1))
      .multiply(Binomial.binomial(2L * n - 3L * m + k - 1, n - m))));
  }
}
