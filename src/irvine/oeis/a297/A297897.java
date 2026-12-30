package irvine.oeis.a297;

import irvine.math.z.Binomial;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A297897 Triangular array read by row: T(m,n) = number of ways to obtain a single sphere by gluing the (labeled) sides of a (2m+1)-gon and a (2n+1)-gon, m &gt;= n &gt;= 0.
 * @author Gregory Morse
 */
public class A297897 extends LambdaTriangle {

  /** Construct the sequence. */
  public A297897() {
    super(0, (n, k) -> Binomial.binomial(2L * n + 1, n).multiply(Binomial.binomial(2L * k + 1, k))
      .multiply(2L * n * k + n + k + 1).divide(n + k + 1L));
  }
}
