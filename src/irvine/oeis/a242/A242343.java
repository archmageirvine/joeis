package irvine.oeis.a242;

import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000217;

/**
 * A242343 Triangular numbers T such that (T+2) is semiprime.
 * @author Gregory Morse
 */
public class A242343 extends FilterSequence {

  /** Construct the sequence. */
  public A242343() {
    super(1, new A000217(), n -> Predicates.SEMIPRIME.is(n.add(2)));
  }
}
