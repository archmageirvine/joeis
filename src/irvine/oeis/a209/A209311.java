package irvine.oeis.a209;

import irvine.oeis.transform.TriangularDivisorSequence;

/**
 * A209311 Numbers whose sum of triangular divisors is also a divisor and greater than 1.
 * @author Gregory Morse
 */
public class A209311 extends TriangularDivisorSequence {

  /** Construct the sequence. */
  public A209311() {
    super(Rule.DIVIDING_SUM);
  }
}
