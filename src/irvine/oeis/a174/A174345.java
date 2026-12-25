package irvine.oeis.a174;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A174345 Triangle T(n, k) = (1/k)*binomial(n-1, k-1)*binomial(n, k-1)*2^(k-1) if floor(n/2) &gt;= k, otherwise (1/k)*binomial(n-1, k-1)*binomial(n, k-1)*2^(n-k), read by rows.
 * @author Gregory Morse
 */
public class A174345 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A174345() {
    super(1, 1, 1, (n, k) -> Binomial.binomial(n - 1, k - 1).multiply(Binomial.binomial(n, k - 1)).divide(k).multiply(Z.TWO.pow(Math.min(k - 1, n - k))));
  }
}
