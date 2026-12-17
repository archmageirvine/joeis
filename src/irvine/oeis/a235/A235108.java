package irvine.oeis.a235;

import irvine.math.predicate.Predicates;
import irvine.oeis.base.MonotoneDigitSequence;

/**
 * A235108 Semiprimes with digits in strictly decreasing order.
 * @author Georg Fischer
 */
public class A235108 extends MonotoneDigitSequence {

  /** Construct the sequence. */
  public A235108() {
    super(1, false, n -> !n.isZero() && Predicates.SEMIPRIME.is(n), Selection.ALL);
  }
}
