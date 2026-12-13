package irvine.oeis.a328;

import irvine.oeis.FibonacciNivenSequence;

/**
 * A328212 Lazy-Fibonacci-Niven numbers: numbers divisible by the number of terms in their lazy Fibonacci representation (A112310).
 * @author Gregory Morse
 */
public class A328212 extends FibonacciNivenSequence {

  /** Construct the sequence. */
  public A328212() {
    super(Mode.DUAL, 1);
  }
}
