package irvine.oeis.a103;

import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaArray;

/**
 * A103582 Binary array below read by downward antidiagonals.
 * @author Gregory Morse
 */
public class A103582 extends LambdaArray {

  /** Construct the sequence. */
  public A103582() {
    super(0, 0, 0, -1, (n, k) -> n >= Integer.SIZE || (k & (1 << n)) == 0 ? Z.ONE : Z.ZERO);
  }
}
