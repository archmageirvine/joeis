package irvine.oeis.a185;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaArray;

/**
 * A185912 Accumulation array of A185910; by antidiagonals.
 * @author Gregory Morse
 */
public class A185912 extends BoundedLambdaArray {

  /** Construct the sequence. */
  public A185912() {
    super(1, 1, 1, -1, (n, k) -> new Q(Z.valueOf(k).multiply(n), 6).multiply(Z.valueOf(n).pow(2).multiply(2).add(Z.valueOf(3).multiply(n)).add(Z.valueOf(3).multiply(k)).subtract(2)).toZ());
  }
}
