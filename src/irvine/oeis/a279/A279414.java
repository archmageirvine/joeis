package irvine.oeis.a279;

import irvine.math.lattice.GridIsoscelesTriangles.Angle;
import irvine.math.lattice.GridIsoscelesTriangles.Squares;
import irvine.oeis.LambdaSequence;

/**
 * A279414 a(n) is the total number of isosceles triangles having a bounding box n X k where k is in the range 1 to n inclusive.
 * @author Gregory Morse
 */
public class A279414 extends LambdaSequence {

  /** Construct the sequence. */
  public A279414() {
    super(1, new Squares(Angle.ANY)::boundingRowSum);
  }
}
