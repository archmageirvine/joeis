package irvine.oeis.a116;

import irvine.oeis.transform.TriangularDivisorSequence;

/**
 * A116541 Triangular numbers for which the number of divisors is also a triangular number.
 * @author Gregory Morse
 */
public class A116541 extends TriangularDivisorSequence {

  /** Construct the sequence. */
  public A116541() {
    super(Rule.TRIANGULAR_TAU);
  }
}
