package irvine.oeis.a140;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A140820 Triangle read by rows: T(n,k) = 1 if and only if the Gray codes for n and k have no bits in common.
 * @author Gregory Morse
 */
public class A140820 extends LambdaTriangle {

  /** Construct the sequence. */
  public A140820() {
    super(0, 0, 0, (n, k) -> Functions.GRAY_ENCODE.z(n).and(Functions.GRAY_ENCODE.z(k)).isZero() ? Z.ONE : Z.ZERO);
  }
}
