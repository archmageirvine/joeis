package irvine.oeis.a338;

import irvine.oeis.GreedyPrimeRuns;

/**
 * A338350 Lexicographically earliest infinite sequence of distinct odd terms such that, for any prime p, any run of consecutive multiples of p has length exactly 2.
 * consecutive multiples of p has length exactly 2.
 * @author Gregory Morse
 */
public class A338350 extends GreedyPrimeRuns {

  /** Construct the sequence. */
  public A338350() {
    super(2, Rule.ODD);
  }
}
