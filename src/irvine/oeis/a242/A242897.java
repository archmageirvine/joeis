package irvine.oeis.a242;

import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000108;
import irvine.oeis.a061.A061602;

/**
 * A242897 Catalan numbers C(n) such that sum of the factorials of digits of C(n) is semiprime.
 * @author Gregory Morse
 */
public class A242897 extends FilterSequence {

  private static final A061602 SUM = new A061602();

  /** Construct the sequence. */
  public A242897() {
    super(1, new A000108(), n -> Predicates.SEMIPRIME.is(SUM.a(n)));
  }
}
