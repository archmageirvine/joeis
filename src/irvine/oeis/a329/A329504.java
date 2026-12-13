package irvine.oeis.a329;

import irvine.math.z.Z;
import irvine.oeis.triangle.UpperLeftTriangle;

/**
 * A329504
 * @author Gregory Morse
 */
public class A329504 extends UpperLeftTriangle {

  /** Construct the sequence. */
  public A329504() {
    super(1, 1, 0, 1);
  }

  @Override
  public Z matrixElement(final int n, final int k) {
    return k == 0 ? Z.ONE : Z.valueOf(k < n ? 4L * k : k == n ? 3L * n - 1 : 2L * n);
  }
}
