package irvine.oeis;

import junit.framework.TestCase;

/**
 * Tests exact Fourier histograms against direct margin enumeration.
 * @author Gregory Morse
 */
public class FourierMarginHistogramTest extends TestCase {

  public void testRectanglesAndComplements() {
    for (int h = 2; h <= 4; ++h) {
      for (int w = 2; w <= 4; ++w) {
        for (int cap = 1; cap <= 3; ++cap) {
          for (int r = 0; r <= w * cap; ++r) {
            if (h * r % w == 0) {
              final int s = h * r / w;
              assertEquals(UniformMarginMatrix.count(h, w, r, s, cap), FixedWidthMarginMatrix.count(h, w, r, s, cap));
            }
          }
        }
      }
    }
  }
}
