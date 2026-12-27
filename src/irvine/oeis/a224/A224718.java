package irvine.oeis.a224;

import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A224718 Primes p such that p^2 + 1 is not squarefree.
 * @author Gregory Morse
 */
public class A224718 extends FilterSequence {

  /** Construct the sequence. */
  public A224718() {
    super(1, new A000040(), n -> !Predicates.SQUARE_FREE.is(n.square().add(1)));
  }
}
