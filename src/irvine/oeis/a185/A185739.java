package irvine.oeis.a185;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaArray;

/**
 * A185739 Accumulation array of A185738, by antidiagonals.
 * @author Gregory Morse
 */
public class A185739 extends BoundedLambdaArray {

  /** Construct the sequence. */
  public A185739() {
    super(1, 1, 1, -1, (n, k) -> new Q(k, 2).multiply(Z.ONE.shiftLeft(n).subtract(1).multiply(4).add(Z.valueOf(k).subtract(3).multiply(n))).toZ());
  }
}
