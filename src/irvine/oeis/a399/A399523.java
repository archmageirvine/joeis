package irvine.oeis.a399;

import irvine.math.predicate.Predicates;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a001.A001694;

/**
 * A399523 Indices of the perfect powers (A001597) in the sequence of powerful numbers (A001694).
 * @author Gregory Morse
 */
public class A399523 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A399523() {
    super(1, 1, new A001694(), n -> n.isOne() || Predicates.POWER.is(n));
  }
}
