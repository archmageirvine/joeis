package irvine.oeis.a383;

import irvine.math.predicate.Predicates;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a000.A000027;

/**
 * A383263 Union of prime powers (A246655) and numbers that are not squarefree (A013929).
 * @author Gregory Morse
 */
public class A383263 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A383263() {
    super(1, 1, new A000027(), k -> k.isProbablePrime() || !Predicates.SQUARE_FREE.is(k));
  }
}
