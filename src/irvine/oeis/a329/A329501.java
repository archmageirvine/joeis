package irvine.oeis.a329;

import irvine.math.z.Z;
import irvine.oeis.CoordinationTorus;
import irvine.oeis.triangle.UpperLeftTriangle;

/**
 * A329501
 * @author Gregory Morse
 */
public class A329501 extends UpperLeftTriangle {

  /** Construct the sequence. */
  public A329501() {
    super(1, 1, 0, 1);
  }

  @Override
  public Z matrixElement(final int n, final int k) {
    return k == 0 ? Z.ONE : Z.valueOf(2 * Math.min(n, 2L * k - 1) + CoordinationTorus.cycle(n, k));
  }
}
