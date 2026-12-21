package irvine.oeis.a210;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A210587 Triangle T(n,k) read by rows: T(n,k) is the number of unrooted hypertrees on n labeled vertices with k hyperedges, n &gt;= 2, 1 &lt;= k &lt;= n-1.
 * @author Gregory Morse
 */
public class A210587 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A210587() {
    super(2, 2, 1, (n, k) ->
      Z.valueOf(n).pow(Z.valueOf(k).subtract(1)).multiply(Functions.STIRLING2.z(Z.valueOf(n).subtract(1),
        Z.valueOf(k))));
  }
}
