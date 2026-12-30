package irvine.oeis.a141;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A141803 Triangle read by rows derived from generalized Thue-Morse sequences.
 * @author Gregory Morse
 */
public class A141803 extends LambdaTriangle {

  /** Construct the sequence. */
  public A141803() {
    super(1, 1, 1, (n, k) -> Functions.DIGIT_SUM.z(n - k + 2, k).mod(Z.valueOf(n - k + 2)));
  }
}
