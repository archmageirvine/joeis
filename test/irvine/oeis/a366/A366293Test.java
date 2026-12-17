package irvine.oeis.a366;

import irvine.oeis.a365.A365711;
import irvine.oeis.transform.RestrictedGrowthTransformSequence;

import junit.framework.TestCase;

/**
 * Tests the corresponding class.
 * @author Gregory Morse
 */
public class A366293Test extends TestCase {

  public void testInverse() {
    final RestrictedGrowthTransformSequence expected = new RestrictedGrowthTransformSequence(1, new A365711());
    final A366293 seq = new A366293();
    for (int k = 1; k <= 64; ++k) {
      assertEquals(expected.next(), seq.next());
    }
  }
}
