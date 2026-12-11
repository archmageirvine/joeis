package irvine.oeis.a190;

import irvine.math.lattice.GridIsoscelesTriangles.Angle;
import irvine.math.lattice.GridIsoscelesTriangles.Squares;
import irvine.oeis.LambdaSequence;

/**
 * A190317 Number of acute isosceles triangles on an n X n grid.
 * @author Gregory Morse
 */
public class A190317 extends LambdaSequence {

  /** Construct the sequence. */
  public A190317() {
    super(1, new Squares(Angle.ACUTE)::count);
  }
}
