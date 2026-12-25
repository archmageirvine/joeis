package irvine.oeis.a185;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaArray;

/**
 * A185874 Second accumulation array of A051340, by antidiagonals.
 * @author Gregory Morse
 */
public class A185874 extends BoundedLambdaArray {

  /** Construct the sequence. */
  public A185874() {
    super(1, 1, 1, -1, (n, k) -> new Q(Z.valueOf(k).multiply(n).multiply(Z.valueOf(n).add(1)).multiply(Z.valueOf(2).multiply(n).add(Z.valueOf(3).multiply(k)).add(1)), 12).toZ());
  }
}
