package irvine.oeis.a328;

import irvine.oeis.FibonacciNivenSequence;

/**
 * A328210 Starts of runs of 3 consecutive Zeckendorf-Niven numbers (A328208).
 * @author Gregory Morse
 */
public class A328210 extends FibonacciNivenSequence {

  /** Construct the sequence. */
  public A328210() {
    super(Mode.ORDINARY, 3);
  }
}
