package irvine.oeis.a242;

import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000217;
import irvine.oeis.a061.A061602;

/**
 * A242571 Triangular numbers T such that sum of the factorials of digits of T is semiprime.
 * @author Gregory Morse
 */
public class A242571 extends FilterSequence {

  private static final A061602 SUM = new A061602();

  /** Construct the sequence. */
  public A242571() {
    super(1, new A000217(), n -> Predicates.SEMIPRIME.is(SUM.a(n)));
  }
}
