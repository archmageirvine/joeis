package irvine.oeis;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Tests the corresponding class.
 * @author Gregory Morse
 */
public class PrimeDigitSumCountsTest extends TestCase {

  public void testCounts() {
    final Fast primes = new Fast();
    int lo = 10;
    for (int d = 2; d <= 6; ++d, lo *= 10) {
      final int[] counts = new int[9 * d];
      for (long p = primes.nextPrime(lo); p < 10 * lo; p = primes.nextPrime(p)) {
        ++counts[Long.toString(p).chars().map(c -> c - '0').sum()];
      }
      final Sequence seq = new PrimeDigitSumCounts(d);
      for (int k = 2; k < counts.length; ++k) {
        if (k % 3 != 0) {
          assertEquals(Z.valueOf(counts[k]), seq.next());
        }
      }
      assertNull(seq.next());
    }
  }
}
