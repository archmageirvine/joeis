package irvine.oeis.a370;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A370258 Triangle read by rows: T(n, k) = binomial(n, k)*binomial(2*n+k, k), 0 &lt;= k &lt;= n.
 * @author Gregory Morse
 */
public class A370258 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A370258() {
    super(0, 0, 0, (n, k) ->
      Functions.BINOMIAL.z(Z.valueOf(n), Z.valueOf(k)).multiply(Functions.BINOMIAL.z(Z.TWO.multiply(n)
        .add(k), Z.valueOf(k))));
  }
}
