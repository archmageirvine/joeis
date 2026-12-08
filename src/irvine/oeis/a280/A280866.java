package irvine.oeis.a280;

import irvine.oeis.GreedyPrimeRuns;

/**
 * A280866 Lexicographically earliest sequence of distinct terms such that, for any prime p, any run of consecutive multiples of p has at least length 2.
 * multiples of p has at least length 2.
 * @author Gregory Morse
 */
public class A280866 extends GreedyPrimeRuns {

  /** Construct the sequence. */
  public A280866() {
    super(2, Rule.MINIMUM);
  }
}
