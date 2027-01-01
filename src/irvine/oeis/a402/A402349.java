package irvine.oeis.a402;

import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.SetDifferenceSequence;
import irvine.oeis.a000.A000027;
import irvine.oeis.a002.A002182;

/**
 * A402349 Numbers that are neither squarefree, prime powers, nor highly composite.
 * @author Gregory Morse
 */
public class A402349 extends SetDifferenceSequence {

  /** Construct the sequence. */
  public A402349() {
    super(1, new FilterSequence(1, new A000027(), n -> !Predicates.SQUARE_FREE.is(n) && !Predicates.PRIME_POWER.is(n)), new A002182());
  }
}
