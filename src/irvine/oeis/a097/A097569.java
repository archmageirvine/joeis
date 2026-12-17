package irvine.oeis.a097;

import irvine.math.predicate.Predicates;
import irvine.oeis.base.RightTruncatableNumbers;

/**
 * A097569 Right-truncatable Harshad numbers (zeros not permitted).
 * @author Georg Fischer
 */
public class A097569 extends RightTruncatableNumbers {

  /** Construct the sequence. */
  public A097569() {
    super(10, n -> n.mod(10) != 0 && Predicates.NIVEN.is(n));
  }
}
