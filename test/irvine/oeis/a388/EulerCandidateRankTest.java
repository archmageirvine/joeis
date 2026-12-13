package irvine.oeis.a388;

import irvine.factor.prime.Fast;
import irvine.factor.prime.PrimeOneModFourCount;
import irvine.math.z.Z;
import irvine.oeis.EulerCandidateRank;
import irvine.oeis.Sequence;
import irvine.oeis.a228.A228058;
import irvine.oeis.a386.A386428;
import junit.framework.TestCase;

/**
 * Check the sieve counts and both Euler generators against small direct scans.
 * @author Gregory Morse
 */
public class EulerCandidateRankTest extends TestCase {

  public void testPrimeCount() {
    final PrimeOneModFourCount sieve = new PrimeOneModFourCount();
    final Fast primes = new Fast();
    int count = 0;
    for (int n = 0; n <= 35000; ++n) {
      if ((n & 3) == 1 && primes.isPrime(n)) {
        ++count;
      }
      assertEquals(count, sieve.count(n));
    }
  }

  public void testEulerRank() {
    final EulerCandidateRank ranks = new EulerCandidateRank();
    final Sequence source = new A228058();
    final Sequence powers = new A386428();
    Z nextPower = powers.next();
    long rank = 0;
    Z previous = Z.ONE;
    for (Z n = source.next(); n.compareTo(Z.valueOf(350000)) <= 0; n = source.next()) {
      assertEquals(Z.valueOf(rank), ranks.count(n.subtract(1)));
      assertEquals(Z.valueOf(++rank), ranks.count(n));
      assertTrue(previous.compareTo(nextPower) < 0);
      if (n.equals(nextPower)) {
        previous = nextPower;
        nextPower = powers.next();
      }
    }
    assertTrue(nextPower.compareTo(Z.valueOf(350000)) > 0);
  }
}
