package irvine.oeis.a215;

import irvine.math.predicate.Predicates;
import irvine.oeis.base.MonotoneDigitSequence;

/**
 * A215478 Semiprimes with digits in descending order that differ exactly by 1.
 * @author Georg Fischer
 */
public class A215478 extends MonotoneDigitSequence {

  /** Construct the sequence. */
  public A215478() {
    super(1, false, n -> !n.isZero() && spaced(n, -1) && Predicates.SEMIPRIME.is(n), Selection.ALL);
  }
}
