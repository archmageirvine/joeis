package irvine.oeis.a235;

import irvine.math.z.Z;
import irvine.oeis.CompositionPartProfile;
import irvine.oeis.DistinctCompositionCounts;
import irvine.oeis.triangle.BaseTriangle;

/**
 * A235998 Compositions by their number of distinct parts.
 * @author Gregory Morse
 */
public class A235998 extends BaseTriangle {

  private final CompositionPartProfile mCounts = new CompositionPartProfile(false);

  /** Construct the triangle. */
  public A235998() {
    super(1, 1, 1, n -> (int) DistinctCompositionCounts.maxLength(n + 1L));
  }

  @Override
  public Z triangleElement(final int n, final int k) {
    return mCounts.count(n, k);
  }
}
