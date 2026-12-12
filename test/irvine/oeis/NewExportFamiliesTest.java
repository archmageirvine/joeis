package irvine.oeis;

import irvine.math.z.Z;
import irvine.oeis.a403.A403214;
import irvine.oeis.a403.A403429;
import irvine.oeis.a403.A403487;
import irvine.oeis.a403.A403489;
import irvine.oeis.a403.A403525;
import irvine.oeis.a403.A403551;
import irvine.oeis.a403.A403552;
import irvine.oeis.a403.A403553;
import junit.framework.TestCase;

/**
 * Check initial offsets, signs and series coefficients of the new export families.
 * @author Gregory Morse
 */
public class NewExportFamiliesTest extends TestCase {

  private void checkTerms(final Sequence seq, final int offset, final long... expected) {
    assertEquals(offset, seq.getOffset());
    for (final long term : expected) {
      assertEquals(Z.valueOf(term), seq.next());
    }
  }

  public void testConvolutionsAndValuations() {
    checkTerms(new A403429(), 0, 1, 236, 1202, -1432, -3125, -10324);
    checkTerms(new A403487(), 3, 0, 0, 1, 0, 2, 1);
    checkTerms(new A403489(), 1, 0, 0, 0, 1, 0, 0);
  }

  public void testFormulas() {
    checkTerms(new A403214(), 0, 7, 219, 15615, 1987965);
    checkTerms(new A403525(), 0, 1, 1, 27, 2355, 436905);
    checkTerms(new A403551(), 0, 1, 8, 616, 75072);
    checkTerms(new A403552(), 0, 1, 4, 300, 36336);
    checkTerms(new A403553(), 0, -11883343, -8039671, -5288629);
  }
}
