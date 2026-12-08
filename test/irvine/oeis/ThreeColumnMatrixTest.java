package irvine.oeis;

import java.util.function.Function;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Compare the three-column coefficient recurrence with the uniform margin counter.
 * @author Gregory Morse
 */
public class ThreeColumnMatrixTest extends TestCase {

  public void testFixedMargins() {
    for (int q = 1; q <= 3; ++q) {
      for (int r = 0; r <= 3 * q; ++r) {
        final ThreeColumnMatrix matrix = new ThreeColumnMatrix(q, r);
        for (int h = 1; h <= 10; ++h) {
          if (h * r % 3 == 0) {
            final int c = h * r / 3;
            assertEquals(UniformMarginMatrix.count(h, 3, r, c, q), matrix.count(h, c));
          }
        }
      }
    }
  }

  public void testEqualMarginsAndReset() {
    for (int q = 0; q <= 3; ++q) {
      final Function<Long, Z> fast = EqualMarginMatrix.threeColumns(q);
      for (long h = 0; h <= 12; ++h) {
        assertEquals(EqualMarginMatrix.count((int) h, 3, q), fast.apply(h));
      }
      assertEquals(EqualMarginMatrix.count(3, 3, q), fast.apply(3L));
      assertEquals(EqualMarginMatrix.count(9, 3, q), fast.apply(9L));
    }
  }
}
