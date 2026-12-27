package irvine.oeis.a185;

import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaArray;

/**
 * A185913 Accumulation array of A185912, by antidiagonals.
 * @author Gregory Morse
 */
public class A185913 extends BoundedLambdaArray {

  /** Construct the sequence. */
  public A185913() {
    super(1, 1, 1, -1, (n, k) -> Z.valueOf(n).multiply(n + 1L).multiply(k).multiply(k + 1L).multiply(Z.valueOf(n).multiply(n + 3L).add(2L * k)).divide(24));
  }
}
