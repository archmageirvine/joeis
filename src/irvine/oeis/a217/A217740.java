package irvine.oeis.a217;

import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a005.A005101;

/**
 * A217740 Abundant numbers with abundant subscripts.
 * @author Gregory Morse
 */
public class A217740 extends FilterSequence {

  /** Construct the sequence. */
  public A217740() {
    super(1, new A005101(), (k, n) -> Predicates.ABUNDANT.is(k));
  }
}
