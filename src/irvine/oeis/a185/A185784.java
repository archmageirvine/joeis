package irvine.oeis.a185;

import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaArray;

/**
 * A185784 Accumulation array of A107985, by antidiagonals.
 * @author Gregory Morse
 */
public class A185784 extends BoundedLambdaArray {

  /** Construct the sequence. */
  public A185784() {
    super(1, 1, 1, -1, (n, k) -> Z.valueOf(n).multiply(n + 1L).multiply(k).multiply(k + 1L).multiply(n + (long) k + 1).divide(12));
  }
}
