package irvine.oeis.triangle;

import irvine.math.z.Z;

/**
 * Face-coloring orbits required to use every palette color.
 * @author Gregory Morse
 */
public class SignedFaceColoringTriangle extends BaseTriangle {
  private final int mShape;
  private final SignedFaceColorings mCounts;

  /**
   * Choose the face action and symmetry statistic.
   * @param shape face action selector
   * @param mode symmetry statistic selector
   */
  protected SignedFaceColoringTriangle(final int shape, final int mode) {
    super(1, 1, 1, n -> SignedFaceColorings.faces(n + 1, shape));
    mShape = shape;
    mCounts = new SignedFaceColorings(shape, mode);
  }

  @Override
  public Z triangleElement(final int n, final int k) {
    return n < 1 || k < 1 || k > SignedFaceColorings.faces(n, mShape) ? Z.ZERO : mCounts.exactly(n, k);
  }
}
