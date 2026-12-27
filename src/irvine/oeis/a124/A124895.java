package irvine.oeis.a124;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A124895 Triangle read by rows, 1 &lt;= k &lt;= n: T(n,k) = mu(n^2 + k^2) with mu = A008683.
 * @author Gregory Morse
 */
public class A124895 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A124895() {
    super(1, 1, 1, (n, k) -> Functions.MOBIUS.z(Z.valueOf(n).square().add(Z.valueOf(k).square())));
  }
}
