package irvine.oeis.a319;

import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A319050 Primes p such that neither p + 1 nor p + 2 is squarefree.
 * @author Gregory Morse
 */
public class A319050 extends FilterSequence {

  /** Construct the sequence. */
  public A319050() {
    super(1, new A000040(), n -> !Predicates.SQUARE_FREE.is(n.add(1)) && !Predicates.SQUARE_FREE.is(n.add(2)));
  }
}
