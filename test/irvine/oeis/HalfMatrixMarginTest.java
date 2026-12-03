package irvine.oeis;

import junit.framework.TestCase;

/**
 * Check half-matrix counts, including odd heights and nontrivial orbit sizes.
 * @author Gregory Morse
 */
public class HalfMatrixMarginTest extends TestCase {

  public void testHalves() {
    for (final int width : new int[] {5, 6, 7}) {
      final int scale = width == 6 ? 3 : width;
      for (int bound = 2; bound <= 4; ++bound) {
        final HalfMatrixMargin seq = new HalfMatrixMargin(bound, scale, width);
        for (int n = 1; n <= 3; ++n) {
          assertEquals(UniformMarginMatrix.count(scale * n, width, 4, 4 * scale * n / width, bound), seq.next());
        }
      }
    }
  }
}
