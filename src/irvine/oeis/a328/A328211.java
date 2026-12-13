package irvine.oeis.a328;

import irvine.oeis.FibonacciNivenSequence;

/**
 * A328211 Starts of runs of 4 consecutive Zeckendorf-Niven numbers (A328208).
 * @author Gregory Morse
 */
public class A328211 extends FibonacciNivenSequence {

  /** Construct the sequence. */
  public A328211() {
    super(Mode.ORDINARY, 4);
  }
}
