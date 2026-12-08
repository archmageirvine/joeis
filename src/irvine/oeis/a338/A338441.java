package irvine.oeis.a338;

import irvine.oeis.GreedyPrimeRuns;

/**
 * A338441 Lexicographically earliest sequence of distinct squarefree numbers such that for any prime p, any run of consecutive multiples of p has length exactly 3.
 * consecutive multiples of p has length exactly 3.
 * @author Gregory Morse
 */
public class A338441 extends GreedyPrimeRuns {

  /** Construct the sequence. */
  public A338441() {
    super(3, Rule.SQUAREFREE);
  }
}
