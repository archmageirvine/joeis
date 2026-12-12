package irvine.oeis;

import irvine.oeis.a051.A051717;
import irvine.oeis.a140.A140812;
import junit.framework.TestCase;

/**
 * Tests for the Bernoulli denominator simplification.
 * @author Gregory Morse
 */
public class BernoulliDenominatorBlockTest extends TestCase {

  public void testAgainstBernoulliTwins() {
    final Sequence ref = new A051717();
    final Sequence seq = new A140812();
    for (int k = 0; k < 80; ++k) {
      assertEquals(ref.next().add(ref.next()), seq.next());
    }
  }
}
