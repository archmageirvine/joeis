package irvine.oeis.a375;

import irvine.oeis.GreedyPrimeRuns;

/**
 * A375029 Lexicographically least increasing sequence such that for any prime number p, any run of consecutive multiples of p has length exactly 2.
 * multiples of p has length exactly 2.
 * @author Gregory Morse
 */
public class A375029 extends GreedyPrimeRuns {

  /** Construct the sequence. */
  public A375029() {
    super(2, Rule.INCREASING);
  }
}
