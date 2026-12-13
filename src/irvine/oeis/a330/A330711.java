package irvine.oeis.a330;

import irvine.oeis.FibonacciNivenSequence;

/**
 * A330711 Numbers that are both Zeckendorf-Niven numbers (A328208) and lazy-Fibonacci-Niven numbers (A328212).
 * @author Gregory Morse
 */
public class A330711 extends FibonacciNivenSequence {

  /** Construct the sequence. */
  public A330711() {
    super(Mode.BOTH, 1);
  }
}
