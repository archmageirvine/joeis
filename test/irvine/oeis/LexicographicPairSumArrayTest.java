package irvine.oeis;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Compare the column contraction with the explicit pair-of-rows transfer.
 * @author Gregory Morse
 */
public class LexicographicPairSumArrayTest extends TestCase {

  public void testRectangles() {
    for (int q = 2; q <= 6; ++q) {
      final PairSumArray explicit = new PairSumArray(q - 1, true);
      final LexicographicPairSumArray fast = new LexicographicPairSumArray(q - 1);
      for (int w = 1; w <= (q <= 3 ? 5 : 4); ++w) {
        for (int h = w; h <= 8; ++h) {
          final Z count = explicit.get(h, w);
          assertEquals(count, fast.get(h, w));
          assertEquals(count, fast.get(w, h));
        }
      }
    }
  }
}
