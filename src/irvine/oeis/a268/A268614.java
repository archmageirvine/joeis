package irvine.oeis.a268;

import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A268614 Primes p such that p + 1 and p + 2 are squarefree.
 * @author Gregory Morse
 */
public class A268614 extends FilterSequence {

  /** Construct the sequence. */
  public A268614() {
    super(1, new A000040(), n -> Predicates.SQUARE_FREE.is(n.add(1)) && Predicates.SQUARE_FREE.is(n.add(2)));
  }
}
