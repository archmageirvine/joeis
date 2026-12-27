package irvine.oeis.a319;

import irvine.oeis.transform.TriangularDivisorSequence;

/**
 * A319035 Triangular numbers T(k) that have the same number of divisors as their successors T(k+1).
 * @author Gregory Morse
 */
public class A319035 extends TriangularDivisorSequence {

  /** Construct the sequence. */
  public A319035() {
    super(Rule.EQUAL_TAU_VALUE);
  }
}
