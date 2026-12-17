package irvine.oeis.a245;

import irvine.math.predicate.Predicates;
import irvine.oeis.base.MonotoneDigitSequence;

/**
 * A245044 Semiprimes with digits in descending order that differ exactly by 2.
 * @author Georg Fischer
 */
public class A245044 extends MonotoneDigitSequence {

  /** Construct the sequence. */
  public A245044() {
    super(1, false, n -> !n.isZero() && spaced(n, -2) && Predicates.SEMIPRIME.is(n), Selection.ALL);
  }
}
