package irvine.oeis.a106;

import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A106262 An invertible triangle of remainders of 2^n.
 * @author Gregory Morse
 */
public class A106262 extends LambdaTriangle {

  /** Construct the sequence. */
  public A106262() {
    super(0, (n, k) -> Z.TWO.modPow(n - k, k + 2L));
  }
}
