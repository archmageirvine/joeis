package irvine.oeis;

import irvine.math.graph.HyperbolicCoreCorrection;
import irvine.math.graph.HyperbolicTiling;
import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Check the exceptional-image census against the first two-face
 * corrections and an independent exhaustive tiling enumeration.
 * @author Gregory Morse
 */
public class HyperbolicCoreCorrectionTest extends TestCase {

  public void testFirstJunction() {
    final HyperbolicTiling tiling = new HyperbolicTiling(6, 4);
    assertEquals(Z.ZERO, new HyperbolicCoreCorrection(tiling, 6, 4, 6, false).correction());
    assertEquals(Z.ONE, new HyperbolicCoreCorrection(tiling, 6, 4, 6, true).correction());
  }

  public void testFullCounts() {
    final Sequence free = new HyperbolicPolyominoSequence(12, 6, 6, false);
    final Sequence oriented = new HyperbolicPolyominoSequence(12, 6, 6, true);
    assertEquals(Z.valueOf(279974265), free.next());
    assertEquals(Z.valueOf(559925062), oriented.next());
  }
}
