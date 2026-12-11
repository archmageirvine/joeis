package irvine.oeis.closure;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.oeis.Sequence;
import irvine.oeis.a000.A000040;
import irvine.oeis.a003.A003586;
import junit.framework.TestCase;

/**
 * Tests for duplicate-free prime products.
 * @author Gregory Morse
 */
public class PrimeMultiplicativeClosureSequenceTest extends TestCase {

  public void testFinitePrimeStream() {
    final Sequence ref = new A003586();
    final Sequence seq = new PrimeMultiplicativeClosureSequence(1, new FiniteSequence(1, FiniteSequence.FINITE, 2, 3));
    for (int k = 0; k < 500; ++k) {
      assertEquals(ref.next(), seq.next());
    }
  }

  public void testInfinitePrimeStream() {
    final Sequence seq = new PrimeMultiplicativeClosureSequence(1, new A000040());
    for (int k = 1; k <= 500; ++k) {
      assertEquals(Z.valueOf(k), seq.next());
    }
  }
}
