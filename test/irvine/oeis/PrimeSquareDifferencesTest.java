package irvine.oeis;

import irvine.factor.prime.Fast;
import junit.framework.TestCase;

/**
 * Direct prime-pair check across a block boundary.
 * @author Gregory Morse
 */
public class PrimeSquareDifferencesTest extends TestCase {

  public void testPairs() {
    final Fast prime = new Fast();
    final int[] counts = new int[70001];
    final int[] adjacent = new int[counts.length];
    for (long q = 2; 2 * q + 1 < counts.length; q = prime.nextPrime(q)) {
      final long first = prime.nextPrime(q);
      for (long p = first; p * p - q * q < counts.length; p = prime.nextPrime(p)) {
        final int diff = (int) (p * p - q * q);
        ++counts[diff];
        if (first == p) {
          ++adjacent[diff];
        }
      }
    }
    final PrimeSquareDifferences all = new PrimeSquareDifferences(1);
    final PrimeSquareDifferences consecutive = new PrimeSquareDifferences(true, c -> c);
    for (int n = 1; n < counts.length; ++n) {
      assertEquals(counts[n], all.nextCount());
      assertEquals(adjacent[n], consecutive.nextCount());
    }
  }
}
