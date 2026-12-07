package irvine.oeis.a389;

import irvine.factor.util.PowerfulNumberUtils;
import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001694;

/**
 * A389500 Powerful numbers whose number of powerful divisors is also a powerful number.
 * @author Gregory Morse
 */
public class A389500 extends FilterSequence {

  /** Construct the sequence. */
  public A389500() {
    super(1, new A001694(), n -> Predicates.SQUAREFUL.is(PowerfulNumberUtils.countDivisors(n)));
  }
}
