package irvine.oeis.a174;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A174093 Triangle T(n, k) = binomial(n-k+1, k) + binomial(k+1, n-k) with T(0,0) = T(1, 0) = T(1, 1) = 1, read by rows.
 * @author Gregory Morse
 */
public class A174093 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A174093() {
    super(0, 0, 0, (n, k) ->
      (Z.valueOf(n).equals(Z.ZERO) || Z.valueOf(n).equals(Z.ONE)) ? Z.ONE : Functions.BINOMIAL.z(Z.valueOf(n).subtract(k).add(1), Z.valueOf(k)).add(Functions.BINOMIAL.z(Z.valueOf(k).add(1), Z.valueOf(n).subtract(k))));
  }
}
