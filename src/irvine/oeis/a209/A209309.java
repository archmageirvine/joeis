package irvine.oeis.a209;

import irvine.oeis.transform.TriangularDivisorSequence;

/**
 * A209309 Numbers whose sum of triangular divisors is also triangular and greater than 1.
 * @author Gregory Morse
 */
public class A209309 extends TriangularDivisorSequence {

  /** Construct the sequence. */
  public A209309() {
    super(Rule.TRIANGULAR_SUM);
  }
}
