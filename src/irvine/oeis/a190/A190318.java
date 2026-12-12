package irvine.oeis.a190;

import irvine.math.lattice.GridIsoscelesTriangles.Angle;
import irvine.math.lattice.GridIsoscelesTriangles.Squares;
import irvine.oeis.LambdaSequence;

/**
 * A190318 Number of obtuse isosceles triangles on an n X n grid.
 * @author Gregory Morse
 */
public class A190318 extends LambdaSequence {

  /** Construct the sequence. */
  public A190318() {
    super(1, new Squares(Angle.OBTUSE)::count);
  }
}
