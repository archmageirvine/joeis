package irvine.oeis.triangle;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.a098.A098620;
import junit.framework.TestCase;

/**
 * Tests the corresponding class.
 * @author Gregory Morse
 */
public class EnrichedMultigraphTriangleTest extends TestCase {

  public void testColors() {
    final EnrichedMultigraphTriangle seq = new EnrichedMultigraphTriangle(5, 0, 0, k -> Z.ONE);
    // Two labeled edges between two vertices, independently colored.
    assertEquals(Z.valueOf(25), seq.triangleElement(2, 0));
  }

  public void testRows() {
    final Sequence seq = new EnrichedMultigraphTriangle(1, 0, 0, Functions.BELL::z);
    final Sequence totals = new A098620();
    for (int n = 0; n <= 8; ++n) {
      Z sum = Z.ZERO;
      for (int j = 0; j < Math.max(1, 2 * n - 1); ++j) {
        sum = sum.add(seq.next());
      }
      assertEquals(totals.next(), sum);
    }
  }
}
