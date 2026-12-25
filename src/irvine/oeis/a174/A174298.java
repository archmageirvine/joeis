package irvine.oeis.a174;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A174298 Triangle T(n, k) = binomial(n, k)*( n!/k! if floor(n/2) &gt;= k otherwise n!/(n-k)! ), read by rows.
 * @author Gregory Morse
 */
public class A174298 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A174298() {
    super(0, 0, 0, (n, k) -> Binomial.binomial(n, k).multiply(Functions.FACTORIAL.z(n).divide(Functions.FACTORIAL.z(Math.min(k, n - k)))));
  }
}
