package irvine.oeis.a322;

import irvine.oeis.a289.A289625;
import irvine.oeis.transform.RestrictedGrowthTransformSequence;
import irvine.oeis.LambdaSequence;

import junit.framework.TestCase;

/**
 * Tests the corresponding class.
 * @author Gregory Morse
 */
public class A322592Test extends TestCase {

  public void testInvariantFactors() {
    final RestrictedGrowthTransformSequence expected = new RestrictedGrowthTransformSequence(1, new A289625());
    final RestrictedGrowthTransformSequence actual = new RestrictedGrowthTransformSequence(1, new LambdaSequence(1, A322592::unitGroupKey));
    for (int k = 1; k <= 256; ++k) {
      assertEquals(expected.next(), actual.next());
    }
  }
}
