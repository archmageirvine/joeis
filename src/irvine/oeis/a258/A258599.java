package irvine.oeis.a258;

import irvine.math.predicate.Predicates;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a001.A001694;

/**
 * A258599 a(n) is the index m such that A001694(m) = prime(n)^2.
 * @author Gregory Morse
 */
public class A258599 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A258599() {
    super(1, 1, new A001694(), n -> n.isSquare() && Predicates.PRIME.is(n.sqrt()));
  }
}
