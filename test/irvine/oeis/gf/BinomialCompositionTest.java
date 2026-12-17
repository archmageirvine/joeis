package irvine.oeis.gf;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Tests the corresponding class.
 * @author Gregory Morse
 */
public class BinomialCompositionTest extends TestCase {

  public void testSeries() {
    final BinomialComposition seq = new BinomialComposition(2, 2, 4, -4);
    for (final long v : new long[] {1, -2, 6, -26, 100, -460}) {
      assertEquals(Z.valueOf(v), seq.next());
    }
  }
}
