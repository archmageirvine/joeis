package irvine.oeis.a101;

import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A101309 Matrix logarithm of A047999 (Pascal's triangle mod 2).
 * @author Gregory Morse
 */
public class A101309 extends LambdaTriangle {

  /** Construct the sequence. */
  public A101309() {
    super(0, (n, k) -> Integer.bitCount(n ^ k) == 1 ? Z.ONE : Z.ZERO);
  }
}
