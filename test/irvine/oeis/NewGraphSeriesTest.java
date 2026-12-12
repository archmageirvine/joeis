package irvine.oeis;

import irvine.math.z.Z;
import irvine.oeis.a401.A401788;
import irvine.oeis.a401.A401856;
import irvine.oeis.a403.A403523;
import irvine.oeis.a403.A403531;
import junit.framework.TestCase;

/**
 * Check the initial coefficients and parity of the graph series.
 * @author Gregory Morse
 */
public class NewGraphSeriesTest extends TestCase {

  private void checkTerms(final Sequence seq, final int... expected) {
    for (final int term : expected) {
      assertEquals(Z.valueOf(term), seq.next());
    }
  }

  public void testGraphSeries() {
    checkTerms(new A401788(), 1, 1, 2, 4, 11, 31);
    checkTerms(new A401856(), 1, 1, 2, 4, 10, 25);
    checkTerms(new A403523(), 1, 2, 5, 12, 43, 152);
    checkTerms(new A403531(), 1, 1, 4, 29, 322, 4776);
  }
}
