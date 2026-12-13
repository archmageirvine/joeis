package irvine.oeis;

import irvine.math.z.Z;
import irvine.oeis.a000.A000012;
import irvine.oeis.a091.A091622;
import irvine.oeis.a128.A128569;
import irvine.oeis.a284.A284273;
import irvine.oeis.a347.A347431;
import irvine.oeis.triangle.TriangleAntidiagonalSumSequence;
import junit.framework.TestCase;

/**
 * Check both index conventions for columns and sums along r+c=n.
 * @author Gregory Morse
 */
public class TriangleSectionsTest extends TestCase {

  private static final class OnesSums extends TriangleAntidiagonalSumSequence {
    private OnesSums() {
      super(0, new A000012());
    }
  }

  private void checkTerms(final Sequence seq, final int... expected) {
    for (final int term : expected) {
      assertEquals(Z.valueOf(term), seq.next());
    }
  }

  public void testColumns() {
    checkTerms(new A091622(), 1, 2, 6, 11, 26, 61);
    checkTerms(new A128569(), 1, 14, 117, 813, 4871, 27743);
    checkTerms(new A284273(), 0, 0, 0, 0, 2, 0, 0, 0, 2, 8, 8, 0);
  }

  public void testSummation() {
    final Sequence seq = new OnesSums();
    for (int n = 0; n < 128; ++n) {
      assertEquals(Z.valueOf(n / 2 + 1), seq.next());
    }
    checkTerms(new A347431(), 1, 1, 2, 7, 29, 141);
  }
}
