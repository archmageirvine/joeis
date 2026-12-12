package irvine.oeis.triangle;

import irvine.oeis.Sequence;
import irvine.oeis.a193.A193098;
import irvine.oeis.a214.A214645;
import junit.framework.TestCase;

/**
 * Tests for the incremental solutions of the self-composition differential equations.
 * @author Gregory Morse
 */
public class EgfDerivativeRootTest extends TestCase {

  public void testLinearDerivative() {
    final Sequence root = new EgfDerivativeRoot(3, false);
    final Sequence original = new A193098();
    for (int n = 1; n <= 12; ++n) {
      assertEquals(original.next(), root.next());
    }
  }

  public void testExponentialDerivative() {
    final Sequence root = new EgfDerivativeRoot(2, true);
    final Sequence original = new A214645();
    for (int n = 1; n <= 12; ++n) {
      assertEquals(original.next(), root.next());
    }
  }
}
