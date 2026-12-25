package irvine.oeis.a187;

import irvine.math.z.Z;
import irvine.oeis.recur.RectangularDominoTilings;
import irvine.oeis.triangle.UpperLeftTriangle;

/**
 * A187617 Array T(m,n) read by antidiagonals: number of domino tilings of the 2m X 2n grid (m&gt;=0, n&gt;=0).
 * @author Gregory Morse
 */
public class A187617 extends UpperLeftTriangle {

  /** Construct the sequence. */
  public A187617() {
    super(0, 0, 0, 1);
  }

  @Override
  public Z matrixElement(final int m, final int n) {
    return RectangularDominoTilings.count(2 * m, 2 * n);
  }
}
