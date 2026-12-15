package irvine.oeis.cons;

import irvine.math.cr.Zeta;
import junit.framework.TestCase;

/**
 * Tests the corresponding class.
 * @author Gregory Morse
 */
public class PrimeRationalSumTest extends TestCase {

  public void testPrimeZeta() {
    final DecimalExpansionSequence seq = new PrimeRationalSum(0, 0, 2, 0);
    final DecimalExpansionSequence ref = new DecimalExpansionSequence(0, Zeta.zetap(2));
    for (int k = 0; k < 18; ++k) {
      assertEquals(ref.next(), seq.next());
    }
  }

  public void testCancellation() {
    final PrimeRationalSum x = new PrimeRationalSum(0, 1, 1, 0);
    final PrimeRationalSum y = new PrimeRationalSum(0, 1, 2, 0);
    assertEquals(x.getCR().subtract(y.getCR()).getApprox(-112).shiftRight(16), Zeta.zetap(2).getApprox(-112).shiftRight(16));
  }
}
