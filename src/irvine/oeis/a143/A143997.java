package irvine.oeis.a143;

import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaArray;

/**
 * A143997
 * @author Gregory Morse
 */
public class A143997 extends LambdaArray {

  /** Construct the sequence. */
  public A143997() {
    super(1, 1, 1, 1, (m, n) -> Z.valueOf(m * (long) n - m * (long) n / 4));
  }
}
