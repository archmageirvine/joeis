package irvine.oeis.a329;

import irvine.math.z.Z;
import irvine.oeis.transform.RestrictedGrowthTransformSequence;
import irvine.oeis.transform.SimpleTransformSequence;

import junit.framework.TestCase;

/**
 * Tests the corresponding class.
 * @author Gregory Morse
 */
public class A329608Test extends TestCase {

  public void testPrimorials() {
    final RestrictedGrowthTransformSequence expected = new RestrictedGrowthTransformSequence(1,
      new SimpleTransformSequence(new A329605(), (n, v) -> n > 2 && Z.valueOf(n).isPrime() ? Z.ZERO : v));
    final A329608 seq = new A329608();
    for (int k = 1; k <= 60; ++k) {
      assertEquals(expected.next(), seq.next());
    }
  }
}
