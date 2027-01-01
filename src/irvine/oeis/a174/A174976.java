package irvine.oeis.a174;

import irvine.oeis.prime.PrimeFilterSequence;

/**
 * A174976 Primes which have an equal number of 0,1,2 in their Base_3 expansion.
 * @author Gregory Morse
 */
public class A174976 extends PrimeFilterSequence {

  /** Construct the sequence. */
  public A174976() {
    super(1, p -> {
      final int[] counts = new int[3];
      final String s = p.toString(3);
      for (int j = 0; j < s.length(); ++j) {
        ++counts[s.charAt(j) - '0'];
      }
      return counts[0] == counts[1] && counts[1] == counts[2];
    });
  }
}
