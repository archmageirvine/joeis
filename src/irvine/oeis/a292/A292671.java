package irvine.oeis.a292;

import irvine.math.z.Z;
import irvine.oeis.GreedyMooreGrid;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A292671 Upper right triangle A(m,n) = least number of symbols required to fill a grid of size n X n row by row in the greedy way such that in no row or column or m X m square a symbol occurs more than once.
 * @author Gregory Morse
 */
public class A292671 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A292671() {
    super(1, 1, 1, (n, k) -> Z.valueOf(GreedyMooreGrid.colors(n, k)));
  }
}
