package irvine.oeis.a094;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A094485 T(n, k) = Stirling1(n+1, k) - Stirling1(n, k-1), for 1 &lt;= k &lt;= n. Triangle read by rows.
 * @author Gregory Morse
 */
public class A094485 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A094485() {
    super(1, 1, 1, (n, k) ->
      Functions.STIRLING1.z(Z.valueOf(n).add(1), Z.valueOf(k))
        .subtract(Functions.STIRLING1.z(Z.valueOf(n), Z.valueOf(k).subtract(1))));
  }
}
