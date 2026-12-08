package irvine.oeis.a282;

import irvine.oeis.GreedyPrimeRuns;

/**
 * A282061 Lexicographically earliest sequence of distinct terms such that, for any prime p, any run of consecutive multiples of p has length exactly 2, and the terms in such a run have the same p-adic valuation.
 * multiples of p has length exactly 2, and the terms in such a run have the same p-adic valuation.
 * @author Gregory Morse
 */
public class A282061 extends GreedyPrimeRuns {

  /** Construct the sequence. */
  public A282061() {
    super(2, Rule.VALUATION);
  }
}
