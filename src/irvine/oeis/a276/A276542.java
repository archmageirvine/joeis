package irvine.oeis.a276;

import irvine.oeis.transform.TriangularDivisorSequence;

/**
 * A276542 Numbers k such that the k-th and (k+1)st triangular numbers have the same number of divisors.
 * @author Gregory Morse
 */
public class A276542 extends TriangularDivisorSequence {

  /** Construct the sequence. */
  public A276542() {
    super(Rule.EQUAL_TAU_INDEX);
  }
}
