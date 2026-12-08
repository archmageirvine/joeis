package irvine.oeis;

import java.math.BigInteger;
import java.util.SortedSet;
import java.util.TreeSet;

import irvine.math.z.Z;

import junit.framework.TestCase;

/**
 * Tests for prime digit multiplicities in products of powers.
 * @author Gregory Morse
 */
public class PrimeDigitMultiplicitySequenceTest extends TestCase {

  private static boolean isPrime(final int n) {
    if (n < 2) {
      return false;
    }
    for (int d = 2; d * d <= n; ++d) {
      if (n % d == 0) {
        return false;
      }
    }
    return true;
  }

  private static boolean accepts(final BigInteger n) {
    final int[] counts = new int[10];
    for (final char c : n.toString().toCharArray()) {
      ++counts[c - '0'];
    }
    for (final int count : counts) {
      if (!isPrime(count)) {
        return false;
      }
    }
    return true;
  }

  public void testExhaustiveBound() {
    final BigInteger limit = BigInteger.TEN.pow(36);
    for (final int q : new int[] {3, 7, 11}) {
      final SortedSet<BigInteger> direct = new TreeSet<>();
      for (BigInteger pn = BigInteger.ONE; pn.compareTo(limit) < 0; pn = pn.shiftLeft(1)) {
        for (BigInteger k = pn; k.compareTo(limit) < 0; k = k.multiply(BigInteger.valueOf(q))) {
          if (accepts(k)) {
            direct.add(k);
          }
        }
      }
      assertFalse(direct.isEmpty());
      final Sequence seq = new PrimeDigitMultiplicitySequence(2, q);
      for (final BigInteger n : direct) {
        assertEquals(Z.valueOf(n), seq.next());
      }
      assertTrue(seq.next().compareTo(Z.valueOf(limit)) >= 0);
    }
  }

  public void testPositiveExponents() {
    final PrimeDigitMultiplicitySequence sequence = new PrimeDigitMultiplicitySequence(2, 17, true);
    assertEquals(Z.valueOf(2).pow(47).multiply(Z.valueOf(17).pow(8)), sequence.next());
    assertEquals(Z.valueOf(2).pow(11).multiply(Z.valueOf(17).pow(18)), sequence.next());
    assertEquals(Z.valueOf(2).pow(34).multiply(Z.valueOf(17).pow(16)), sequence.next());
    assertEquals(Z.valueOf(2).pow(78).multiply(Z.valueOf(17).pow(6)), sequence.next());
  }
}
