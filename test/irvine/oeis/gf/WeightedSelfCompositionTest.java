package irvine.oeis.gf;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence;
import junit.framework.TestCase;

/**
 * Tests the corresponding class.
 * @author Gregory Morse
 */
public class WeightedSelfCompositionTest extends TestCase {

  public void testGeometric() {
    // A = x/(1-x) satisfies A(A(x)) = sum (x/(1-x))^k.
    final Sequence seq = new WeightedSelfComposition((k, j) -> Binomial.binomial(k + j - 1, j));
    for (int n = 1; n <= 20; ++n) {
      assertEquals(Z.ONE, seq.next());
    }
  }

  public void testQuadratic() {
    // With scale zero, B(x) = x.
    final Sequence seq = new WeightedSelfComposition(2, 0, 3);
    assertEquals(Z.TWO, seq.next());
    assertEquals(Z.THREE, seq.next());
    assertEquals(Z.ZERO, seq.next());
  }
}
