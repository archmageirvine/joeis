package irvine.oeis.base;

import irvine.math.z.Z;
import irvine.oeis.UnionSequence;
import irvine.oeis.a163.A163396;
import irvine.oeis.a169.A169887;
import irvine.oeis.a169.A169984;
import junit.framework.TestCase;

/**
 * Check the carryless prime streams and merged digit blocks.
 * @author Gregory Morse
 */
public class CarrylessPrimeSequenceTest extends TestCase {

  public void testInterspersedPrimeTypes() {
    final UnionSequence reference = new UnionSequence(new A163396(), new A169984());
    final A169887 primes = new A169887();
    Z prev = Z.ZERO;
    for (int k = 0; k < 500; ++k) {
      final Z p = primes.next();
      assertEquals(reference.next(), p);
      assertTrue(p.compareTo(prev) > 0);
      prev = p;
    }
  }

  public void testThroughFourDigits() {
    final A169887 primes = new A169887();
    Z p = primes.next();
    for (final long expected : new long[] {28, 44, 168}) {
      final int length = p.toString().length();
      long count = 0;
      do {
        ++count;
        p = primes.next();
      } while (p.toString().length() == length);
      assertEquals(expected, count);
    }
  }
}
