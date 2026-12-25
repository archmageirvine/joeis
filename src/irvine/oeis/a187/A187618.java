package irvine.oeis.a187;

import irvine.math.z.Z;
import irvine.oeis.recur.RectangularDominoTilings;
import irvine.oeis.triangle.Triangle;

/**
 * A187618 Triangle T(m,n) read by rows: number of domino tilings of the 2m X 2n grid (0 &lt;= m &lt;= n).
 * @author Gregory Morse
 */
public class A187618 extends Triangle {

  /** Construct the sequence. */
  public A187618() {
    super(0);
  }

  @Override
  protected Z compute(final int n, final int k) {
    return RectangularDominoTilings.count(2 * n, 2 * k);
  }
}
