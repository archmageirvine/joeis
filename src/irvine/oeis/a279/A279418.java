package irvine.oeis.a279;

import irvine.math.lattice.GridIsoscelesTriangles.Angle;
import irvine.math.lattice.GridIsoscelesTriangles.Rectangles;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A279418 Triangle read by rows: T(n,k), n&gt;=k&gt;=1, is the number of acute isosceles triangles with integer coordinates that have a bounding box of size n X k.
 * @author Gregory Morse
 */
public class A279418 extends LambdaTriangle {

  /** Construct the sequence. */
  public A279418() {
    super(1, 1, 1, new Rectangles(Angle.ACUTE, true)::count);
  }
}
