package irvine.oeis.a337;

import irvine.math.z.Z;
import irvine.oeis.TrianglePerimeterSum;

/**
 * A337086 Number of integer-sided triangles with perimeter n where the harmonic mean of the side lengths is an integer.
 * @author Gregory Morse
 */
public class A337086 extends TrianglePerimeterSum {

  @Override
  protected Z weight(final long a, final long b, final long c) {
    final Z ab = Z.valueOf(a).multiply(b);
    return ab.multiply(c).multiply(3).mod(ab.add(Z.valueOf(c).multiply(a + b))).isZero() ? Z.ONE : Z.ZERO;
  }
}
