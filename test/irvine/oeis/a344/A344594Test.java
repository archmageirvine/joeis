package irvine.oeis.a344;

import irvine.oeis.a342.A342920;
import irvine.oeis.transform.RestrictedGrowthTransformSequence;

import junit.framework.TestCase;

/**
 * Tests the corresponding class.
 * @author Gregory Morse
 */
public class A344594Test extends TestCase {

  public void testPrimorialDigits() {
    final RestrictedGrowthTransformSequence expected = new RestrictedGrowthTransformSequence(1, new A342920());
    final A344594 seq = new A344594();
    for (int k = 1; k <= 256; ++k) {
      assertEquals(expected.next(), seq.next());
    }
  }
}
