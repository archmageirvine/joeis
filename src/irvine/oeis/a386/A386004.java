package irvine.oeis.a386;

import irvine.oeis.prime.PrimeFilterSequence;

/**
 * A386004 Primes whose digit set intersects the odd digits in at most one element and intersects the even digits in at most two elements.
 * @author Gregory Morse
 */
public class A386004 extends PrimeFilterSequence {

  /** Construct the sequence. */
  public A386004() {
    super(1, p -> {
      int mask = 0;
      final String s = p.toString();
      for (int j = 0; j < s.length(); ++j) {
        mask |= 1 << (s.charAt(j) - '0');
      }
      return Integer.bitCount(mask & 0x2AA) <= 1 && Integer.bitCount(mask & 0x155) <= 2;
    });
  }
}
