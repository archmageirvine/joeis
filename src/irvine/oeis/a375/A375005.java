package irvine.oeis.a375;

import irvine.oeis.GreedyPrimeRuns;

/**
 * A375005 Lexicographically earliest infinite sequence of distinct positive integers such that two consecutive terms always have some common prime factor and for any prime number p, any run of consecutive multiples of p has length exactly 2.
 * terms always have some common prime factor and for any prime number p, any run of consecutive multiples of p has
 * length exactly 2.
 * @author Gregory Morse
 */
public class A375005 extends GreedyPrimeRuns {

  /** Construct the sequence. */
  public A375005() {
    super(2, Rule.ADJACENT);
  }
}
