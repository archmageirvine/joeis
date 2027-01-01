package irvine.oeis.a155;

import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A155140 Primes p such that both p+-4 are not squarefree.
 * @author Gregory Morse
 */
public class A155140 extends FilterSequence {

  /** Construct the sequence. */
  public A155140() {
    super(1, new A000040(), n -> !Predicates.SQUARE_FREE.is(n.subtract(4).abs()) && !Predicates.SQUARE_FREE.is(n.add(4)));
  }
}
