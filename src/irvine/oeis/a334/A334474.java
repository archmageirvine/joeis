package irvine.oeis.a334;

import irvine.math.z.Z;
import irvine.oeis.TriangularCurve;
import irvine.oeis.triangle.UpperLeftTriangle;

/**
 * A334474 T(n, k) is the number of steps from the point (0, 0) to the point (k, n) along the space filling curve T defined in Comments section; square array T(n, k), n, k &gt;= 0 read by antidiagonals downwards.
 * @author Gregory Morse
 */
public class A334474 extends UpperLeftTriangle {

  @Override
  public Z matrixElement(final int y, final int x) {
    return Z.valueOf(TriangularCurve.position(x, y));
  }
}
