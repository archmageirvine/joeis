package irvine.oeis.a226;

import irvine.math.q.Q;
import irvine.oeis.RationalTreeSequence;

/**
 * A226081 Numerators in the Fibonacci (or rabbit) ordering of the positive rational numbers.
 * @author Gregory Morse
 */
public class A226081 extends RationalTreeSequence {

  /** Construct the sequence. */
  public A226081() {
    super(Q::num, 1, 1, null, 1);
  }
}
