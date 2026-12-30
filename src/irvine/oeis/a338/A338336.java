package irvine.oeis.a338;

import irvine.math.z.Z;
import irvine.oeis.TrianglePerimeterSum;

/**
 * A338336 Number of integer-sided disphenoids (isosceles tetrahedra) with triangle face perimeter n which can be used to build a kaleidocycle by connecting 6 congruent pieces into a cycle.
 * @author Gregory Morse
 */
public class A338336 extends TrianglePerimeterSum {

  @Override
  protected Z weight(final long a, final long b, final long c) {
    return A338334.accepts(a, b, c) ? Z.ONE : Z.ZERO;
  }
}
