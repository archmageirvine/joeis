package irvine.oeis.a143;

import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaArray;

/**
 * A143104 Infinite Redheffer matrix read by upwards antidiagonals.
 * @author Gregory Morse
 */
public class A143104 extends LambdaArray {

  /** Construct the sequence. */
  public A143104() {
    super(1, 1, 1, 1, (n, k) -> k == 1 || k % n == 0 ? Z.ONE : Z.ZERO);
  }
}
