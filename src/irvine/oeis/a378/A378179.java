package irvine.oeis.a378;

import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a005.A005117;

/**
 * A378179 Squarefree numbers k whose neighbors are neither squarefree nor prime powers.
 * @author Gregory Morse
 */
public class A378179 extends FilterSequence {

  /** Construct the sequence. */
  public A378179() {
    super(1, new A005117(), n -> !Predicates.SQUARE_FREE.is(n.subtract(1)) && !Predicates.SQUARE_FREE.is(n.add(1)) && !Predicates.PRIME_POWER.is(n.subtract(1)) && !Predicates.PRIME_POWER.is(n.add(1)));
  }
}
