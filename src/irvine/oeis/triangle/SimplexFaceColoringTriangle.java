package irvine.oeis.triangle;

import irvine.math.z.Binomial;
import irvine.math.z.Z;

/**
 * Counts simplex face-coloring orbits using every palette color.
 * @author Gregory Morse
 */
public class SimplexFaceColoringTriangle extends BaseTriangle {
  private final SimplexFaceColoringCounts mCounts;

  /**
   * Choose the symmetry statistic.
   * @param mode symmetry statistic selector
   */
  protected SimplexFaceColoringTriangle(final int mode) {
    super(2, 2, 1, n -> Binomial.binomial(n + 3L, 3).intValueExact());
    mCounts = new SimplexFaceColoringCounts(mode);
  }

  @Override
  public Z triangleElement(final int n, final int k) {
    return n < 2 || k < 1 || Binomial.binomial(n + 1L, 3).compareTo(k) < 0 ? Z.ZERO : mCounts.exactly(n, k);
  }
}
