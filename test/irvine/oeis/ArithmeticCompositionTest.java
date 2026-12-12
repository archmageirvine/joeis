package irvine.oeis;

import irvine.math.z.Z;
import irvine.oeis.a028.A028982;
import irvine.oeis.a063.A063514;
import irvine.oeis.a065.A065649;
import irvine.oeis.a072.A072411;
import irvine.oeis.a260.A260443;
import irvine.oeis.a261.A261293;
import irvine.oeis.a276.A276075;
import irvine.oeis.a276.A276081;
import irvine.oeis.a283.A283477;
import irvine.oeis.a284.A284002;
import irvine.oeis.a333.A333847;
import irvine.oeis.transform.DirectTransformSequence;
import junit.framework.TestCase;

/**
 * Compares faster compositions with their original definitions at small indices.
 * @author Gregory Morse
 */
public class ArithmeticCompositionTest extends TestCase {

  private void check(final Sequence expected, final Sequence actual, final int terms) {
    for (int k = 0; k < terms; ++k) {
      assertEquals(expected.next(), actual.next());
    }
  }

  public void testChampernownePermutationSquare() {
    final Sequence p = new A065649();
    final Z[] prefix = new Z[100];
    for (int k = 0; k < prefix.length; ++k) {
      prefix[k] = p.next();
    }
    final Sequence square = new A261293();
    for (int k = 0; k < 25; ++k) {
      assertEquals(prefix[prefix[k].intValueExact()], square.next());
    }
  }

  public void testFactorialWeightedSternPolynomials() {
    check(new DirectTransformSequence(0, DirectSequence.create(new A276075()), new A260443()), new A276081(), 11);
  }

  public void testPrimorialExponents() {
    check(new DirectTransformSequence(0, DirectSequence.create(new A072411()), new A283477()), new A284002(), 9);
  }

  public void testDivisorRemainders() {
    check(new DirectTransformSequence(1, DirectSequence.create(new A063514()), new A028982()), new A333847(), 15);
  }
}
