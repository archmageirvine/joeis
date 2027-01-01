package irvine.oeis.a242;

import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000217;
import irvine.oeis.a061.A061602;

/**
 * A242831 Triangular numbers T such that sum of the factorials of digits of T is prime.
 * @author Gregory Morse
 */
public class A242831 extends FilterSequence {

  private static final A061602 SUM = new A061602();

  /** Construct the sequence. */
  public A242831() {
    super(1, new A000217(), n -> Predicates.PRIME.is(SUM.a(n)));
  }
}
