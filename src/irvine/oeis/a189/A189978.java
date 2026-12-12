package irvine.oeis.a189;

import irvine.math.lattice.GridIsoscelesTriangles;
import irvine.math.lattice.GridIsoscelesTriangles.Angle;
import irvine.oeis.LambdaSequence;

/**
 * A189978 Number of isosceles triangles, distinct up to congruence, on an n X n grid (or geoboard).
 * @author Gregory Morse
 */
public class A189978 extends LambdaSequence {

  /** Construct the sequence. */
  public A189978() {
    super(1, n -> GridIsoscelesTriangles.congruences(n, Angle.ANY));
  }
}
