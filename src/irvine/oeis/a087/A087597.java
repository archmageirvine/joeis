package irvine.oeis.a087;

import irvine.math.predicate.Predicates;
import irvine.oeis.DirectSequence;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000217;
import irvine.oeis.a040.A040115;

/**
 * A087597 Triangular numbers m such that A040115(m) is also triangular.
 * @author Sean A. Irvine
 */
public class A087597 extends FilterSequence {

  private static final DirectSequence A040115 = new A040115();

  /** Construct the sequence. */
  public A087597() {
    super(1, new A000217(), k -> Predicates.TRIANGULAR.is(A040115.a(k)));
  }
}
