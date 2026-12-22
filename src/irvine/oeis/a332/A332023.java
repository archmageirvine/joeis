package irvine.oeis.a332;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A332023 T(n, k) = binomial(n+2, 3) + binomial(k+1, 2) + binomial(k, 1). Triangle read by rows, T(n, k) for 0 &lt;= k &lt;= n.
 * @author Gregory Morse
 */
public class A332023 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A332023() {
    super(0, 0, 0, (n, k) ->
      Functions.BINOMIAL.z(Z.valueOf(n).add(2), Z.THREE).add(Functions.BINOMIAL.z(Z.valueOf(k).add(1),
        Z.TWO)).add(Functions.BINOMIAL.z(Z.valueOf(k), Z.ONE)));
  }
}
