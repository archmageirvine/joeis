package irvine.oeis.a155;

import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A155139 Primes p such that both p-+3 are not squarefree.
 * @author Gregory Morse
 */
public class A155139 extends FilterSequence {

  /** Construct the sequence. */
  public A155139() {
    super(1, new A000040(), n ->
      (!Predicates.SQUARE_FREE.is(n.subtract(3))) && (!Predicates.SQUARE_FREE.is(n.add(3))));
  }
}
