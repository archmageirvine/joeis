package irvine.oeis.a240;

import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A240476 Primes that are not midway between the closest flanking squarefree numbers.
 * @author Gregory Morse
 */
public class A240476 extends FilterSequence {

  /** Construct the sequence. */
  public A240476() {
    super(1, new A000040(), n -> {
      long k = 1;
      while (!Predicates.SQUARE_FREE.is(n.subtract(k)) && !Predicates.SQUARE_FREE.is(n.add(k))) {
        ++k;
      }
      return Predicates.SQUARE_FREE.is(n.subtract(k)) != Predicates.SQUARE_FREE.is(n.add(k));
    });
  }
}
