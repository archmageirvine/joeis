package irvine.oeis.a120;

import irvine.math.z.Z;
import irvine.oeis.triangle.BaseTriangle;

/**
 * A120111 Bi-diagonal inverse matrix of A120108.
 * @author Gregory Morse
 */
public class A120111 extends BaseTriangle {

  private final A120108 mTriangle = new A120108();

  /** Construct the sequence. */
  public A120111() {
    super(0, 0, 0);
  }

  @Override
  public Z triangleElement(final int n, final int k) {
    return n == k ? Z.ONE : k == n - 1 ? mTriangle.triangleElement(n, k).negate() : Z.ZERO;
  }
}
