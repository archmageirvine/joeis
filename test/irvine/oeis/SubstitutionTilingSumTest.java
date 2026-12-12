package irvine.oeis;

import irvine.math.z.Z;
import irvine.oeis.a304.A304075;
import irvine.oeis.a304.A304078;
import irvine.oeis.a304.A304079;
import junit.framework.TestCase;

/**
 * Check initial ball counts in the substitution tilings.
 * @author Gregory Morse
 */
public class SubstitutionTilingSumTest extends TestCase {

  private void checkTerms(final Sequence seq, final int... expected) {
    for (final int term : expected) {
      assertEquals(Z.valueOf(term), seq.next());
    }
  }

  public void testTerms() {
    checkTerms(new A304075(), 1, 7, 25, 55, 91, 139, 211, 289, 367);
    checkTerms(new A304078(), 1, 3, 7, 15, 31, 55, 94, 138, 199);
    checkTerms(new A304079(), 1, 5, 17, 41, 77, 129, 181, 253, 345);
  }
}
