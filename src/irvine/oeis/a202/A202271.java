package irvine.oeis.a202;

import irvine.math.predicate.Predicates;
import irvine.oeis.base.RightTruncatableNumbers;

/**
 * A202271 Right-truncatable perfect powers: every prefix is perfect power.
 * @author Georg Fischer
 */
public class A202271 extends RightTruncatableNumbers {

  /** Construct the sequence. */
  public A202271() {
    super(10, n -> n.isOne() || (!n.isZero() && Predicates.POWER.is(n)));
  }
}
