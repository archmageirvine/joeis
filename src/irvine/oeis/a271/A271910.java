package irvine.oeis.a271;

import irvine.math.lattice.GridIsoscelesTriangles.Angle;
import irvine.math.lattice.GridIsoscelesTriangles.Rectangles;
import irvine.oeis.triangle.LambdaArray;

/**
 * A271910 Array read by antidiagonals: T(n,k) = number of ways to choose 3 distinct points from an n X k rectangular grid so that they form an isosceles triangle.
 * @author Gregory Morse
 */
public class A271910 extends LambdaArray {

  /** Construct the sequence. */
  public A271910() {
    super(1, 1, 1, -1, new Rectangles(Angle.ANY, false)::count);
  }
}
