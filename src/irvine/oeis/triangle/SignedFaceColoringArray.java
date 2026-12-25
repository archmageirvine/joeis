package irvine.oeis.triangle;

import irvine.math.z.Z;

/**
 * Face-coloring orbits by dimension and palette size.
 * @author Gregory Morse
 */
public class SignedFaceColoringArray extends LambdaArray {
  private final int mFirst;
  private final SignedFaceColorings mCounts;

  /**
   * Choose the first dimension and the face-coloring statistic.
   * @param first first dimension and offset
   * @param shape face action selector
   * @param mode symmetry statistic selector
   */
  protected SignedFaceColoringArray(final int first, final int shape, final int mode) {
    this(first, new SignedFaceColorings(shape, mode));
  }

  private SignedFaceColoringArray(final int first, final SignedFaceColorings counts) {
    super(first, 1, 1, -1, (n, k) -> counts.atMost(n + first - 1, k));
    mFirst = first;
    mCounts = counts;
  }

  @Override
  public Z a(final long n, final long k) {
    return n < mFirst || k < 1 ? Z.ZERO : mCounts.atMost(Math.toIntExact(n), Math.toIntExact(k));
  }

  @Override
  public int[] getOrigin() {
    return new int[] {mFirst, 1, -1};
  }
}
