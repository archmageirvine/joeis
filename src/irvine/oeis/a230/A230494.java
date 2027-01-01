package irvine.oeis.a230;

import irvine.math.predicate.Predicates;
import irvine.oeis.transform.RestrictedPairSumSequence;

/**
 * A230494 Number of ways to write n = x^2 + y (x, y &gt;= 0) with 2*y^2 - 1 prime.
 * @author Gregory Morse
 */
public class A230494 extends RestrictedPairSumSequence {

  /** Construct the sequence. */
  public A230494() {
    super(1, k -> Predicates.SQUARE.is(k), k -> k > 0 && Predicates.PRIME.is(2L * k * k - 1));
  }
}
