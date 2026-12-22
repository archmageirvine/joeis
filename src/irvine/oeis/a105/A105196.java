package irvine.oeis.a105;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A105196 Triangle read by rows: T(n,k) = |Stirling1(n,k)| * k^k, for 1 &lt;= k &lt;= n.
 * @author Gregory Morse
 */
public class A105196 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A105196() {
    super(1, 1, 1, (n, k) ->
      Z.valueOf(k).pow(k).multiply(Functions.STIRLING1.z(Z.valueOf(n), Z.valueOf(k)).abs()));
  }
}
