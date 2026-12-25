package irvine.oeis.triangle;

import irvine.math.z.Z;

/**
 * Simplex face-coloring counts by dimension and palette size.
 * @author Gregory Morse
 */
public class SimplexFaceColoringArray extends LambdaArray {
  private final SimplexFaceColoringCounts mCounts;

  /**
   * Choose the symmetry statistic.
   * @param mode symmetry statistic selector
   */
  protected SimplexFaceColoringArray(final int mode) {
    this(new SimplexFaceColoringCounts(mode));
  }

  private SimplexFaceColoringArray(final SimplexFaceColoringCounts counts) {
    super(2, 1, 1, -1, (n, k) -> counts.atMost(n + 1, k));
    mCounts = counts;
  }

  @Override
  public Z a(final long n, final long k) {
    return n < 2 || k < 1 ? Z.ZERO : mCounts.atMost(Math.toIntExact(n), Math.toIntExact(k));
  }

  @Override
  public int[] getOrigin() {
    return new int[] {2, 1, -1};
  }
}
