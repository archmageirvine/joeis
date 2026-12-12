package irvine.oeis.a190;

import irvine.math.lattice.GridIsoscelesTriangles;
import irvine.math.lattice.GridIsoscelesTriangles.Angle;
import irvine.oeis.LambdaSequence;

/**
 * A190310 Number of obtuse isosceles triangles, distinct up to congruence, on an n X n grid (or geoboard).
 * @author Gregory Morse
 */
public class A190310 extends LambdaSequence {

  /** Construct the sequence. */
  public A190310() {
    super(1, n -> GridIsoscelesTriangles.congruences(n, Angle.OBTUSE));
  }
}
