package irvine.oeis.a304;

import irvine.math.predicate.Predicates;
import irvine.oeis.transform.RestrictedPairSumSequence;

/**
 * A304522 Number of ordered ways to write n as the sum of a Fibonacci number and a positive odd squarefree number.
 * @author Gregory Morse
 */
public class A304522 extends RestrictedPairSumSequence {

  /** Construct the sequence. */
  public A304522() {
    super(1, k -> k == 0 || Predicates.FIBONACCI.is(k),
      m -> (m & 1) != 0 && Predicates.SQUARE_FREE.is(m));
  }
}
