package irvine.oeis;

import junit.framework.TestCase;

/**
 * Check the pair-split formula against the general exact matrix counter.
 * @author Gregory Morse
 */
public class FourColumnMarginMatrixTest extends TestCase {

  public void testPairs() {
    for (int q = 2; q <= 4; ++q) {
      final FourColumnMarginMatrix seq = new FourColumnMarginMatrix(q);
      for (int n = 1; n <= 8; ++n) {
        assertEquals(UniformMarginMatrix.count(n, 4, 4, n, q), seq.next());
      }
    }
  }
}
