package irvine.oeis.a355;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.base.MonotoneDigitSequence;

/**
 * A355060 Perfect powers whose digits are in strictly increasing order.
 * @author Georg Fischer
 */
public class A355060 extends MonotoneDigitSequence {

  /** Construct the sequence. */
  public A355060() {
    super(1, true, n -> n.compareTo(Z.ONE) > 0 && Predicates.POWER.is(n), Selection.ALL);
  }
}
