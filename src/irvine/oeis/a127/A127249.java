package irvine.oeis.a127;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A127249 A product of Thue-Morse related triangles.
 * @author Gregory Morse
 */
public class A127249 extends LambdaTriangle {

  /** Construct the sequence. */
  public A127249() {
    super(0, 0, 0, (n, k) -> n.equals(k) ? Z.ONE : n - k <= 2 && Functions.THUE_MORSE.i(n) == 1 && Functions.THUE_MORSE.i(k + 1) == 1 ? Z.TWO : Z.ZERO);
  }
}
