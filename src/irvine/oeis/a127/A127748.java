package irvine.oeis.a127;

import irvine.math.predicate.Predicates;
import irvine.oeis.base.MonotoneDigitSequence;

/**
 * A127748 Largest n-digit emirp (A006567) with strictly decreasing (distinct) digits.
 * @author Georg Fischer
 */
public class A127748 extends MonotoneDigitSequence {

  /** Construct the sequence. */
  public A127748() {
    super(2, false, n -> Predicates.EMIRP.is(10, n), Selection.GREATEST);
  }
}
