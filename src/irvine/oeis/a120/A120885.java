package irvine.oeis.a120;

import irvine.math.z.Z;
import irvine.oeis.triangle.BaseTriangle;

/**
 * A120885 Triangle read by rows where t(n,m) = ceiling(n/m).
 * @author Gregory Morse
 */
public class A120885 extends BaseTriangle {

  /** Construct the sequence. */
  public A120885() {
    super(1, 1, 1);
  }

  @Override
  public Z triangleElement(final int n, final int k) {
    return Z.valueOf((n - 1) / k + 1);
  }
}
