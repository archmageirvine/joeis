package irvine.oeis.a156;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A156861 Triangle read by rows: T(n, k) = 2^k - binomial(n, k+1).
 * @author Gregory Morse
 */
public class A156861 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A156861() {
    super(0, 0, 0, (n, k) ->
      Z.ONE.shiftLeft(k).subtract(Functions.BINOMIAL.z(Z.valueOf(n), Z.valueOf(k).add(1))));
  }
}
