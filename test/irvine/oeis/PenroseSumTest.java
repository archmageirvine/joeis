package irvine.oeis;

import irvine.math.z.Z;
import irvine.oeis.a302.A302868;
import irvine.oeis.a302.A302869;
import junit.framework.TestCase;

/**
 * Check initial ball counts in the Penrose tilings.
 * @author Gregory Morse
 */
public class PenroseSumTest extends TestCase {

  private void checkTerms(final Sequence seq, final int... expected) {
    for (final int term : expected) {
      assertEquals(Z.valueOf(term), seq.next());
    }
  }

  public void testTerms() {
    checkTerms(new A302868(), 1, 6, 21, 31, 46, 81, 101, 141, 181, 221);
    checkTerms(new A302869(), 1, 6, 11, 21, 51, 71, 101, 136, 161, 216);
  }
}
