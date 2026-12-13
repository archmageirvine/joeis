package irvine.oeis.a328;

import irvine.oeis.FibonacciNivenSequence;

/**
 * A328208 Zeckendorf-Niven numbers: numbers divisible by the number of terms in their Zeckendorf representation (A007895).
 * @author Gregory Morse
 */
public class A328208 extends FibonacciNivenSequence {

  /** Construct the sequence. */
  public A328208() {
    super(Mode.ORDINARY, 1);
  }
}
