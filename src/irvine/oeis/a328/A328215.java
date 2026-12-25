package irvine.oeis.a328;

import irvine.oeis.FibonacciNivenSequence;

/**
 * A328215 Starts of runs of 4 consecutive lazy-Fibonacci-Niven numbers (A328212).
 * @author Gregory Morse
 */
public class A328215 extends FibonacciNivenSequence {

  /** Construct the sequence. */
  public A328215() {
    super(Mode.DUAL, 4);
  }
}
