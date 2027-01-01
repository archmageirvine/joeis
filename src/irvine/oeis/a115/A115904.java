package irvine.oeis.a115;

import irvine.math.predicate.Predicates;
import irvine.oeis.DivisorSumFilter;

/**
 * A115904 Numbers k such that k + sigma(k) is a triangular number.
 * @author Gregory Morse
 */
public class A115904 extends DivisorSumFilter {

  /** Construct the sequence. */
  public A115904() {
    super(Type.ORDINARY, 1);
  }

  @Override
  protected boolean accept(final long n, final long sum) {
    return Predicates.TRIANGULAR.is(n + sum);
  }
}
