package irvine.oeis.a328;

import irvine.oeis.FibonacciNivenSequence;

/**
 * A328214 Starts of runs of 3 consecutive lazy-Fibonacci-Niven numbers (A328212).
 * @author Gregory Morse
 */
public class A328214 extends FibonacciNivenSequence {

  /** Construct the sequence. */
  public A328214() {
    super(Mode.DUAL, 3);
  }
}
