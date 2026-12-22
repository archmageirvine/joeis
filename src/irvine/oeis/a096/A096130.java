package irvine.oeis.a096;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A096130 Triangle read by rows: T(n,k) = binomial(k*n,n), 1 &lt;= k &lt;= n.
 * @author Gregory Morse
 */
public class A096130 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A096130() {
    super(1, 1, 1, (n, k) -> Functions.BINOMIAL.z(Z.valueOf(k).multiply(n), Z.valueOf(n)));
  }
}
