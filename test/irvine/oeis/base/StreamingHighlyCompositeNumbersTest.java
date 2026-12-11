package irvine.oeis.base;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Tests sorted records and their largest primes against small independent counts.
 * @author Gregory Morse
 */
public class StreamingHighlyCompositeNumbersTest extends TestCase {

  public void testSmallRecords() {
    final StreamingHighlyCompositeNumbers numbers = new StreamingHighlyCompositeNumbers();
    final int[] tau = new int[15001];
    final int[] largest = new int[tau.length];
    largest[1] = 1;
    for (int d = 1; d < tau.length; ++d) {
      if (d >= 2 && largest[d] == 0) {
        for (int n = d; n < tau.length; n += d) {
          largest[n] = d;
        }
      }
      for (int n = d; n < tau.length; n += d) {
        ++tau[n];
      }
    }
    int record = 0;
    for (int n = 1; n < tau.length; ++n) {
      if (tau[n] > record) {
        assertEquals(Z.valueOf(n), numbers.next());
        assertEquals(Z.valueOf(largest[n]), numbers.largestPrime());
        record = tau[n];
      }
    }
    assertTrue(numbers.next().compareTo(Z.valueOf(tau.length - 1)) > 0);
  }

  public void testRecordsCrossingPrimeRanges() {
    final StreamingHighlyCompositeNumbers numbers = new StreamingHighlyCompositeNumbers();
    final Z[] recent = new Z[26];
    for (int k = 0; k < recent.length; ++k) {
      recent[k] = numbers.next();
      if (k > 0) {
        assertTrue(recent[k - 1].compareTo(recent[k]) < 0);
      }
    }
    // The largest prime can decrease again as the numbers increase.
    assertEquals(Z.valueOf(27720), recent[24]);
    assertEquals(Z.valueOf(45360), recent[25]);
    assertEquals(Z.SEVEN, numbers.largestPrime());
  }
}
