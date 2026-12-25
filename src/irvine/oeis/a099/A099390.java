package irvine.oeis.a099;

import irvine.math.z.Z;
import irvine.oeis.recur.RectangularDominoTilings;
import irvine.oeis.triangle.UpperLeftTriangle;

/**
 * A099390 Array T(m,n) read by antidiagonals: number of domino tilings (or dimer tilings) of the m X n grid (or m X n rectangle), for m&gt;=1, n&gt;=1.
 * @author Gregory Morse
 */
public class A099390 extends UpperLeftTriangle {

  /** Construct the sequence. */
  public A099390() {
    super(1, 1, 1, 1);
  }

  @Override
  public Z matrixElement(final int m, final int n) {
    return RectangularDominoTilings.count(m, n);
  }
}
