package irvine.oeis.a102;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A102716 Triangle read by rows: T(n,k) = sigma(binomial(n,k)) (0 &lt;= k &lt;= n), where sigma(m) is the sum of the positive divisors of m.
 * @author Gregory Morse
 */
public class A102716 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A102716() {
    super(0, 0, 0, (n, k) -> Functions.SIGMA.z(1, Functions.BINOMIAL.z(Z.valueOf(n), Z.valueOf(k))));
  }
}
