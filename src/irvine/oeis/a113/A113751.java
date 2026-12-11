package irvine.oeis.a113;

import irvine.math.lattice.GridDiagonalRectangles;
import irvine.oeis.LambdaSequence;

/**
 * A113751 Number of diagonal rectangles with corners on an n X n grid of points.
 * @author Gregory Morse
 */
public class A113751 extends LambdaSequence {

  /** Construct the sequence. */
  public A113751() {
    super(1, new GridDiagonalRectangles()::count);
  }
}
