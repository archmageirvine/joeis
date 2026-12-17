package irvine.oeis.a374;

import irvine.oeis.a348.A348717;
import irvine.oeis.a364.A364255;
import irvine.oeis.transform.RestrictedGrowthTransformSequence;

import junit.framework.TestCase;

/**
 * Tests the corresponding class.
 * @author Gregory Morse
 */
public class A374477Test extends TestCase {

  public void testNormalization() {
    final RestrictedGrowthTransformSequence odd = new RestrictedGrowthTransformSequence(1, new A348717(), new A374469().skip(1));
    final RestrictedGrowthTransformSequence full = new RestrictedGrowthTransformSequence(1, new A348717(), new A364255().skip(1));
    final A374477 a = new A374477();
    final A374478 b = new A374478();
    for (int k = 1; k <= 128; ++k) {
      assertEquals(odd.next(), a.next());
      assertEquals(full.next(), b.next());
    }
  }
}
