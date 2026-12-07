package irvine.oeis;

import irvine.math.z.Z;
import irvine.oeis.a003.A003961;
import irvine.oeis.a276.A276086;
import irvine.oeis.a355.A355944;
import irvine.oeis.a356.A356164;
import junit.framework.TestCase;

/**
 * Test the divisor sieve by explicit construction of the products.
 * @author Gregory Morse
 */
public class LeastDivisibleProductSequenceTest extends TestCase {

  private static void checkLeastWitnesses(final Sequence actual, final Sequence secondFactor) {
    final Z[] products = new Z[257];
    for (int k = 1; k < products.length; ++k) {
      products[k] = secondFactor.next().multiply(k);
    }
    for (int n = 1; n < products.length; ++n) {
      final Z divisor = Z.valueOf(n);
      int k = 1;
      while (!products[k].mod(divisor).isZero()) {
        ++k;
      }
      assertEquals(Z.valueOf(k), actual.next());
    }
  }

  public void testPrimorialProducts() {
    final Sequence secondFactor = new A276086();
    secondFactor.next();
    checkLeastWitnesses(new A355944(), secondFactor);
  }

  public void testShiftedPrimeProducts() {
    checkLeastWitnesses(new A356164(), new A003961());
  }
}
