package irvine.oeis.a319;

import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;

/**
 * A319051 Primes p such that none of p + 1, p + 2 and p + 3 are squarefree.
 * @author Gregory Morse
 */
public class A319051 extends FilterSequence {

  /** Construct the sequence. */
  public A319051() {
    super(1, new A319050(), n -> !Predicates.SQUARE_FREE.is(n.add(3)));
  }
}
