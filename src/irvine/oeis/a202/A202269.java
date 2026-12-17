package irvine.oeis.a202;

import irvine.math.predicate.Predicates;
import irvine.oeis.base.RightTruncatableNumbers;

/**
 * A202269 Right-truncatable triangular numbers: every prefix is triangular number.
 * @author Georg Fischer
 */
public class A202269 extends RightTruncatableNumbers {

  /** Construct the sequence. */
  public A202269() {
    super(10, n -> !n.isZero() && Predicates.TRIANGULAR.is(n));
  }
}
