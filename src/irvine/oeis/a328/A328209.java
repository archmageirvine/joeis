package irvine.oeis.a328;

import irvine.oeis.FibonacciNivenSequence;

/**
 * A328209 Numbers m such that m and m+1 are consecutive Zeckendorf-Niven numbers (A328208).
 * @author Gregory Morse
 */
public class A328209 extends FibonacciNivenSequence {

  /** Construct the sequence. */
  public A328209() {
    super(Mode.ORDINARY, 2);
  }
}
