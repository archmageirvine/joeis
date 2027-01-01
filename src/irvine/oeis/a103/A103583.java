package irvine.oeis.a103;

import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaArray;

/**
 * A103583 Same as A103582, but read antidiagonals in upward direction.
 * @author Gregory Morse
 */
public class A103583 extends LambdaArray {

  /** Construct the sequence. */
  public A103583() {
    super(0, 0, 0, 1, (n, k) -> n >= Integer.SIZE || (k & (1 << n)) == 0 ? Z.ONE : Z.ZERO);
  }
}
