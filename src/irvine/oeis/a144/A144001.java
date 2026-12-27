package irvine.oeis.a144;

import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaArray;

/**
 * A144001
 * @author Gregory Morse
 */
public class A144001 extends LambdaArray {

  /** Construct the sequence. */
  public A144001() {
    super(1, 1, 1, 1, (m, n) -> Z.valueOf(m * (long) n - (2L * m * n + (n % 3 == 1 ? 1 : 0)) / 3));
  }
}
