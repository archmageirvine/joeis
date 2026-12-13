package irvine.oeis.a350;

import irvine.math.z.Z;
import irvine.oeis.FibbinaryMotifs;
import irvine.oeis.ZippingPerimeter;
import junit.framework.TestCase;

/**
 * Tests for the frontier enumeration of zipping motifs.
 * @author Gregory Morse
 */
public class FibbinaryMotifsTest extends TestCase {

  public void testBoundary() {
    assertEquals(192, ZippingPerimeter.patchCount());
    final int[] in = FibbinaryMotifs.boundary(9, (1L << 4) | (1L << 2));
    final StringBuilder pattern = new StringBuilder();
    for (int k = 0; k < 9; ++k) {
      pattern.append("BRTL".charAt(Integer.numberOfTrailingZeros(in[72 + k])));
    }
    assertEquals("RTLBRTLBB", pattern.toString());
    ZippingPerimeter.verifiedChoices(17, 0b101010100);
  }

  public void testTwoModes() {
    assertEquals(Z.valueOf(660), FibbinaryMotifs.oneMode(9, 1L << 4));
    assertEquals(Z.valueOf(9441), FibbinaryMotifs.oneMode(9, (1L << 4) | (1L << 2)));
  }

  public void testSmallCounts() {
    final A350148 seq = new A350148();
    for (final long expected : new long[] {1, 0, 1, 7, 10101, 20305328}) {
      assertEquals(Z.valueOf(expected), seq.next());
    }
  }
}
