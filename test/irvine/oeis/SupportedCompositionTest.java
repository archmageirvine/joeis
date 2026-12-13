package irvine.oeis;

import irvine.oeis.a025.A025487;
import irvine.oeis.a048.A048675;
import irvine.oeis.a057.A057567;
import irvine.oeis.a108.A108464;
import irvine.oeis.a241.A241917;
import irvine.oeis.a276.A276085;
import irvine.oeis.a285.A285332;
import irvine.oeis.a285.A285333;
import irvine.oeis.a330.A330575;
import irvine.oeis.a333.A333962;
import irvine.oeis.a395.A395057;
import irvine.oeis.transform.DirectTransformSequence;
import junit.framework.TestCase;

/**
 * Checks the efficient arithmetic compositions against their original definitions.
 * @author Gregory Morse
 */
public class SupportedCompositionTest extends TestCase {

  private void check(final Sequence expected, final Sequence actual, final int terms) {
    for (int k = 0; k < terms; ++k) {
      assertEquals(expected.next(), actual.next());
    }
  }

  public void testDivisorLattices() {
    check(new DirectTransformSequence(1, DirectSequence.create(new A057567()), new A025487()), new A108464(), 15);
    check(new DirectTransformSequence(1, DirectSequence.create(new A330575()), new A025487()), new A333962(), 15);
  }

  public void testKnownPrimeSupport() {
    check(new DirectTransformSequence(0, new A048675(), new A285332()), new A285333(), 30);
  }

  public void testPrimeIndexGap() {
    check(new DirectTransformSequence(2, DirectSequence.create(new A241917()), new A276085()), new A395057(), 10);
  }
}
