package irvine.oeis.a308;

import irvine.math.z.Z;
import irvine.oeis.TrianglePerimeterSum;

/**
 * A308166 Number of integer-sided triangles with perimeter n such that the smallest side divides the largest.
 * @author Gregory Morse
 */
public class A308166 extends TrianglePerimeterSum {

  @Override
  protected Z weight(final long a, final long b, final long c) {
    return c % a == 0 ? Z.ONE : Z.ZERO;
  }
}
