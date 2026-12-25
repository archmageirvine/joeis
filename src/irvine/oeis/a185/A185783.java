package irvine.oeis.a185;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaArray;

/**
 * A185783 Second accumulation array of A185780, by antidiagonals.
 * @author Gregory Morse
 */
public class A185783 extends BoundedLambdaArray {

  /** Construct the sequence. */
  public A185783() {
    super(1, 1, 1, -1, (n, k) -> new Q(Functions.BINOMIAL.z(Z.valueOf(k).add(2), Z.valueOf(3)).multiply(Functions.BINOMIAL.z(Z.valueOf(n).add(1), Z.valueOf(2))).multiply(Z.valueOf(k).multiply(n).subtract(n).add(Z.valueOf(2).multiply(k)).add(4)), 6).toZ());
  }
}
