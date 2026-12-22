package irvine.oeis.a103;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A103245 Triangle read by rows: T(n,k) = binomial(2n+1, n-k)*Fibonacci(2k+1), 0 &lt;= k &lt;= n.
 * @author Gregory Morse
 */
public class A103245 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A103245() {
    super(0, 0, 0, (n, k) ->
      Functions.BINOMIAL.z(Z.TWO.multiply(n).add(1), Z.valueOf(n).subtract(k))
        .multiply(Functions.FIBONACCI.z(Z.TWO.multiply(k).add(1))));
  }
}
