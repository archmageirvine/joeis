package irvine.oeis.a143;

import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaArray;

/**
 * A143999
 * @author Gregory Morse
 */
public class A143999 extends LambdaArray {

  /** Construct the sequence. */
  public A143999() {
    super(1, 1, 1, 1, (m, n) -> Z.valueOf((m * (long) n + 3) / 4));
  }
}
