package irvine.oeis.a242;

import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;

/**
 * A242356 Triangular numbers T such that both (T+2) and (T-2) are semiprimes.
 * @author Gregory Morse
 */
public class A242356 extends FilterSequence {

  /** Construct the sequence. */
  public A242356() {
    super(1, new A242343(), n -> Predicates.SEMIPRIME.is(n.subtract(2)));
  }
}
