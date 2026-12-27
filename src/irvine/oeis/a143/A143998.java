package irvine.oeis.a143;

import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaArray;

/**
 * A143998
 * @author Gregory Morse
 */
public class A143998 extends LambdaArray {

  /** Construct the sequence. */
  public A143998() {
    super(1, 1, 1, 1, (m, n) -> Z.valueOf(m * (long) n - (m * (long) n + 3) / 4));
  }
}
