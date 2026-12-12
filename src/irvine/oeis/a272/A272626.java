package irvine.oeis.a272;

import irvine.math.lattice.GridIsoscelesTriangles.Angle;
import irvine.math.lattice.GridIsoscelesTriangles.Rectangles;
import irvine.oeis.triangle.LambdaArray;

/**
 * A272626 Array read by antidiagonals: T(n,k) = number of ways to choose 3 distinct points from an n X k rectangular grid so that they form a right isosceles triangle of nonzero area.
 * @author Gregory Morse
 */
public class A272626 extends LambdaArray {

  /** Construct the sequence. */
  public A272626() {
    super(1, 1, 1, -1, new Rectangles(Angle.RIGHT, false)::count);
  }
}
