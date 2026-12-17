package irvine.oeis.a127;

import irvine.math.predicate.Predicates;
import irvine.oeis.base.MonotoneDigitSequence;

/**
 * A127747 Smallest n-digit emirp (A006567) with strictly increasing (distinct) digits.
 * @author Georg Fischer
 */
public class A127747 extends MonotoneDigitSequence {

  /** Construct the sequence. */
  public A127747() {
    super(2, true, n -> Predicates.EMIRP.is(10, n), Selection.LEAST);
  }
}
