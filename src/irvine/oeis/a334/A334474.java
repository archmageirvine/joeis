package irvine.oeis.a334;

import irvine.math.z.Z;
import irvine.oeis.TriangularCurve;
import irvine.oeis.triangle.UpperLeftTriangle;

/**
 * A334474
 * @author Gregory Morse
 */
public class A334474 extends UpperLeftTriangle {

  @Override
  public Z matrixElement(final int y, final int x) {
    return Z.valueOf(TriangularCurve.position(x, y));
  }
}
