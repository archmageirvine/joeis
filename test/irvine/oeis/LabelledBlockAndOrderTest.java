package irvine.oeis;

import irvine.math.z.Z;
import irvine.oeis.a403.A403521;
import irvine.oeis.a403.A403529;
import junit.framework.TestCase;

/**
 * Check initial EGF counts and the first strict reductions of a modulus.
 * @author Gregory Morse
 */
public class LabelledBlockAndOrderTest extends TestCase {

  private void checkTerms(final Sequence seq, final long... expected) {
    for (final long term : expected) {
      assertEquals(Z.valueOf(term), seq.next());
    }
  }

  public void testGraphs() {
    checkTerms(new A403521(), 1, 5, 277, 29577, 6557481, 2295127309L);
  }

  public void testModuli() {
    final Sequence seq = new A403529();
    for (int n = 1; n <= 19; ++n) {
      assertEquals(Z.valueOf(n), seq.next());
    }
    assertEquals(Z.TEN, seq.next());
  }
}
