package irvine.oeis;

import irvine.math.z.Z;
import irvine.oeis.a275.A275835;
import irvine.oeis.a275.A275836;
import irvine.oeis.a275.A275837;
import irvine.oeis.a275.A275838;
import irvine.oeis.a275.A275841;
import irvine.oeis.a275.A275842;
import irvine.oeis.a276.A276011;
import irvine.oeis.a276.A276012;
import junit.framework.TestCase;

/**
 * Check inverse pairs of permutations arising from factorial base.
 * @author Gregory Morse
 */
public class FactorialBaseCompositionTest extends TestCase {

  private void check(final Sequence a, final Sequence b) {
    final Sequence product = new NestedSequence(0, a, b);
    for (int n = 0; n < 128; ++n) {
      assertEquals(Z.valueOf(n), product.next());
    }
  }

  public void testInverse() {
    check(new A275835(), new A275836());
    check(new A275837(), new A275838());
    check(new A275841(), new A275842());
    check(new A276011(), new A276012());
  }
}
