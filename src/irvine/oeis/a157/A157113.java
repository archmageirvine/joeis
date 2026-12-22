package irvine.oeis.a157;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A157113 Triangle, read by rows, T(n,k) = binomial(n*(n-k)*k, k) + binomial(n*(n-k)*k, n -k).
 * @author Gregory Morse
 */
public class A157113 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A157113() {
    super(0, 0, 0, (n, k) ->
      Functions.BINOMIAL.z(Z.valueOf(n).subtract(k).multiply(n).multiply(k), Z.valueOf(k))
        .add(Functions.BINOMIAL.z(Z.valueOf(n).subtract(k).multiply(n).multiply(k), Z.valueOf(n)
        .subtract(k))));
  }
}
