package irvine.oeis.a176;

import irvine.math.predicate.Predicates;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a001.A001043;

/**
 * A176986 Numbers k such that the k-th sum of two successive primes is a twin prime average.
 * @author Gregory Morse
 */
public class A176986 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A176986() {
    super(1, 1, new A001043(), m -> Predicates.PRIME.is(m.subtract(1)) && Predicates.PRIME.is(m.add(1)));
  }
}
