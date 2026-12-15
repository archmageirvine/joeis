package irvine.oeis;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Tests the corresponding class.
 * @author Gregory Morse
 */
public class LucasLehmerResiduesTest extends TestCase {

  private void check(final int p, final int start, final int last) {
    final Sequence seq = new LucasLehmerResidues(p, start);
    assertEquals(Z.valueOf(start), seq.next());
    for (int k = 1; k < p - 2; ++k) {
      assertNotNull(seq.next());
    }
    assertEquals(Z.valueOf(last), seq.next());
    assertNull(seq.next());
  }

  public void testResidues() {
    check(7, 4, 0);
    check(11, 4, 1736);
    check(127, 3, 0);
  }
}
