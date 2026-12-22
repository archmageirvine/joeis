package irvine.oeis.a185;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A185342 Triangle of successive recurrences in columns of A117317(n).
 * @author Gregory Morse
 */
public class A185342 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A185342() {
    super(0, 1, 1, (n, k) ->
      Functions.BINOMIAL.z(Z.valueOf(n), Z.valueOf(k)).multiply(-1).multiply(Z.valueOf(-2).pow(k)));
  }
}
