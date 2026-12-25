package irvine.oeis.a123;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A123160 Triangle read by rows: T(n,k) = n!*(n+k-1)!/((n-k)!*(n-1)!*(k!)^2) for 0 &lt;= k &lt;= n, with T(0,0) = 1.
 * @author Gregory Morse
 */
public class A123160 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A123160() {
    super(0, 0, 0, (n, k) -> Functions.BINOMIAL.z(Z.valueOf(n), Z.valueOf(k)).multiply(Functions.BINOMIAL.z(Z.valueOf(n).add(k).subtract(1), Z.valueOf(k))));
  }
}
