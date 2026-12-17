package irvine.oeis.triangle;

import irvine.oeis.a220.A220708;
import junit.framework.TestCase;

/**
 * Check the antidiagonal sweep against the row sweep.
 * @author Gregory Morse
 */
public class SkewLinksTest extends TestCase {

  public void testSmall() {
    final ReciprocalLinks rows = new ReciprocalLinks(ReciprocalLinks.HORIZONTAL | ReciprocalLinks.ANTIDIAGONAL, ReciprocalLinks.Rule.TURNS);
    final A220708 skew = new A220708();
    for (int n = 1; n <= 6; ++n) {
      for (int k = 1; k <= 6; ++k) {
        assertEquals(rows.matrixElement(n, k), skew.matrixElement(n, k));
      }
    }
  }
}
