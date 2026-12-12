package irvine.oeis;

import junit.framework.TestCase;

/**
 * Compare diagonal profiles with the independent local row transfer.
 * @author Gregory Morse
 */
public class MonotonePairSumArrayTest extends TestCase {

  public void testRectangles() {
    for (int q = 2; q <= 6; ++q) {
      final PairSumArray row = new PairSumArray(q - 1, false);
      final MonotonePairSumArray diagonal = new MonotonePairSumArray(q - 1);
      for (int h = 2; h <= 5; ++h) {
        for (int w = h; w <= 9; ++w) {
          assertEquals(row.get(h, w), diagonal.get(h, w));
          assertEquals(diagonal.get(h, w), diagonal.get(w, h));
        }
      }
    }
  }
}
