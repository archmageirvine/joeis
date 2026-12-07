package irvine.oeis;

import irvine.math.z.Z;
import irvine.oeis.a080.A080298;
import irvine.oeis.a134.A134421;
import irvine.oeis.a266.A266345;
import irvine.oeis.a400.A400723;
import junit.framework.TestCase;

/**
 * Checks the offsets of sequences composed with library transforms.
 * @author Gregory Morse
 */
public class CoverageTransformsTest extends TestCase {

  private static void check(final Sequence seq, final int offset, final long... values) {
    assertEquals(offset, seq.getOffset());
    for (final long value : values) {
      assertEquals(Z.valueOf(value), seq.next());
    }
  }

  public void testOffsets() {
    check(new A080298(), 0, 1, 6, 39, 53);
    check(new A134421(), 0, 1, 2, 4, 6);
    check(new A266345(), 1, 1, 72, 120, 1440);
    check(new A400723(), 2, 5, 3, 5, 11);
  }
}
