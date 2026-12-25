package irvine.oeis.a185;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaArray;

/**
 * A185781 Accumulation array of A185780, by antidiagonals.
 * @author Gregory Morse
 */
public class A185781 extends BoundedLambdaArray {

  /** Construct the sequence. */
  public A185781() {
    super(1, 1, 1, -1, (n, k) -> new Q(Z.valueOf(k).add(1).multiply(k).multiply(n).multiply(Z.valueOf(k).multiply(n).subtract(n).add(k).add(2)), 6).toZ());
  }
}
