package irvine.oeis.a091;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A091811 Array read by rows: T(n,k) = binomial(n+k-2,k-1)*binomial(2*n-1,n-k).
 * @author Gregory Morse
 */
public class A091811 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A091811() {
    super(1, 1, 1, (n, k) ->
      Functions.BINOMIAL.z(Z.valueOf(n).add(k).subtract(2), Z.valueOf(k).subtract(1))
        .multiply(Functions.BINOMIAL.z(Z.TWO.multiply(n).subtract(1), Z.valueOf(n).subtract(k))));
  }
}
