package irvine.oeis.a226;

import irvine.math.q.Q;
import irvine.oeis.RationalTreeSequence;

/**
 * A226080 Denominators in the Fibonacci (or rabbit) ordering of the positive rational numbers.
 * @author Gregory Morse
 */
public class A226080 extends RationalTreeSequence {

  /** Construct the sequence. */
  public A226080() {
    super(Q::den, 1, 1, null, 1);
  }
}
