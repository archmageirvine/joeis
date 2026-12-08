package irvine.oeis.a338;

import irvine.oeis.GreedyPrimeRuns;

/**
 * A338338 Lexicographically earliest infinite sequence of distinct positive numbers such that for any prime p, any run of consecutive multiples of p has length exactly 3.
 * run of consecutive multiples of p has length exactly 3.
 * @author Gregory Morse
 */
public class A338338 extends GreedyPrimeRuns {

  /** Construct the sequence. */
  public A338338() {
    super(3, Rule.EXACT);
  }
}
