package irvine.oeis.a115;

import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a059.A059590;

/**
 * A115647 Triangular numbers that are sums of distinct factorials.
 * @author Gregory Morse
 */
public class A115647 extends FilterSequence {

  /** Construct the sequence. */
  public A115647() {
    super(1, new A059590(), n -> !n.isZero() && Predicates.TRIANGULAR.is(n));
  }
}
