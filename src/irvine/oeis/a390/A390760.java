package irvine.oeis.a390;

import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a002.A002808;

/**
 * A390760 Odd composite numbers that are squarefree or prime powers.
 * @author Gregory Morse
 */
public class A390760 extends FilterSequence {

  /** Construct the sequence. */
  public A390760() {
    super(1, new A002808(), k -> k.isOdd() && (Predicates.SQUARE_FREE.is(k) || Predicates.PRIME_POWER.is(k)));
  }
}
