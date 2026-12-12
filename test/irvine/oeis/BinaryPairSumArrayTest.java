package irvine.oeis;

import junit.framework.TestCase;

/**
 * Compare binary diagonal profiles with the independent local row transfer.
 * @author Gregory Morse
 */
public class BinaryPairSumArrayTest extends TestCase {

  public void testRectangles() {
    final BinaryPairSumArray profiles = new BinaryPairSumArray();
    final PairSumArray rows = new PairSumArray(1, false);
    for (int h = 1; h <= 8; ++h) {
      for (int w = h; w <= 12; ++w) {
        assertEquals(rows.get(h, w), profiles.get(h, w));
        assertEquals(profiles.get(h, w), profiles.get(w, h));
      }
    }
  }
}
