package irvine.oeis.a187;

import irvine.math.z.Z;
import irvine.oeis.recur.RectangularDominoTilings;
import irvine.oeis.triangle.UpperLeftTriangle;

/**
 * A187596 Array T(m,n) read by antidiagonals: number of domino tilings of the m X n grid (m&gt;=0, n&gt;=0).
 * @author Gregory Morse
 */
public class A187596 extends UpperLeftTriangle {

  /** Construct the sequence. */
  public A187596() {
    super(0, 0, 0, 1);
  }

  @Override
  public Z matrixElement(final int m, final int n) {
    return RectangularDominoTilings.count(m, n);
  }
}
