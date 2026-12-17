package irvine.oeis.a323;

import irvine.math.z.Z;
import irvine.oeis.a300.A300840;
import irvine.oeis.transform.RestrictedGrowthTransformSequence;
import irvine.oeis.transform.SimpleTransformSequence;

import junit.framework.TestCase;

/**
 * Tests the corresponding class.
 * @author Gregory Morse
 */
public class A323074Test extends TestCase {

  public void testPrimeClasses() {
    check(new A323074(), 4);
    check(new A323082(), 2);
  }

  private void check(final RestrictedGrowthTransformSequence seq, final int modulus) {
    final RestrictedGrowthTransformSequence expected = new RestrictedGrowthTransformSequence(1,
      new SimpleTransformSequence(new A300840(), (n, v) -> Z.valueOf(n).isPrime() ? Z.valueOf(-(n % modulus)) : v));
    for (int k = 1; k <= 32; ++k) {
      assertEquals(expected.next(), seq.next());
    }
  }
}
