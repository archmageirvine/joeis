package irvine.oeis.a225;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A225419 Triangle read by rows: T(n,k) (0 &lt;= k &lt;= n) = binomial(2*n+2,k).
 * @author Gregory Morse
 */
public class A225419 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A225419() {
    super(0, 0, 0, (n, k) -> Functions.BINOMIAL.z(Z.TWO.multiply(n).add(2), Z.valueOf(k)));
  }
}
