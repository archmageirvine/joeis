package irvine.oeis.a187;

import irvine.math.z.Z;
import irvine.oeis.recur.RectangularDominoTilings;
import irvine.oeis.triangle.Triangle;

/**
 * A187616 Triangle T(m,n) read by rows: number of domino tilings of the m X n grid (0 &lt;= m &lt;= n).
 * @author Gregory Morse
 */
public class A187616 extends Triangle {

  /** Construct the sequence. */
  public A187616() {
    super(0);
  }

  @Override
  protected Z compute(final int n, final int k) {
    return RectangularDominoTilings.count(n, k);
  }
}
