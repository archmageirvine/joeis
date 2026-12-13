package irvine.oeis;

import irvine.math.z.Z;
import irvine.math.z.Zeckendorf;
import irvine.oeis.FibonacciNivenSequence.Mode;
import junit.framework.TestCase;

/**
 * Check fast word successors against independent greedy representations.
 * @author Gregory Morse
 */
public class FibonacciNivenSequenceTest extends TestCase {

  public void testSuccessors() {
    long a = 0;
    long b = 0;
    for (int n = 1; n <= 20000; ++n) {
      a = FibonacciNivenSequence.successor(a, false);
      b = FibonacciNivenSequence.successor(b, true);
      assertEquals(Zeckendorf.encode(Z.valueOf(n)).longValueExact(), a);
      assertEquals(Zeckendorf.dual(Z.valueOf(n)).longValueExact(), b);
    }
    assertEquals(-1, FibonacciNivenSequence.successor(0x5555555555555555L, false));
    assertEquals(-1, FibonacciNivenSequence.successor(Long.MAX_VALUE, true));
  }

  public void testRuns() {
    final Sequence actual = new FibonacciNivenSequence(Mode.BOTH, 2);
    int run = 0;
    int checks = 0;
    for (int k = 1; k < 100000; ++k) {
      final Z n = Z.valueOf(k);
      run = n.mod(Zeckendorf.encode(n).bitCount()) == 0 && n.mod(Zeckendorf.dual(n).bitCount()) == 0 ? run + 1 : 0;
      if (run >= 2) {
        assertEquals(Z.valueOf(k - 1), actual.next());
        ++checks;
      }
    }
    assertTrue(checks > 3);
  }
}
