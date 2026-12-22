package irvine.oeis.a113;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A113793 Triangle read by rows: T(n,m) = phi(n - m + 1) * phi(m), n &gt;= 1, m &gt;= 1.
 * @author Gregory Morse
 */
public class A113793 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A113793() {
    super(1, 0, 0, (n, k) ->
      Functions.PHI.z(Z.valueOf(n).subtract(k).add(1)).multiply(Functions.PHI.z(Z.valueOf(k).add(1))));
  }
}
