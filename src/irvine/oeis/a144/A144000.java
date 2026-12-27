package irvine.oeis.a144;

import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaArray;

/**
 * A144000
 * @author Gregory Morse
 */
public class A144000 extends LambdaArray {

  /** Construct the sequence. */
  public A144000() {
    super(1, 1, 1, 1, (m, n) -> Z.valueOf((2L * m * n + (n % 3 == 1 ? 1 : 0)) / 3));
  }
}
