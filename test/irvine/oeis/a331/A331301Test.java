package irvine.oeis.a331;

import irvine.math.z.Z;
import irvine.oeis.a225.A225546;
import irvine.oeis.transform.RestrictedGrowthTransformSequence;
import irvine.oeis.transform.SimpleTransformSequence;

import junit.framework.TestCase;

/**
 * Tests the corresponding class.
 * @author Gregory Morse
 */
public class A331301Test extends TestCase {

  public void testFlip() {
    final RestrictedGrowthTransformSequence expected = new RestrictedGrowthTransformSequence(1,
      new SimpleTransformSequence(new A225546(), (n, v) -> n > 2 && Z.valueOf(n).isPrime() ? Z.ZERO : v.min(Z.valueOf(n))));
    final A331301 seq = new A331301();
    for (int k = 1; k <= 40; ++k) {
      assertEquals(expected.next(), seq.next());
    }
  }
}
