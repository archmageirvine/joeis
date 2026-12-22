package irvine.oeis.a140;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaArray;

/**
 * A140765 Array T(n,k) = binomial(k+2, k-1) + n*binomial(k+2, k) read by antidiagonals.
 * @author Gregory Morse
 */
public class A140765 extends BoundedLambdaArray {

  /** Construct the sequence. */
  public A140765() {
    super(0, 0, 0, 1, (n, k) ->
      Functions.BINOMIAL.z(Z.valueOf(k).add(2), Z.valueOf(k).subtract(1))
        .add(Functions.BINOMIAL.z(Z.valueOf(k).add(2), Z.valueOf(k)).multiply(n)));
  }
}
