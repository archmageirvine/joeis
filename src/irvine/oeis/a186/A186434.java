package irvine.oeis.a186;

import irvine.math.lattice.GridIsoscelesTriangles.Angle;
import irvine.math.lattice.GridIsoscelesTriangles.Squares;
import irvine.oeis.LambdaSequence;

/**
 * A186434 Number of isosceles triangles that can be formed from the n^2 points of n X n grid of points (or geoboard).
 * @author Gregory Morse
 */
public class A186434 extends LambdaSequence {

  /** Construct the sequence. */
  public A186434() {
    super(1, new Squares(Angle.ANY)::count);
  }
}
