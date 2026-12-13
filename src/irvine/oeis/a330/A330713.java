package irvine.oeis.a330;

import irvine.oeis.FibonacciNivenSequence;

/**
 * A330713 Numbers k such that both k and k+1 are Zeckendorf-Niven numbers (A328208) and lazy-Fibonacci-Niven numbers (A328212).
 * @author Gregory Morse
 */
public class A330713 extends FibonacciNivenSequence {

  /** Construct the sequence. */
  public A330713() {
    super(Mode.BOTH, 2);
  }
}
