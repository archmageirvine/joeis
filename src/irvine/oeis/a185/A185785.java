package irvine.oeis.a185;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaArray;

/**
 * A185785 Second accumulation array of A107985, by antidiagonals.
 * @author Gregory Morse
 */
public class A185785 extends BoundedLambdaArray {

  /** Construct the sequence. */
  public A185785() {
    super(1, 1, 1, 1, (n, k) -> new Q(Functions.BINOMIAL.z(Z.valueOf(k).add(2), Z.valueOf(3)).multiply(Functions.BINOMIAL.z(Z.valueOf(n).add(2), Z.valueOf(3))).multiply(Z.valueOf(n).add(k).add(2)), 4).toZ());
  }
}
