package irvine.oeis.a319;

import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A319049 Primes p such that none of p - 1, p - 2 and p - 3 are squarefree.
 * @author Gregory Morse
 */
public class A319049 extends FilterSequence {

  /** Construct the sequence. */
  public A319049() {
    super(1, new A000040(), n ->
      (!Predicates.SQUARE_FREE.is(n.subtract(1))) && (!Predicates.SQUARE_FREE.is(n
        .subtract(2))) && (!Predicates.SQUARE_FREE.is(n.subtract(3))));
  }
}
